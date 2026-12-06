package persistence;

import model.Department;

import java.io.*;

public class DepartmentPersistenceManager implements DepartmentPersistence
{
  @Override public void save(Department department, String fileName) throws FileNotFoundException {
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







}

