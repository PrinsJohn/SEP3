package gui;

import dto.PatientDto;
import dto.RecordEntryDto;
import java.util.ArrayList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import java.util.Optional;
import model.DepartmentModel;

public class PatientController
{
  @FXML private Button editNoteButton;
  @FXML private Button showOriginalButton;
  @FXML private Button assignToRoomButtom;
  @FXML private Label nameLabel;
  @FXML private Label cprLabel;
  @FXML private Label addressLabel;
  @FXML private Label roomLabel;
  @FXML private ListView<String> entryListView;
  private ViewHandler viewHandler;
  private DepartmentModel model;
  private PatientDto selectedPatient;

  // Her gemmer vi noterne, så vi kan finde den, man har trykket på
  private ArrayList<RecordEntryDto> entries = new ArrayList<>();

  public void init(ViewHandler viewHandler, DepartmentModel model) {
    this.viewHandler = viewHandler;
    this.model = model;
    hideButtons();
  }

  // Bliver kaldt, når en patient er valgt, og når en note er gemt eller rettet
  public void showPatient(PatientDto patient) {
    selectedPatient = patient;
    nameLabel.setText(patient.getFirstName() + " " + patient.getLastName());
    cprLabel.setText("CPR: " + patient.getCprNo());
    addressLabel.setText("Address: " + patient.getAddress());
    roomLabel.setText("Room: " + patient.getRoomNumber());

    // Hent noterne fra modellen og tøm listen på skærmen
    entries = model.getEntries(patient.getCprNo());
    entryListView.getItems().clear();

    // Gå igennem alle noter og lav en tekst til hver af dem
    for (RecordEntryDto entry : entries) {
      String text = entry.getNoteText();
      String topic = text;
      String message = "";
      int split = text.indexOf("\n");
      if (split >= 0) {
        topic = text.substring(0, split);
        message = text.substring(split + 1);
      }

      String header = entry.getEntryDateTime() + "  -  " + entry.getCreatedByName();
      if (entry.isEdited()) {
        header = header + "  (edited)";
      }

      entryListView.getItems().add(header + "\nTopic: " + topic + "\n" + message);
    }

    hideButtons();
  }

  // Finder den note, man har trykket på i listen
  private RecordEntryDto getSelectedEntry() {
    int index = entryListView.getSelectionModel().getSelectedIndex();
    if (index < 0) {
      return null; // der er ikke trykket på noget
    }
    return entries.get(index);
  }

  // Skjuler begge knapper
  private void hideButtons() {
    editNoteButton.setVisible(false);
    editNoteButton.setManaged(false);
    showOriginalButton.setVisible(false);
    showOriginalButton.setManaged(false);
  }

  // Bliver kaldt, når man trykker på en note i listen
  @FXML
  private void handleNoteSelected() {
    hideButtons();

    RecordEntryDto entry = getSelectedEntry();
    if (entry == null) {
      return;
    }

    // Edit vises kun på ens egne noter
    if (entry.isEditable()) {
      editNoteButton.setVisible(true);
      editNoteButton.setManaged(true);
    }

    // Show original vises kun på rettede noter
    if (entry.isEdited()) {
      showOriginalButton.setVisible(true);
      showOriginalButton.setManaged(true);
    }
  }

  // Viser en lille besked på skærmen
  private void showMessage(String text) {
    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setHeaderText(null);
    alert.setContentText(text);
    alert.showAndWait();
  }

  @FXML
  private void handleBack() {
    viewHandler.changeScene(ViewHandler.HOME_PAGE_SCENE);
  }

  @FXML
  private void handleAddNote() {
    viewHandler.getCreateEntryController().setPatient(selectedPatient);
    viewHandler.changeScene(ViewHandler.CREATE_ENTRY_SCENE);
  }

  @FXML
  private void handleEditNote() {
    RecordEntryDto entry = getSelectedEntry();

    if (entry == null) {
      showMessage("Select a note first.");
      return;
    }
    if (!entry.isEditable()) {
      showMessage("You can only edit your own notes.");
      return;
    }

    viewHandler.getEditEntryController().setEntry(selectedPatient, entry);
    viewHandler.changeScene(ViewHandler.EDIT_ENTRY_SCENE);
  }

  @FXML
  private void handleShowOriginal() {
    RecordEntryDto entry = getSelectedEntry();

    if (entry == null) {
      showMessage("Select a note first.");
      return;
    }
    if (!entry.isEdited()) {
      showMessage("This note has not been edited.");
      return;
    }

    showMessage("Original note:\n\n" + entry.getOriginalText());
  }

  @FXML
  private void handleRemovePatientButton(){
    Alert alert = new Alert(AlertType.CONFIRMATION);
    alert.setTitle("CONFIRM REMOVAL OF PATIENT");
    alert.setHeaderText("Are you sure you want to remove patient?");
    alert.setContentText("This action is irreversible and is for TESTING PURPOSES ONLY");

    Optional<ButtonType> result = alert.showAndWait();

    if (result.isPresent() && result.get() == ButtonType.OK) {
      // Brugeren trykkede OK / Confirm
      model.removePatient(selectedPatient.getCprNo());
      viewHandler.getHomePageController().updatePatientList();
      selectedPatient = null;
      handleBack();
    }
  }

}
