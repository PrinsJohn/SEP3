package dto;
import dto.RecordEntryDto;

public class RecordEntryDto
{
  private final int entryNo;
  private final String noteText;
  private final String createdByName;
  private final String entryDateTime;
  private final boolean edited;
  private final String editedByName;   // "" hvis aldrig redigeret
  private final String editedDateTime; // "" hvis aldrig redigeret
  private final boolean deleted;
  private final boolean editable;// true hvis den aktuelle plejer må redigere og slette noten
  private String originalText; // når noget bliver ændret kalder den original tekst

  public String getOriginalText()
  {
    return originalText;
  }

  public RecordEntryDto(int entryNo, String noteText, String createdByName, String entryDateTime,
      boolean edited, String editedByName, String editedDateTime,
      boolean deleted, boolean editable, String originalText) {
    this.entryNo = entryNo;
    this.noteText = noteText;
    this.createdByName = createdByName;
    this.entryDateTime = entryDateTime;
    this.edited = edited;
    this.editedByName = editedByName;
    this.editedDateTime = editedDateTime;
    this.deleted = deleted;
    this.editable = editable;
    this.originalText = originalText;
  }
  public int getEntryNo() {return entryNo;}
  public String getNoteText() {return noteText;}
  public String getCreatedByName() {return createdByName;}
  public String getEntryDateTime() {return entryDateTime;}
  public boolean isEdited() {return edited;}
  public String getEditedByName() {return editedByName;}
  public String getEditedDateTime() {return editedDateTime;}
  public boolean isDeleted() {return deleted;}
  public boolean isEditable() {return editable;}
}