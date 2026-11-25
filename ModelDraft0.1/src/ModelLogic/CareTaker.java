package ModelLogic;

public class CareTaker extends Person
{
  private int employeeNo;

  public void setEmployeeNo(int employeeNo) {
    this.employeeNo = employeeNo;
  }
  public int getEmployeeNo() {
    return employeeNo;
  }

  public CareTaker(String firstName, String lastName, String cprNo, int employeeNo){
    super(firstName, lastName, cprNo);
    this.employeeNo=employeeNo;
  }


}
