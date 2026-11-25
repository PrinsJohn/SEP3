package GUI;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class ViewHandler
{
  private Stage primaryStage;
  private Scene simpleGUIScene;
  private ChooseUserController chooseUserController;

  public ViewHandler(Stage primaryStage)
  {
    this.primaryStage = primaryStage;
    this.primaryStage.setTitle("Test Window");
    FXMLLoader loader = new FXMLLoader();
    String fileName = "ChooseUserView.fxml";
    loader.setLocation(getClass().getResource(fileName)); //OBS: Filnavn - vi beskytter os med try/catch
    try
    {
      simpleGUIScene = new Scene(loader.load());

      chooseUserController = loader.getController();
      chooseUserController.init(this);
      this.primaryStage.setScene(simpleGUIScene);
    }
    catch (IOException e)
    {
      System.out.println("failed to load " + fileName);
      System.exit(1);
    }
    primaryStage.show();
  }
}