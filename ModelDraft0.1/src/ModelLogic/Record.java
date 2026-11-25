package ModelLogic;

import java.util.ArrayList;

public class Record
{
  private ArrayList<RecordEntry> recordEntries;
  private int nextEntryNo;

  public Record() {
    this.recordEntries = new ArrayList<>();
    this.nextEntryNo = 1; // Alle journaler starter med entryNo: 1
  }
  public RecordEntry addEntry(String noteText, CareTaker createdBy) {
    RecordEntry newEntry = new RecordEntry(noteText, createdBy, nextEntryNo);
    recordEntries.add(newEntry);
    nextEntryNo++;
    return newEntry;
  }

  public ArrayList<RecordEntry> getRecordEntries() {
    return recordEntries;
  }


}
