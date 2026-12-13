package model;

import dto.CareTakerDto; // Vi importerer fra dto pakken så vi kan bruge klasserne
import dto.PatientDto;
import dto.RecordEntryDto;
import dto.RoomDto;

import persistence.DepartmentPersistence;

import java.io.FileNotFoundException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;

// Bindeleddet mellem modellen og interface - interface snakker med GUI
// Skal implementere de metoder som er etableret i interfacet (DepartmentModel)
public class DepartmentModelManager implements DepartmentModel
{
  private Department department;
  private CareTaker currentCareTaker;
  private DepartmentPersistence persistence;

  public DepartmentModelManager(String deptName, int deptNo, DepartmentPersistence persistence) {    // Constructor
    this.persistence = persistence;
    department = new Department(deptName, deptNo);
    currentCareTaker = null;                                      // CurrentCareTaker er null indtil vi har angivet den
  }

  // Department
  @Override public String getDepartmentName() {
    return department.getDeptName();
  }

  // CARETAKER ************************************
  @Override public boolean addCareTaker(String firstName, String lastName, String cprNo, int employeeNo) { // Slet Cpr nummer ?
    if (department.getCareTakerById(employeeNo) != null) { // Bør man lave try/catch her? -> OutOfBoundsExeption osv..
      return false;                                        // Afvist: medarbejdernummeret er allerede taget
    }
    department.addCareTaker(new CareTaker(firstName, lastName, cprNo, employeeNo));
    saveToFile();
    return true;
  }
  @Override public ArrayList<CareTakerDto> getCareTakers() {
    ArrayList<CareTakerDto> list = new ArrayList<>();
    for (CareTaker careTaker : department.getCareTakers()) {
      list.add(createCareTakerDto(careTaker)); // Hvert enkelt CareTaker-objekt lavet om til et CareTakerDto-objekt og lagt ned i list.
    }
    return list;
  }
  @Override public void setCurrentCareTaker(int employeeNo) {
    CareTaker careTaker = department.getCareTakerById(employeeNo);
    if (careTaker != null) {               // SKAL LAVES OM -> currentCareTaker SKAL DEFINERES
      currentCareTaker = careTaker;
    }
  }
  @Override public CareTakerDto getCurrentCareTaker() {
    if (currentCareTaker == null) {
      return null;
    }
    return createCareTakerDto(currentCareTaker);
  }

  // ROOM *********************************
  @Override public boolean addRoom(int numberOfBeds, int roomNumber){
    if (department.getRoomById(roomNumber) != null){ // "null" betyder at den ikke kunne finde et rum med det nummer
      return false;                                  // Altså bliver den afvist hvis vi *ikke* får "null"
    }
    department.addRoom(numberOfBeds, roomNumber);
    saveToFile();
    return true;
  }
  @Override public ArrayList<RoomDto> getRooms() {
    ArrayList<RoomDto> list = new ArrayList<>();
    for (Room room : department.getRooms()) {
      list.add(createRoomDto(room)); // Hvert enkelt Room-objekt lavet om til et RoomDto-objekt og lagt ned i list.
    }
    return list;                     // Returnerer listen af DTO'er
  }
  @Override public RoomDto getRoomById(int roomNumber) {
    Room room = department.getRoomById(roomNumber); // Finder rummet med pågældende nummer
    if (room == null) {                             // Null-tjek, OBS: Skal den slettes?
      return null;
    }
    return createRoomDto(room);                     // Returnerer et DTO baseret på det valgte rum
  }

  // PATIENT ***************************
  @Override public boolean addPatient(String firstName, String lastName, String cprNo, String address) {
    if (department.getPatientById(cprNo) != null) { // Dublet-tjek ligesom med de andre add-metoder
      return false;                                  // Den er *ikke* null: CPR-nummeret findes allerede
    }
    Patient patient = new Patient(firstName, lastName, cprNo, address);
    department.addPatient(patient);
    saveToFile();
    return true;
  }
  @Override public void removePatient(String cprNo){
    Patient patient = department.getPatientById(cprNo);
    department.removePatient(patient);
    saveToFile();
  }


