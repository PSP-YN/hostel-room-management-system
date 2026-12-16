public class Room {
    private String roomNumber;
    private String type;
    private int capacity;
    private int occupied;

    public Room(String roomNumber, int capacity) {
        this(roomNumber, "Standard", capacity);
    }

    public Room(String roomNumber, String type, int capacity) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.capacity = capacity;
        this.occupied = 0;
    }

    public String getRoomNumber() { return roomNumber; }
    public String getType() { return type; }
    public int getCapacity() { return capacity; }
    public int getOccupied() { return occupied; }
    public int getAvailable() { return capacity - occupied; }
    public boolean isAvailable() { return occupied < capacity; }

    public void allocateRoom() {
        if (isAvailable()) occupied++;
    }

    public void addStudent() { allocateRoom(); }

    public void vacateRoom() {
        if (occupied > 0) occupied--;
    }

    public void display() {
        System.out.println(roomNumber + "\t" + capacity + "\t" + occupied
                + "\t" + getAvailable());
    }
}
