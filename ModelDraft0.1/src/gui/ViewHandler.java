package gui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import model.DepartmentModel;

import java.io.IOException;

public class ViewHandler {
  public static final String CHOOSE_USER_SCENE = "CHOOSE_USER_SCENE";
  public static final String HOME_PAGE_SCENE = "HOME_PAGE_SCENE";
  private Stage primaryStage;
  private Scene chooseUserScene;
  private Scene homePageScene;
  private ChooseUserController chooseUserController;
  private HomePageController homePageController;

  public ViewHandler(Stage primaryStage, DepartmentModel model){
    this.primaryStage = primaryStage;
    this.primaryStage.setTitle("CareFlow");
    FXMLLoader loader = new FXMLLoader();
    String fileName = "ChooseUserView.fxml";
    loader.setLocation(getClass().getResource(fileName)); //OBS: Filnavn - vi beskytter os med try/catch
    try {
      chooseUserScene = new Scene(loader.load());
      chooseUserController = loader.getController();
      chooseUserController.init(this, model);
    }
    catch (IOException e) {
      System.out.println("failed to load " + fileName);
      System.exit(1);
    }

  }


}