  @Override public PatientDto getPatientById(String cprNo) {
    Patient patient = department.getPatientById(cprNo);
    if (patient == null) {
      return null;
    }
    return createPatientDto(patient);
  }
  @Override public ArrayList<PatientDto> getAdmittedPatients() {
    ArrayList<PatientDto> list = new ArrayList<>();    // Laver en ny liste
    for (Patient patient : department.getPatients()) { // Går alle patienterne i *AFDELINGEN* igennem
      if (!patient.isDischarged()) {                   // Tjekker om de *IKKE* er udskrevet
        list.add(createPatientDto(patient));           // Tilføjer til listen
      }
    }
    return list;
  }
  @Override public ArrayList<PatientDto> getDischargedPatients() {
    ArrayList<PatientDto> list = new ArrayList<>();     // Laver en ny liste
    for (Patient patient : department.getPatients()) {  // Går alle patienterne i *AFDELINGEN* igennem
      if (patient.isDischarged()) {                     // Tjekker om de *ER* udskrevet
        list.add(createPatientDto(patient));            // Tilføjer til listen
      }
    }
    return list;
  }
  @Override public ArrayList<PatientDto> getPatientsInRoom(int roomNumber) {
    ArrayList<PatientDto> list = new ArrayList<>();     // Laver en ny liste
    Room room = department.getRoomById(roomNumber);     // Finder *RUMMET* i *AFDELINGEN*
    if (room != null) {                                 // OBS ERSTAT MÅSKE MED TRY/CATCH ??
      for (Patient patient : room.getPatients()) {      // Går alle patienterne i *RUMMET* igennem
        list.add(createPatientDto(patient));
      }
    }
    return list;
  }
  @Override public boolean assignPatientToRoom(String cprNo, int roomNumber) {
    Patient patient = department.getPatientById(cprNo); // Finder patienten i afdelingens liste ud fra CPR nr
    Room room = department.getRoomById(roomNumber);     // Finder rummet i afdelingens liste ud fra rum nr
    if (patient == null || room == null) {              // null-tjek
      return false;                                     // - skal specificeres så den returnerer en fejlmeddelelse
    }
    if (patient.isDischarged()) {                       // Tjekker om patienten er udskrevet
      return false;                                     // - skal specificeres så den returnerer en fejlmeddelelse
    }
    boolean p = patient.assignToRoom(room);             // Forsøger at indskrive patienten på værelset vha. assignToRoom metoden
    saveToFile();
    return p;
  }
  @Override public boolean dischargePatient(String cprNo) {
    Patient patient = department.getPatientById(cprNo);
    if (patient == null || patient.isDischarged()) {
      return false;
    }
    patient.discharge();
    saveToFile();
    return true;
  }

  // ---------- Entries ----------
  @Override public boolean addEntry(String cprNo, String noteText) {
    Patient patient = department.getPatientById(cprNo);
    if (patient == null) {
      return false;
    }
    if (noteText.trim().isEmpty()) {
      return false; // Use case 1, ALT3: tom note
    }
    patient.getRecord().addEntry(noteText, currentCareTaker);
    saveToFile();
    return true;
  }
  @Override public ArrayList<RecordEntryDto> getEntries(String cprNo) {
    Patient patient = department.getPatientById(cprNo);
    if (patient == null) {
      return new ArrayList<>();
    }
    return createRecordEntryDtoList(patient.getRecord().getRecordEntries());
  }
  @Override public ArrayList<RecordEntryDto> searchEntries(String cprNo, String searchTerm) {
    Patient patient = department.getPatientById(cprNo);
    if (patient == null) {
      return new ArrayList<>();
    }
    return createRecordEntryDtoList(patient.getRecord().searchEntries(searchTerm));
  }
  @Override public RecordEntryDto getEntry(String cprNo, int entryNo) {
    RecordEntry entry = findEntry(cprNo, entryNo);
    if (entry == null) {
      return null;
    }
    return createRecordEntryDto(entry);
  }
  @Override public boolean editEntry(String cprNo, int entryNo, String newText) {
    RecordEntry entry = findEntry(cprNo, entryNo);
    if (entry == null) {
      return false;
    }
    if (newText.trim().isEmpty()) {
      return false; // Tom tekst
    }
    if (entry.isDeleted() || !entry.isCreatedBy(currentCareTaker)) {
      return false; // Use case 4, ALT1: kun egne entries, og ikke slettede
    }
    entry.edit(newText, currentCareTaker);
    saveToFile();
    return true;
  }
  @Override public boolean deleteEntry(String cprNo, int entryNo) {
    RecordEntry entry = findEntry(cprNo, entryNo);
    if (entry == null) {
      return false;
    }
    if (entry.isDeleted() || !entry.isCreatedBy(currentCareTaker)) {
      return false;
    }
    entry.markAsDeleted(); // Entry bliver i journalen og er stadig synlig
    saveToFile();
    return true;
  }

