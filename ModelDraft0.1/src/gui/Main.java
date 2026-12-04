package gui;

import javafx.application.Application;
import javafx.stage.Stage;
import model.DepartmentModel;
import model.DepartmentModelManager;

public class Main extends Application {
  public static void main(String[] args){
    Application.launch(Main.class);
  }
  @Override public void start(Stage primaryStage){
    DepartmentModel model = new DepartmentModelManager("Medical Department", 1);
    generateData(model);
    new ViewHandler(primaryStage, model);
  }

  private void generateData(DepartmentModel model) {
    model.addCareTaker("Anna", "Hansen", "111111-1111", 1);
    model.addCareTaker("Bo", "Jensen", "222222-2222", 2);
    model.addRoom(2, 101);
    model.addRoom(1, 102);
    model.addPatient("Karen", "Nielsen", "333333-3333", "TestVej 67");
    model.assignPatientToRoom("333333-3333", 101);
    model.setCurrentCareTaker(1);
    model.addEntry("333333-3333", "Patient arrived, stable condition.");
    model.addEntry("333333-3333", "Blood pressure checked.");
  }


}
