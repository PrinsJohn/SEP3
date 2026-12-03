package dto;

// Der er mange attributter her - måske skal departmentName fjernes
// Den giver ikke så meget mening at have med her

public class PatientDto {
  private final String firstName;
  private final String lastName;
  private final String roomNumber;
  private final String cprNo;
  private final String departmentName;
  private final boolean discharged; // om patienten er udskrevet
  private final String address;

  public PatientDto(String firstName, String lastName, String roomNumber, String cprNo, String departmentName, boolean discharged, String address) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.roomNumber = roomNumber;
    this.cprNo = cprNo;
    this.departmentName = departmentName;
    this.discharged = discharged;
    this.address = address;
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
  public String getAddress() {
    return address;
  }
}
