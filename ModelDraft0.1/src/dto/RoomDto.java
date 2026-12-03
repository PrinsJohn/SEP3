package dto;

public class RoomDto
{
  private final int numberOfBeds;
  private final int roomNumber;
  private final int availableBeds;

  public RoomDto(int numberOfBeds, int roomNumber, int availableBeds) {
    this.numberOfBeds = numberOfBeds;
    this.roomNumber = roomNumber;
    this.availableBeds = availableBeds;
  }
  public int getNumberOfBeds() {
    return numberOfBeds;
  }
  public int getRoomNumber() {
    return roomNumber;
  }
  public int getAvailableBeds() {
    return availableBeds;
  }
}