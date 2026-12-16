public class Room {
    private String roomNumber;
    private int capacity;
    private int occupied;

    public Room(String roomNumber, int capacity) {
        this.roomNumber = roomNumber;
        this.capacity = capacity;
        this.occupied = 0;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getOccupied() {
        return occupied;
    }

    public boolean isAvailable() {
        return occupied < capacity;
    }

    public void allocateRoom() {
        if (isAvailable()) {
            occupied++;
        }
    }

    public void display() {
        System.out.println(roomNumber + "\t" + capacity + "\t" + occupied
                + "\t" + (capacity - occupied));
    }
}
