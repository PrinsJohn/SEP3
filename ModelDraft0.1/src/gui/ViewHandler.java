package gui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import model.DepartmentModel;

import java.io.IOException;

public class ViewHandler {
  public static final String CHOOSE_USER_SCENE = "CHOOSE_USER_SCENE";
  public static final String HOME_PAGE_SCENE = "HOME_PAGE_SCENE";
  public static final String PATIENT_SCENE = "PATIENT_SCENE";
  public static final String CREATE_ENTRY_SCENE = "CREATE_ENTRY_SCENE";
  public static final String EDIT_ENTRY_SCENE = "EDIT_ENTRY_SCENE";
  private Stage primaryStage;
  private Scene chooseUserScene;
  private Scene homePageScene;
  private Scene patientScene;
  private Scene createEntryScene;
  private Scene editEntryScene;
  private ChooseUserController chooseUserController;
  private HomePageController homePageController;
  private PatientController patientController;
  private CreateEntryController createEntryController;
  private EditEntryController editEntryController;

  public ViewHandler(Stage primaryStage, DepartmentModel model)
  {
    this.primaryStage = primaryStage;

    // ---------- Choose User ----------
    FXMLLoader loader = new FXMLLoader();
    String fileName = "ChooseUserView.fxml";
    loader.setLocation(getClass().getResource(fileName)); //OBS: Filnavn - vi beskytter os med try/catch

    try
    {
      chooseUserScene = new Scene(loader.load());
      chooseUserController = loader.getController();
      chooseUserController.init(this, model);
    }
    catch (IOException e) {
      System.out.println("failed to load " + fileName);
      System.exit(1);
    }

    // ---------- Home Page ----------
    loader = new FXMLLoader();
    fileName = "HomePageView.fxml";
    loader.setLocation(getClass().getResource(fileName));
    try {
      homePageScene = new Scene(loader.load());
      homePageController = loader.getController();
      homePageController.init(this, model);
    }
    catch (IOException e) {
      System.out.println("failed to load " + fileName);
      System.exit(1);
    }

    // ---------- Patient ----------
    loader = new FXMLLoader();
    fileName = "PatientView.fxml";
    loader.setLocation(getClass().getResource(fileName));
    try {
      patientScene = new Scene(loader.load());
      patientController = loader.getController();
      patientController.init(this, model);
    }
    catch (IOException e) {
      System.out.println("failed to load " + fileName);
      System.exit(1);
    }

    // ---------- Create Entry ----------
    loader = new FXMLLoader();
    fileName = "CreateEntryView.fxml";
    loader.setLocation(getClass().getResource(fileName));
    try {
      createEntryScene = new Scene(loader.load());
      createEntryController = loader.getController();
      createEntryController.init(this, model);
    }
    catch (IOException e) {
      System.out.println("failed to load " + fileName);
      System.exit(1);
    }

    // ---------- Edit Entry ----------
    loader = new FXMLLoader();
    fileName = "EditEntryView.fxml";
    loader.setLocation(getClass().getResource(fileName));
    try {
      editEntryScene = new Scene(loader.load());
      editEntryController = loader.getController();
      editEntryController.init(this, model);
    }
    catch (IOException e) {
      System.out.println("failed to load: " + fileName);
      System.exit(1);
    }

    changeScene(CHOOSE_USER_SCENE);
  }

  // ************** CHANGE SCENE ****************
  // Laves om til switch statement ?
  public void changeScene(String sceneName){
    if (CHOOSE_USER_SCENE.equals(sceneName)) {
      primaryStage.setTitle("CareFlow - Choose User");
      primaryStage.setScene(chooseUserScene);
      primaryStage.show();
    }
    else if (HOME_PAGE_SCENE.equals(sceneName)) {
      primaryStage.setTitle("CareFlow - Department");
      primaryStage.setScene(homePageScene);
      primaryStage.show();
    }
    else if (PATIENT_SCENE.equals(sceneName)) {
      primaryStage.setTitle("CareFlow - Patient");
      primaryStage.setScene(patientScene);
      primaryStage.show();
    }
    else if (CREATE_ENTRY_SCENE.equals(sceneName)) {
      primaryStage.setTitle("CareFlow - Create Entry");
      primaryStage.setScene(createEntryScene);
      primaryStage.show();
    }
    else if (EDIT_ENTRY_SCENE.equals(sceneName)) {
      primaryStage.setTitle("CareFlow - Edit Entry");
      primaryStage.setScene(editEntryScene);
      primaryStage.show();
    }
  }

  public HomePageController getHomePageController() {
    return homePageController;
  }
  public PatientController getPatientController() {
    return patientController;
  }
  public CreateEntryController getCreateEntryController() {
    return createEntryController;
  }
  public EditEntryController getEditEntryController() {
    return editEntryController;
  }
}