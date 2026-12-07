package gui;

import dto.PatientDto;
import dto.RecordEntryDto;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import model.DepartmentModel;

public class EditEntryController
{
  @FXML private Label titleLabel;
  @FXML private TextField topicField;
  @FXML private TextArea messageArea;
  @FXML private Label errorLabel;
  private ViewHandler viewHandler;
  private DepartmentModel model;
  private PatientDto patient;
  private RecordEntryDto entry;

  public void init(ViewHandler viewHandler, DepartmentModel model) {
    this.viewHandler = viewHandler;
    this.model = model;
  }

  // Bliver kaldt fra patientsiden og fylder noten ind i felterne
  public void setEntry(PatientDto patient, RecordEntryDto entry) {
    this.patient = patient;
    this.entry = entry;
    titleLabel.setText("Edit note");
    errorLabel.setText("");

    // Noten er gemt som: topic, linjeskift, message
    String text = entry.getNoteText();
    int split = text.indexOf("\n");
    if (split >= 0) {
      topicField.setText(text.substring(0, split));
      messageArea.setText(text.substring(split + 1));
    } else {
      topicField.setText(text);
      messageArea.setText("");
    }
  }

  @FXML
  private void handleSave() {
    String topic = topicField.getText().trim();
    String message = messageArea.getText().trim();

    if (topic.isEmpty() || message.isEmpty()) {
      errorLabel.setText("Please fill in both topic and message.");
      return;
    }

    boolean saved = model.editEntry(patient.getCprNo(), entry.getEntryNo(), topic + "\n" + message);
    if (saved) {
      viewHandler.getPatientController().showPatient(patient);
      viewHandler.changeScene(ViewHandler.PATIENT_SCENE);
    } else {
      errorLabel.setText("The note could not be edited.");
    }
  }

  @FXML
  private void handleCancel() {
    viewHandler.changeScene(ViewHandler.PATIENT_SCENE);
  }
}