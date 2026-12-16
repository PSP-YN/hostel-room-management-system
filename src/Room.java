public class Room {
    private String roomNumber;
    private int capacity, occupied;
    public Room(String roomNumber, int capacity) {
        this.roomNumber = roomNumber; this.capacity = capacity; this.occupied = 0;
    }
    public String getRoomNumber() { return roomNumber; }
    public int getCapacity() { return capacity; }
    public int getOccupied() { return occupied; }
    public int getAvailable() { return capacity - occupied; }
    public void addStudent() { if (occupied < capacity) occupied++; }
}
