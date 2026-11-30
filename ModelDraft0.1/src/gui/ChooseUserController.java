package gui;

import java.util.ArrayList;
import model.CareTaker;
import javafx.scene.image.Image;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ChooseUserController
{
  private ViewHandler viewHandler;
  private static int currentUser;
  private static String currentUserName;
  public static ArrayList<CareTaker> careTakersList = new ArrayList<>();


  public int getCurrentUser() {
    return currentUser;
  }

  public static void setCurrentUser(int currentUser) {
    ChooseUserController.currentUser = currentUser;
  }


  @FXML
  private void handleUser1(ActionEvent event)throws Exception{
    setCurrentUser(1);
    switchToHomePage(event);
  }
  @FXML
  private void handleUser2(ActionEvent event)throws Exception{
    setCurrentUser(2);
    switchToHomePage(event);
  }

  private void switchToHomePage(ActionEvent event) throws Exception {
    FXMLLoader loader = new FXMLLoader(getClass().getResource(
        "/gui/HomePageView.fxml"));
    Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
    stage.setScene(new Scene(loader.load()));
    stage.setTitle("Choose Department, User: " + careTakersList.get(currentUser - 1).getFullName());
    stage.getIcons().add(new Image(getClass().getResourceAsStream(
        "/gui/logo.png")));
    stage.show();
  }

  public void init(ViewHandler viewHandler)
  {
    this.viewHandler = viewHandler;
  }
}
