package gui;

import dto.PatientDto;
import dto.RecordEntryDto;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import model.DepartmentModel;

public class PatientController
{
  @FXML private Label nameLabel;
  @FXML private Label cprLabel;
  @FXML private Label addressLabel;
  @FXML private Label roomLabel;
  @FXML private ListView<RecordEntryDto> entryListView;
  private ViewHandler viewHandler;
  private DepartmentModel model;
  private PatientDto selectedPatient;

  public void init(ViewHandler viewHandler, DepartmentModel model) {
    this.viewHandler = viewHandler;
    this.model = model;

    // Bestemmer hvordan hver note ser ud i listen
    entryListView.setCellFactory(list -> new ListCell<RecordEntryDto>()
    {
      @Override protected void updateItem(RecordEntryDto entry, boolean empty)
      {
        super.updateItem(entry, empty);
        if (empty || entry == null) {
          setText(null);
        } else {
          String header = entry.getEntryDateTime() + "  -  " + entry.getCreatedByName();
          String text = entry.getNoteText();
          int split = text.indexOf("\n");
          if (split >= 0) {
            String topic = text.substring(0, split);
            String message = text.substring(split + 1);
            setText(header + "\nTopic: " + topic + "\n" + message);
          } else {
            setText(header + "\n" + text);
          }
          setWrapText(true);
          setPrefWidth(0);
        }
      }
    });
  }

  // Bliver kaldt, når en patient er valgt, og når en note er gemt
  public void showPatient(PatientDto patient) {
    selectedPatient = patient;
    nameLabel.setText(patient.getFirstName() + " " + patient.getLastName());
    cprLabel.setText("CPR: " + patient.getCprNo());
    addressLabel.setText("Address: " + patient.getAddress());
    roomLabel.setText("Room: " + patient.getRoomNumber());
    entryListView.getItems().setAll(model.getEntries(patient.getCprNo()));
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
}