package gui;

import javafx.application.Application;
import javafx.stage.Stage;
import model.EPJModel;
import model.EPJModelManager;
import gui.ViewHandler;


public class Main extends Application {
  public void start (Stage primaryStage){
    new ViewHandler(primaryStage);
  }
  public static void main(String[] args)
  {
    Application.launch(Main.class);
  }
}