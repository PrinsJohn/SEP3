package model;

public class Patient extends Person // Dette er *sub* klassen til Person
{
  private Record record;
  private Room room;
  private boolean discharged; // Udskrevet eller ej
  private String address; // Burde være sin egen klasse

  // Constructor
  public Patient(String firstName, String lastName, String cprNo, String address){
    super(firstName, lastName, cprNo); // Felterne fra Person klassen
    this.record = new Record(); // Opretter en ny journal tilhørende patienten
    this.room = null; // Default
    this.discharged = false; // Default
    this.address = address;
  }
  public String toString() { // KAN FJERNES - vi bruger DTO til gui
    return "Patient name: " + getFullName() + ", CPR.No.: " + getCprNo();
  }

  // assignToRoom håndterer flytning for både patientens attribut: "room", men også Room's attribut: "patients"
  public boolean assignToRoom(Room newRoom){ // Har ikke brugt "else if" fordi de ikke allesammen har en return
    if (newRoom == this.room) {
      return true; // Patienten er allerede i det rum
    }
    if (newRoom != null && newRoom.getAvailableBeds() <= 0) { // Tjekker om der *ikke* er plads
      return false; // Det nye rum er fuldt
    }
    if (this.room != null) { // Hvis ikke det gamle rum var null i forvejen ...
      this.room.removePatient(this); // Fjerner patienten fra det gamle Room og sætter this.room = null via setRoom(null)
    }
    if (newRoom != null) { // Hvis det nye rum findes, så tilføjer vi patienten til Room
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
  public String getAddress() {
    return address;
  }
  public void setAddress(String address) {
    this.address = address;
  }

}
