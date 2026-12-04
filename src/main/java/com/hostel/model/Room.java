package com.hostel.model;

// This class stores the details and occupancy of one hostel room.
public class Room {

    private final String number;
    private final String type;
    private final int capacity;
    private int occupied;

    // Create a room with its number, type, capacity and current occupancy.
    public Room(String number, String type, int capacity, int occupied) {
        this.number = number;
        this.type = type;
        this.capacity = capacity;
        this.occupied = occupied;
    }

    // Getter methods provide access to the room details.
    public String getNumber() {
        return number;
    }

    public String getType() {
        return type;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getOccupied() {
        return occupied;
    }

    // Available beds = total beds - occupied beds.
    public int getAvailable() {
        return capacity - occupied;
    }

    // Return true when at least one bed is free.
    public boolean hasSpace() {
        return occupied < capacity;
    }

    // Increase occupancy by one when a student gets this room.
    public void occupy() {
        if (!hasSpace()) {
            throw new IllegalStateException("Room is full");
        }

        occupied++;
    }

    // Decrease occupancy when a student leaves the room.
    public void vacate() {
        if (occupied > 0) {
            occupied--;
        }
    }
}
