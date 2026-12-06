package model;

import java.util.ArrayList;
import java.io.Serializable; // Til persistence

public class Record implements Serializable // Til persistence (at gemme filer)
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
  public RecordEntry getEntryById(int entryNo) {
    for (RecordEntry entry : recordEntries) {
      if (entry.getEntryNo() == entryNo) {
        return entry;
      }
    }
    return null;
  }
  public ArrayList<RecordEntry> searchEntries(String searchTerm) {
    ArrayList<RecordEntry> list = new ArrayList<>();
    for (RecordEntry entry : recordEntries) {
      if (entry.containsText(searchTerm)) {
        list.add(entry);
      }
    }
    return list;
  }
  public ArrayList<RecordEntry> getRecordEntries() {
    return recordEntries;
  }
}
