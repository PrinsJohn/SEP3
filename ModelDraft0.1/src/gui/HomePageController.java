package gui;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import model.DepartmentModel;

public class HomePageController
{
  @FXML private ListView<String> patientListView;
  private ViewHandler viewHandler;
  private DepartmentModel model;

  public void init(ViewHandler viewHandler, DepartmentModel model) {
    this.viewHandler = viewHandler;
    this.model = model;

    patientListView.getItems().add("Anna Jensen");
    patientListView.getItems().add("Peter Hansen");

  }
}