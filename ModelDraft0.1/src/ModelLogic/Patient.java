package ModelLogic;

public class Patient extends Person
{
  private Record record;
  private Room room; // 0 eller 1 rum tildelt

  public Patient(String firstName, String lastName, String cprNo, Record record){
    super(firstName, lastName, cprNo);
    this.record=record;
  }
  public String toString() {
    return "Patient name: " + getFullName() + ", CPR.No.: " + getCprNo();
  }

  public boolean assignToRoom(Room newRoom){
    if (this.room != null && this.room != newRoom){ // laver en equals/sammenligning, OBS: not operator
      this.room.removePatient(this); // Fjerner patienten fra det gamle rum, medmindre det gamle rum==null eller ==det nye rum
    }
    // Hvis newRoom ikke er null, prøver vi at tilføje via Room-klassens tjek
    if (newRoom != null) {
      return newRoom.addPatient(this); // Returnerer false, hvis der er 0 ledige senge
    } else {
      this.room = null;
      return true;
    }
  }

  public void setRoom(Room room) {
    this.room = room;
  }
  public Room getRoom() {
    return room;
  }


  public Record getRecord(){
    return record;
  }

}
