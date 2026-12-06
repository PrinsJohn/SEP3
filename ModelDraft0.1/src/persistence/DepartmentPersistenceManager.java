package persistence;

import model.Department;

import java.io.*;

// Koden her er kopieret fra "PersonPersistenceManager" eksemplet fra "Files"
// (undervisningen)
// "Person" er bare ændret til "Department"
public class DepartmentPersistenceManager implements DepartmentPersistence {
  @Override public void save(Department department, String fileName)
      throws FileNotFoundException {
    FileOutputStream fileOut = new FileOutputStream(fileName);
    try {
      ObjectOutputStream out = new ObjectOutputStream(fileOut);
      out.writeObject(department);
      out.close();
    }
    catch (IOException e) {
      System.out.println("IO Error writing to file");
    }
  }
  @Override public Department load(String fileName) throws FileNotFoundException {
    FileInputStream fileIn = new FileInputStream(fileName);
    Department department = null;
    try {
      ObjectInputStream in = new ObjectInputStream(fileIn);
      department = (Department)in.readObject();
      in.close();
    }
    catch (IOException e) {
      System.out.println("IO Error reading file");
    }
    catch (ClassNotFoundException e) {
      System.out.println("Class Not Found");
    }
    return department;
  }
}