  // ********** PERSISTENCE ****************
  @Override public void saveDepartmentToFile(String fileName)
      throws FileNotFoundException
  {
    persistence.save(department, fileName);
  }

  @Override public void loadDepartmentFromFile(String fileName)
      throws FileNotFoundException
  {
    department = persistence.load(fileName);
  }
  private void saveToFile() { // OBS.: Privat hjælpemetode
    try {
      saveDepartmentToFile(FILE_NAME);
    }
    catch (FileNotFoundException e) {
      System.out.println("File not found, or could not be opened");
    }
  }




  //  CREATING DATA TRANSFER OBJECT **************************************
  // Disse er *private* metoder - de implementerer *ikke* noget fra interface
  // (Skal det hedde "createDto" eller "toDto" ??)
  private PatientDto createPatientDto(Patient patient) {
    String roomNumber = "No room";                                    // Default
    if (patient.getRoom() != null) {                                  // Tjekker om den skal overskrive default
      roomNumber = String.valueOf(patient.getRoom().getRoomNumber()); // Finder roomNumber for det pågældende rum for den pågældende patient
    }
    return new PatientDto(patient.getFirstName(), patient.getLastName(), roomNumber,
        patient.getCprNo(), department.getDeptName(), patient.isDischarged(), patient.getAddress());
  }     // Opretter og returnerer PatientDto
  private RoomDto createRoomDto(Room room) {
    return new RoomDto(room.getNumberOfBeds(), room.getRoomNumber(), room.getAvailableBeds());
  }
  private CareTakerDto createCareTakerDto(CareTaker careTaker) {
    return new CareTakerDto(careTaker.getFullName(), careTaker.getEmployeeNo());
  }
  // Finder en RecordEntry ud fra patientens cpr og entryNo
  private RecordEntry findEntry(String cprNo, int entryNo) {
    Patient patient = department.getPatientById(cprNo);
    if (patient == null) {
      return null;
    }
    return patient.getRecord().getEntryById(entryNo);
  }
  private RecordEntryDto createRecordEntryDto(RecordEntry entry) {
    String editedByName = "";
    String editedDateTime = "";
    if (entry.isEdited()) {
      editedByName = entry.getEditedBy().getFullName();
      editedDateTime = formatDateTime(entry.getEditedDateTime());
    }
    boolean editable = entry.isCreatedBy(currentCareTaker) && !entry.isDeleted();
    return new RecordEntryDto(entry.getEntryNo(), entry.getNoteText(),
        entry.getCreatedBy().getFullName(), formatDateTime(entry.getEntryDateTime()),
        entry.isEdited(), editedByName, editedDateTime, entry.isDeleted(), editable, entry.getOriginalText());
  }

  // Liste af RecordEntry -> liste af DTO'er, nyeste først
  private ArrayList<RecordEntryDto> createRecordEntryDtoList(ArrayList<RecordEntry> entries) {
    ArrayList<RecordEntryDto> result = new ArrayList<>();
    for (RecordEntry entry : entries) {
      result.add(createRecordEntryDto(entry));
    }
    Collections.reverse(result); // Listen er oprettet ældst først, men vises nyeste først
    return result;
  }
  // Tid -> tekst til visning
  private String formatDateTime(LocalDateTime dateTime) {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
    return dateTime.format(formatter);
  }




}
