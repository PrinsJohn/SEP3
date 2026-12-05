package gui;

import java.util.ArrayList;
import javafx.fxml.FXML;
import model.CareTaker;
import model.DepartmentModel;

public class ChooseUserController
{
  private ViewHandler viewHandler;
  private static int currentUser;
  private static String currentUserName;
  public static ArrayList<CareTaker> careTakersList = new ArrayList<>();
  private DepartmentModel model;

  public void init(ViewHandler viewHandler, DepartmentModel model) {
    this.viewHandler = viewHandler;
    this.model = model;
  }

  @FXML
  private void handleUser1() {
    model.setCurrentCareTaker(1);
    viewHandler.changeScene(ViewHandler.HOME_PAGE_SCENE);
  }

  @FXML
  private void handleUser2() {
    model.setCurrentCareTaker(2);
    viewHandler.changeScene(ViewHandler.HOME_PAGE_SCENE);
  }
}

