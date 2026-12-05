package gui;

import dto.PatientDto;
import javafx.fxml.FXML;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import model.DepartmentModel;

public class HomePageController
{
  @FXML private ListView<PatientDto> patientListView;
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
              ? "No room"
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

}