package dto;

public class CareTakerDto
{
  private final String name;
  private final int employeeNo;

  public CareTakerDto(String name, int employeeNo) {
    this.name = name;
    this.employeeNo = employeeNo;
  }
  public String getName() {
    return name;
  }
  public int getEmployeeNo() {
    return employeeNo;
  }
}
