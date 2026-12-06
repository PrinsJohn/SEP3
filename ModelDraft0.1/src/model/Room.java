package model;

import java.util.ArrayList;
import java.io.Serializable; // Til persistence

public class Room implements Serializable // Til persistence (at gemme filer)
{
  private int numberOfBeds;
  private int roomNumber;
  private ArrayList<Patient> patients; // 0..* patienter

  public Room(int numberOfBeds, int roomNumber) { // Constructor
    this.numberOfBeds = numberOfBeds;
    this.roomNumber = roomNumber;
    this.patients = new ArrayList<>();
  }

  public String toString(){
    return "RoomNo.: " + roomNumber + ", No. of beds: " + (numberOfBeds - patients.size()) + "/" + numberOfBeds;
  }

  public boolean equals(Object obj){ // Tjek op på om den kontrollerer alt
    if(!(obj instanceof Room))
      return false;
    Room other = (Room)obj;
    return numberOfBeds== other.numberOfBeds && roomNumber == other.roomNumber;
  }

  public boolean addPatient(Patient patient) { //OBS Tjek lige om det skal være en boolean !!!!
    if (getAvailableBeds() <= 0) { // Tjek om rummet har ledige pladser
      return false;
    }
    if (!patients.contains(patient)) { // Tjek om patienten allerede er i rummet
      patients.add(patient);
      patient.setRoom(this); // Sørger for at opdatere patienten (begge veje)
    }
    return true;
  }
  public void removePatient(Patient patient) {
    if (patients.contains(patient)) {
      patients.remove(patient);
      patient.setRoom(null); // Fjerner rum-referencen på patienten (bør man have en "department", der hedder "NoRoom" eller "Udskrevet"?)
    }
  }

  public void setNumberOfBeds(int numberOfBeds) { // Bør måske slettes? ingen sikkerhed ift hvis man ændrer antallet af senge < antal patienter
    this.numberOfBeds = numberOfBeds;
  }
  public int getNumberOfBeds() {
    return numberOfBeds;
  }
  public ArrayList<Patient> getPatients() {
    return patients;
  }
  public int getNumberOfPatients(){
    return patients.size();
  }
  public int getAvailableBeds() {
    return this.numberOfBeds - this.patients.size();
  }
  public void setRoomNumber(int roomNumber) {
    this.roomNumber = roomNumber;
  }
  public int getRoomNumber() {
    return roomNumber;
  }


}
