package dto;

// DATA TRANSFER OBJECT
// Det er denne klasse som view får lov at snakke med - ikke selve Patient

public class PatientDto {
  private final String firstName;
  private final String lastName;
  private final String roomNumber;
  private final String cprNo;
  private final String departmentName;

  public PatientDto(String firstName, String lastName, String roomNumber, String cprNo, String departmentName) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.roomNumber = roomNumber;
    this.cprNo = cprNo;
    this.departmentName = departmentName;
  }
  public String getLastName() {
    return lastName;
  }
  public String getCprNo() {
    return cprNo;
  }
  public String getDepartmentName() {
    return departmentName;
  }
  public String getFirstName() {
    return firstName;
  }
  public String getRoomNumber() {
    return roomNumber;
  }
}
