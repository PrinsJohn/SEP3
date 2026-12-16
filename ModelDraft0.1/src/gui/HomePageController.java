package gui;

import dto.PatientDto;
import dto.RoomDto;
import javafx.fxml.FXML;
import java.util.ArrayList;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ListCell;
import javafx.scene.layout.Pane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import model.DepartmentModel;

public class HomePageController
{
  @FXML private ListView<PatientDto> patientListView;
  @FXML private ListView<RoomDto> roomsListView;
  @FXML private Button addPatientViewButton;
  @FXML private Pane addPatientPane;
  @FXML private TextField firstNameField;
  @FXML private TextField lastNameField;
  @FXML private TextField cprField;
  @FXML private TextField addressField;
  @FXML private Label addPatientErrorMsg;
  private ViewHandler viewHandler;
  private DepartmentModel model;

  public void init(ViewHandler viewHandler, DepartmentModel model) {
    this.viewHandler = viewHandler;
    this.model = model;

    // Klik på en patient åbner patientsiden
    patientListView.setOnMouseClicked(event -> {
      PatientDto selected = patientListView.getSelectionModel().getSelectedItem();
      if (selected != null) {
        viewHandler.getPatientController().showPatient(selected);
        viewHandler.changeScene(ViewHandler.PATIENT_SCENE);
        patientListView.getSelectionModel().clearSelection();
      }
    });

    // Bestemmer hvad der står i hver række i listen
    patientListView.setCellFactory(list -> new ListCell<>()
    {
      @Override protected void updateItem(PatientDto patient, boolean empty)
      {
        super.updateItem(patient, empty);
        if (empty || patient == null) {
          setText(null);
        } else {
          String room = patient.getRoomNumber().equals("No room")
              ? patient.getAddress()
              : "Room " + patient.getRoomNumber();
          setText(patient.getFirstName() + " " + patient.getLastName() + " - " + room);
        }
      }
    });

    updatePatientList();
  }

  // Henter patienterne fra modellen og lægger dem i listen
  public void updatePatientList() {
    patientListView.getItems().clear();
    patientListView.getItems().addAll(model.getAdmittedPatients());
  }

  // ******************* MANAGE TAB -> ADD PATIENT ********************



  @FXML // Viser siden
  private void showAddPatientPane(){
    clearAddPatientPane();
    addPatientPane.setVisible(true);
  }
  @FXML
  private void clearAddPatientPane(){
    firstNameField.clear();
    lastNameField.clear();
    cprField.clear();
    addressField.clear();
    addPatientPane.setVisible(false);
    addPatientErrorMsg.setVisible(false);
  }

  @FXML
  private void createNewPatient(){
    String f = firstNameField.getText().trim();
    String l = lastNameField.getText().trim();
    String c = cprField.getText().trim();
    String a = addressField.getText().trim();

    if (f.isEmpty() || l.isEmpty() || c.isEmpty() || a.isEmpty()) {
      addPatientErrorMsg.setText("Fill out all information");
      addPatientErrorMsg.setVisible(true);
      return;
    }
    if (!c.matches("\\d{6}-\\d{4}")) { // Mega ai formattering. Ved ikke om man kunne have løst det med "char"?
      addPatientErrorMsg.setText("CPR nr must be formated: xxxxxx-xxxx");
      addPatientErrorMsg.setVisible(true);
      return;
    }
    if (model.addPatient(f,l,c,a)){
      clearAddPatientPane();
      updatePatientList();
      viewHandler.getPatientController().showPatient(model.getPatientById(c));
      viewHandler.changeScene(ViewHandler.PATIENT_SCENE);
    } else {
      addPatientErrorMsg.setText("Patient already exists in system");
      addPatientErrorMsg.setVisible(true);
    }
  }







}