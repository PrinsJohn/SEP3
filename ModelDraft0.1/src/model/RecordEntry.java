package model;

import java.time.LocalDateTime;
import java.io.Serializable; // Til persistence

public class RecordEntry implements Serializable // Til persistence (at gemme filer)
{
  private int entryNo;
  private String noteText;      // Den aktuelle tekst
  private String originalText;  // Den første tekst - bliver aldrig ændret
  private CareTaker createdBy;
  private LocalDateTime entryDateTime;
  private CareTaker editedBy;           // null hvis noten aldrig er redigeret
  private LocalDateTime editedDateTime; // null hvis noten aldrig er redigeret
  private boolean deleted;

  public RecordEntry(String noteText, CareTaker createdBy, int entryNo) {
    this.entryNo = entryNo;
    this.noteText = noteText;
    this.originalText = noteText;
    this.createdBy = createdBy;
    this.entryDateTime = LocalDateTime.now();
    this.editedBy = null;
    this.editedDateTime = null;
    this.deleted = false;
  }

  public void edit(String newText, CareTaker editor) {
    this.noteText = newText;
    this.editedBy = editor;
    this.editedDateTime = LocalDateTime.now();
  }
  public void markAsDeleted() {
    this.deleted = true;
  }
  public boolean isCreatedBy(CareTaker careTaker) {
    return createdBy.equals(careTaker); // Person.equals sammenligner cpr
  }
  public boolean containsText(String searchTerm) {
    return noteText.toLowerCase().contains(searchTerm.toLowerCase());
  }
  public boolean isEdited() { // Returnerer true/false alt efter om editedBy har en værdi
    return editedBy != null;
  }
  public boolean isDeleted() {
    return deleted;
  }

  public int getEntryNo() {return entryNo;}
  public String getNoteText() {return noteText;}
  public String getOriginalText() {return originalText;}
  public CareTaker getCreatedBy() {return createdBy;}
  public LocalDateTime getEntryDateTime() {return entryDateTime;}
  public CareTaker getEditedBy() {return editedBy;}
  public LocalDateTime getEditedDateTime() {return editedDateTime;}
}

