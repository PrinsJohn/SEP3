package persistence;

import model.Department;
import model.Person;

import java.io.*;

public class DepartmentPersistenceManager implements DepartmentPersistence
{
  @Override public void save(Department department, String fileName) throws FileNotFoundException
  {
    FileOutputStream fileOut = new FileOutputStream(fileName);
    try
    {
      ObjectOutputStream out = new ObjectOutputStream(fileOut);
      out.writeObject(department);
    }
    catch (IOException e)
    {
      System.out.println("IO Error writing to file");
    }
  }
  @Override public Department load(String fileName) throws FileNotFoundException
  {
    FileInputStream fileIn = new FileInputStream(fileName);
    try
    {
      ObjectInputStream in = new ObjectInputStream(fileIn);
      return (Department)in.readObject();
    }
    catch (IOException e)
    {
      System.out.println("IO Error reading file");
    }
    catch (ClassNotFoundException e)
    {
      System.out.println("Class Not Found");
    }
    return null;
  }

}
