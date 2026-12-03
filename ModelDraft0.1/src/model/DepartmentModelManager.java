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

  public DepartmentModelManager(String deptName, int deptNo) {
    department = new Department(deptName, deptNo);
    currentCareTaker = null;
  }

  // Department
  @Override public String getDepartmentName() {
    return department.getDeptName();
  }

  // Caretaker
  @Override public boolean addCareTaker(String firstName, String lastName, String cprNo, int employeeNo) {
    if (department.getCareTakerById(employeeNo) != null) { // Bør man lave try/catch her? -> OutOfBoundsExeption osv..
      return false; // Afvist: medarbejdernummeret er allerede taget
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
    if (careTaker != null) {
      currentCareTaker = careTaker;
    }
  }
  @Override public CareTakerDto getCurrentCareTaker() {
    if (currentCareTaker == null) {
      return null;
    }
    return createCareTakerDto(currentCareTaker);
  }

  // Room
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



}
