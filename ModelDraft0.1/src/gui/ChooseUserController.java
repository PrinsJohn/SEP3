package gui;

import java.util.ArrayList;
import model.CareTaker;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;
import model.EPJModel;

public class ChooseUserController
{
  private ViewHandler viewHandler;
  private static int currentUser;
  private static String currentUserName;
  public static ArrayList<CareTaker> careTakersList = new ArrayList<>();
  private EPJModel model;

  public void init(ViewHandler viewHandler, EPJModel model) {
    this.viewHandler = viewHandler;
    this.model = model;
  }



}
