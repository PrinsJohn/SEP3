package gui;

import dto.PatientDto;
import java.util.ArrayList;
import java.util.Optional;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import model.DepartmentModel;

public class CreateEntryController
{
  // En skabelon er et navn plus en færdig topic og besked
  private static class Template {
    private final String name;
    private final String topic;
    private final String message;

    private Template(String name, String topic, String message) {
      this.name = name;
      this.topic = topic;
      this.message = message;
    }

    @Override public String toString() {
      return name; // Det er navnet, der vises i listen
    }
  }

  // Skabelonerne ligger her, så længe programmet kører
  private static final ArrayList<Template> templates = new ArrayList<>();
  static {
    templates.add(new Template("Daily check", "Daily check",
        "Condition: \nMeasurements: \nNotes: "));
    templates.add(new Template("Medication given", "Medication",
        "Medication: \nDose: \nTime: "));
  }

  @FXML private Label patientLabel;
  @FXML private TextField topicField;
  @FXML private TextArea messageArea;
  @FXML private Label errorLabel;
  private ViewHandler viewHandler;
  private DepartmentModel model;
  private PatientDto patient;

  public void init(ViewHandler viewHandler, DepartmentModel model) {
    this.viewHandler = viewHandler;
    this.model = model;
  }

  // Bliver kaldt fra patientsiden, så vi ved hvem noten er til
  public void setPatient(PatientDto patient) {
    this.patient = patient;
    patientLabel.setText("New note for " + patient.getFirstName() + " " + patient.getLastName());
    topicField.clear();
    messageArea.clear();
    errorLabel.setText("");
  }

  @FXML
  private void handleUseTemplate() {
    if (templates.isEmpty()) {
      errorLabel.setText("There are no templates yet. Create one first.");
      return;
    }
    ChoiceDialog<Template> dialog = new ChoiceDialog<>(templates.get(0), templates);
    dialog.setTitle("Use template");
    dialog.setHeaderText("Choose a template");
    dialog.setContentText("Template:");
    Optional<Template> result = dialog.showAndWait();
    result.ifPresent(template -> {
      topicField.setText(template.topic);
      messageArea.setText(template.message);
      errorLabel.setText("");
    });
  }

  @FXML
  private void handleCreateTemplate() {
    String topic = topicField.getText().trim();
    String message = messageArea.getText().trim();
    if (topic.isEmpty() && message.isEmpty()) {
      errorLabel.setText("Write the topic and message you want to save as a template first.");
      return;
    }
    TextInputDialog dialog = new TextInputDialog();
    dialog.setTitle("Create template");
    dialog.setHeaderText("Give your template a name");
    dialog.setContentText("Name:");
    Optional<String> result = dialog.showAndWait();
    result.ifPresent(name -> {
      if (!name.trim().isEmpty()) {
        templates.add(new Template(name.trim(), topic, message));
        errorLabel.setText("Template saved: " + name.trim());
      }
    });
  }

  @FXML
  private void handleSave() {
    String topic = topicField.getText().trim();
    String message = messageArea.getText().trim();

    // Kontrol: er der skrevet noget?
    if (topic.isEmpty() || message.isEmpty()) {
      errorLabel.setText("Please fill in both topic and message.");
      return;
    }

    boolean saved = model.addEntry(patient.getCprNo(), topic + "\n" + message);
    if (saved) {
      viewHandler.getPatientController().showPatient(patient);
      viewHandler.changeScene(ViewHandler.PATIENT_SCENE);
    } else {
      errorLabel.setText("The note could not be saved.");
    }
  }

  @FXML
  private void handleCancel() {
    viewHandler.changeScene(ViewHandler.PATIENT_SCENE);
  }
}