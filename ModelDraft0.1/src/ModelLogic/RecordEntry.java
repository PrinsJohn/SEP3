package ModelLogic;

import java.time.LocalDate;

public class RecordEntry
{
  private LocalDate entryDate;
  private String noteText;
  private CareTaker createdBy;
  private int entryNo;

  public RecordEntry(String noteText, CareTaker createdBy, int entryNo) {
    this.entryDate = LocalDate.now();
    this.noteText = noteText;
    this.createdBy = createdBy;
    this.entryNo = entryNo;
  }

  public LocalDate getEntryDate() {
    return entryDate;
  }
  public void setEntryDate(LocalDate entryDate) {
    this.entryDate = entryDate;
  }
  public String getNoteText() {
    return noteText;
  }
  public void setNoteText(String noteText) {
    this.noteText = noteText;
  }
  public CareTaker getCreatedBy() {
    return createdBy;
  }
  public void setCreatedBy(CareTaker createdBy) {
    this.createdBy = createdBy;
  }
  public int getEntryNo() {
    return entryNo;
  }
  public void setEntryNo(int entryNo) {
    this.entryNo = entryNo;
  }


}

