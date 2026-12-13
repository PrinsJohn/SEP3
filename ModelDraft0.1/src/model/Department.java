package model;
import java.util.ArrayList;
import java.io.Serializable; // Til persistence

public class Department implements Serializable // Til persistence (at gemme filer)
{
  private String deptName;
  private int deptNo;
  private ArrayList<Room> rooms;
  private ArrayList<CareTaker> careTakers;
  private ArrayList<Patient> patients;

  public Department(String deptName, int deptNo) {
    this.deptName = deptName;
    this.deptNo   = deptNo;
    this.rooms = new ArrayList<>();
    this.careTakers = new ArrayList<>();
    this.patients = new ArrayList<>();
  }
  public String toString(){
    return "Dept.No.: " + deptNo + ": " + deptName + ". Number of rooms: "
        + getNumberOfRooms() + ", beds: " + getTotalBeds();
  }
  public boolean equals(Object obj){
    if (!(obj instanceof Department))
      return false;
    Department other = (Department)obj;
    return deptName.equals(other.deptName) && deptNo == other.deptNo && rooms.equals(other.rooms);
  }
  public String getDeptName() {return deptName;}
  public void setDeptName(String deptName) {this.deptName = deptName;}
  public int getDepNo() {return deptNo;}
  public void setDeptNo(int deptNo) {this.deptNo = deptNo;}
  public ArrayList<Room> getRooms() {return rooms;}
  public ArrayList<Patient> getPatients() {
    return patients;
  }
  public ArrayList<CareTaker> getCareTakers() {
    return careTakers;
  }
  public int getNumberOfRooms(){return rooms.size();}
  public int getTotalBeds(){
    int sum = 0;
    for (Room tmp : rooms) {
      sum += tmp.getNumberOfBeds();
    }
    return sum;
  }
  public Room getRoomById(int roomNumber){
    for (Room room : rooms)
      if (room.getRoomNumber() == roomNumber)
        return room;
    return null;
  }
  public CareTaker getCareTakerById(int employeeNo){
    for (CareTaker careTaker : careTakers)
      if (careTaker.getEmployeeNo() == employeeNo)
        return careTaker;
    return null;
  }
  public Patient getPatientById(String cprNo) {
    for (Patient patient : patients) {
      if (patient.getCprNo().equals(cprNo)) {
        return patient;
      }
    }
    return null;
  }
  public void addRoom(Room room) { // Overloadet metode
    this.rooms.add(room); // Tilføjer et eksisterende Room-objekt, oprettet et andet sted
  }
  public void addRoom(int numberOfBeds, int roomNumber) {

    Room newRoom = new Room(numberOfBeds, roomNumber);
    this.rooms.add(newRoom);
  }
  public void removeRoom(Room room){ // metode bør måske overloades med en indeks-værdi baseret variation?
    this.rooms.remove(room);
  }
  public void addPatient(Patient patient) {
    patients.add(patient);
  }
  public void removePatient(Patient patient) {
    this.patients.remove(patient);
  }
  public void addCareTaker(CareTaker careTaker){
    this.careTakers.add(careTaker);
  }
  public void removeCareTaker(CareTaker careTaker){ // metode bør måske overloades med en indeks-værdi baseret variation?
    this.careTakers.remove(careTaker);
  }
}
