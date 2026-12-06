package persistence;

import model.Department;

import java.io.FileNotFoundException;

public interface DepartmentPersistence {
  void save(Department department, String fileName) throws FileNotFoundException;
  Department load(String fileName) throws FileNotFoundException;
}