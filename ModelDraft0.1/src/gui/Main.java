package gui;

import javafx.application.Application;
import javafx.stage.Stage;
import model.EPJModel;
import model.EPJModelManager;
import gui.ViewHandler;


public class Main extends Application {
  public static void main(String[] args){
    Application.launch(Main.class);
  }
  @Override public void start(Stage primaryStage){
    EPJModel model = new EPJModelManager();
    new ViewHandler(primaryStage, model);
  }
}
