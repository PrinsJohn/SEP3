package model;

// Det som View får lov at snakke med
// alle de relevante metoder som GUI skal bruge ift department
public interface DepartmentModel
{
  void addRoom(int numberOfBeds, int roomNumber);
  void addCareTaker(String firstName, String lastName, String cprNo, int employeeNo);
  void addPatient(String firstName, String lastName, String roomNumber, String cprNo, String departmentName);

  String getDepartmentName(String cprNo);
  String getFirstName(String cprNo);
  String getLastName(String cprNo);
  String getRoomNumber(String cprNo);


}
