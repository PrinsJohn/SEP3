package dto;

public class PatientDto {
  private final String firstName;
  private final String lastName;
  private final String roomNumber;
  private final String cprNo;
  private final String departmentName;
  private final boolean discharged; // om patienten er udskrevet

  public PatientDto(String firstName, String lastName, String roomNumber, String cprNo, String departmentName, boolean discharged) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.roomNumber = roomNumber;
    this.cprNo = cprNo;
    this.departmentName = departmentName;
    this.discharged = discharged;
  }
  public String getFirstName() {
    return firstName;
  }
  public String getLastName() {
    return lastName;
  }
  public String getRoomNumber() {
    return roomNumber;
  }
  public String getCprNo() {
    return cprNo;
  }
  public String getDepartmentName() {
    return departmentName;
  }
  public boolean isDischarged() {
    return discharged;
  }
}
