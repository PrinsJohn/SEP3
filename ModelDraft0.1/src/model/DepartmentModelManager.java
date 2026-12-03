package model;

import dto.CareTakerDto;
import dto.PatientDto;
import dto.RoomDto;
import java.util.ArrayList;

// Bindeleddet mellem modellen og interface - interface snakker med GUI
// Skal implementere de metoder som er etableret i interfacet (DepartmentModel)


public class DepartmentModelManager implements DepartmentModel
{
  private Department department;
  private CareTaker currentCareTaker;

  public DepartmentModelManager(String deptName, int deptNo) {
    department = new Department(deptName, deptNo);
    currentCareTaker = null;
  }

  // Department
  @Override public String getDepartmentName() {
    return department.getDeptName();
  }

  // Caretaker
  @Override public boolean addCareTaker(String firstName, String lastName, String cprNo, int employeeNo) {
    if (department.getCareTakerById(employeeNo) != null) { // Bør man lave try/catch her? -> OutOfBoundsExeption osv..
      return false; // Afvist: medarbejdernummeret er allerede taget
    }
    department.addCareTaker(new CareTaker(firstName, lastName, cprNo, employeeNo));
    return true;
  }
  @Override public ArrayList<CareTakerDto> getCareTakers() {
    ArrayList<CareTakerDto> result = new ArrayList<>();
    for (CareTaker careTaker : department.getCareTakers()) {
      result.add(createCareTakerDto(careTaker));
    }
    return result;
  }
  @Override public void setCurrentCareTaker(int employeeNo) {
    CareTaker careTaker = department.getCareTaker(employeeNo);
    if (careTaker != null) {
      currentCareTaker = careTaker;
    }
  }
  @Override public CareTakerDto getCurrentCareTaker() {
    if (currentCareTaker == null) {
      return null;
    }
    return createCareTakerDto(currentCareTaker);
  }


}
