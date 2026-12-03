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
    new ViewHandler(primaryStage, model);
  }
}
