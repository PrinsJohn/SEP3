package model;

import dto.CareTakerDto;
import dto.PatientDto;
import dto.RoomDto;
import java.util.ArrayList;

// Det som View får lov at snakke med
// alle de relevante metoder som GUI skal bruge ift department
public interface DepartmentModel {

  // Department
  String getDepartmentName();

  // CareTaker
  boolean addCareTaker(String firstName, String lastName, String cprNo, int employeeNo); // Boolean fordi den skal kunne blive afvist. Asbjørn har brugt void i Company eksemplet.
  ArrayList<CareTakerDto> getCareTakers();
  void setCurrentCareTaker(int employeeNo); // Vigtigt ift dokumentation
  CareTakerDto getCurrentCareTaker(); // - Hvem har oprettet et notat

  // Room
  boolean addRoom(int numberOfBeds, int roomNumber);
  ArrayList<RoomDto> getRooms();
  RoomDto getRoomById(int roomNumber);

  // Patient
  boolean addPatient(String firstName, String lastName, String cprNo, String address);
  PatientDto getPatientById(String cprNo);
  ArrayList<PatientDto> getAdmittedPatients();
  ArrayList<PatientDto> getDischargedPatients();
  ArrayList<PatientDto> getPatientsInRoom(int roomNumber);
  boolean assignPatientToRoom(String cprNo, int roomNumber);
  boolean dischargePatient(String cprNo);
}
