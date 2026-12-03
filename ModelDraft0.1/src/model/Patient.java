package model;

public class Patient extends Person
{
  private Record record;
  private Room room;
  private boolean discharged; // Udskrevet eller ej


  public Patient(String firstName, String lastName, String cprNo){
    super(firstName, lastName, cprNo); // Felterne fra Person klassen
    this.record = new Record(); // Opretter en ny journal tilhørende patienten
    this.room = null; // Default
    this.discharged = false; // Default
  }
  public String toString() { // KAN FJERNES - vi bruger DTO til gui
    return "Patient name: " + getFullName() + ", CPR.No.: " + getCprNo();
  }
  public boolean assignToRoom(Room newRoom){ // Skal måske skrives med "else if" istedet?
    if (newRoom == this.room) {
      return true; // Patienten er allerede i det rum
    }
    if (newRoom != null && newRoom.getAvailableBeds() <= 0) { // Tjekker om der *ikke* er plads
      return false; // Det nye rum er fuldt
    }
    if (this.room != null) {
      this.room.removePatient(this); // Sætter også this.room = null via setRoom(null)
    }
    if (newRoom != null) {
      return newRoom.addPatient(this); // Sætter også this.room = newRoom via setRoom(this)
    }
    return true;
  }

  public boolean isDischarged() {
    return discharged; // Bør man måske sige: "return address" ?
  }
  public void discharge() {
    assignToRoom(null); // Fjerner patienten fra rummet
    discharged = true;
  }

  public void setRoom(Room room) { // Må ikke fjernes selvom vi har assignToRoom - bruges i Room klassen
    this.room = room;
  }
  public Room getRoom() {
    return room;
  }
  public Record getRecord(){
    return record;
  }

}
