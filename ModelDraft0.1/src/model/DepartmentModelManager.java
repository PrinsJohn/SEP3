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

  Patient patient = new Patient(firstName, lastName, cprNo, address);

}
