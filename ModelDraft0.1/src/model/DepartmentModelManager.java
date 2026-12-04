package model;

import dto.CareTakerDto; // Vi importerer fra dto pakken så vi kan bruge klasserne
import dto.PatientDto;
import dto.RoomDto;
import java.util.ArrayList;


// Bindeleddet mellem modellen og interface - interface snakker med GUI
// Skal implementere de metoder som er etableret i interfacet (DepartmentModel)
public class DepartmentModelManager implements DepartmentModel
{
  private Department department;
  private CareTaker currentCareTaker;

  public DepartmentModelManager(String deptName, int deptNo) {    // Constructor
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
    return true;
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
    return patient.assignToRoom(room);                  // Forsøger at indskrive patienten på værelset vha. assignToRoom metoden
  }
  @Override public boolean dischargePatient(String cprNo) {
    Patient patient = department.getPatientById(cprNo);
    if (patient == null || patient.isDischarged()) {
      return false;
    }
    patient.discharge();
    return true;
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



}
