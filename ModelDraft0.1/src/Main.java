import gui.ViewHandler;
import javafx.application.Application;            // "javafx" : det, der gør at vores fxml filer kan blive til vinduer
import javafx.stage.Stage;
import model.DepartmentModel;                     // "model": pakken med selve programmets logik hentes
import model.DepartmentModelManager;
import persistence.DepartmentPersistence;         // "persistence": pakken, der tillader at gemme filer
import persistence.DepartmentPersistenceManager;

import java.io.FileNotFoundException;

public class Main extends Application {
  public static void main(String[] args){
    Application.launch(Main.class);
  }
  @Override public void start(Stage primaryStage){
    DepartmentPersistence persistence = new DepartmentPersistenceManager();
    DepartmentModel model = new DepartmentModelManager("Medical Department", 1, persistence);
    try { // Vi prøver lige at se om der ligger en fil før vi kalder "generateData"
      model.loadDepartmentFromFile(DepartmentModel.FILE_NAME);
    }
    catch (FileNotFoundException e) {
      System.out.println("No file - creating start data");
      generateData(model);
    }
    new ViewHandler(primaryStage, model);
  }

  private void generateData(DepartmentModel model) {
    model.addCareTaker("Helle", "Helle", "111111-1111", 1);
    model.addCareTaker("Jens", "Thøgersen", "222222-2222", 2);
    model.addRoom(5, 101);
    model.addRoom(1, 102);
    model.addPatient("Karen", "Nielsen", "333333-3333", "TestVej 67");
    model.addPatient("Niels", "Karlsen", "444444-4445", "TestVej 76");
    model.assignPatientToRoom("333333-3333", 101);
    model.assignPatientToRoom("444444-4445", 101);
    model.setCurrentCareTaker(1);
    model.addEntry("333333-3333", "Patient arrived, stable condition.");
    model.addEntry("333333-3333", "Blood pressure checked.");
  }


}
