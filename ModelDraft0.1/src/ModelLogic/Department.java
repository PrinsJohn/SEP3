package ModelLogic;
import java.util.ArrayList;

public class Department
{
  private String deptName;
  private int deptNo;
  private ArrayList<Room> rooms;

  public Department(String deptName, int deptNo) {
    this.deptName = deptName;
    this.deptNo   = deptNo;
    this.rooms = new ArrayList<>();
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
  public int getNumberOfRooms(){return rooms.size();}
  public int getTotalBeds(){
    int sum = 0;
    for (Room tmp : rooms) {
      sum += tmp.getNumberOfBeds();
    }
    return sum;
  }
  public void addRoom(Room room) { // Overloadet metode
    this.rooms.add(room); // Tilføjer et eksisterende Room-objekt, oprettet et andet sted
  }
  public void addRoom(int numberOfBeds, int roomNumber) {
    Room newRoom = new Room(numberOfBeds, roomNumber);
    this.rooms.add(newRoom); // Tilføjer et nyt rum
  }
  public void removeRoom(Room room){ // metode bør måske overloades med en indeks-værdi baseret variation?
    this.rooms.remove(room);
  }
}
