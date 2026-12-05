package com.hostel.service;

import com.hostel.model.Room;
import com.hostel.model.Student;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// This class contains the main rules of the hostel management system.
public class HostelService {

    // Maps store records using USN or room number as the unique key.
    private final Map<String, Student> students = new LinkedHashMap<>();
    private final Map<String, Room> rooms = new LinkedHashMap<>();

    // All saved data is kept in the project's data folder.
    private final Path dataFolder = Paths.get("data");

    // Constructor: create the data folder, load saved records and add demo data if empty.
    public HostelService() throws IOException {
        Files.createDirectories(dataFolder);
        loadData();

        if (rooms.isEmpty()) {
            addRoom("A-101", "2 Sharing", 2);
            addRoom("A-102", "3 Sharing", 3);
            addRoom("B-201", "2 Sharing", 2);
            addRoom("B-202", "Single", 1);
        }

        if (students.isEmpty()) {
            addStudent("4VV23CS001", "Aarav Kumar", "CSE",
                    "9876543210", "A-101", "Paid");
            addStudent("4VV23CS002", "Ananya Rao", "CSE",
                    "9876543211", "A-101", "Pending");
            addStudent("4VV23CS003", "Rohan Shetty", "ISE",
                    "9876543212", "A-102", "Paid");
        }
    }

    // Return detached Student copies so request handlers cannot change stored records directly.
    public synchronized Collection<Student> students() {
        List<Student> result = new ArrayList<>();

        for (Student student : students.values()) {
            result.add(new Student(
                    student.getUsn(),
                    student.getName(),
                    student.getCourse(),
                    student.getPhone(),
                    student.getRoom(),
                    student.getFee()
            ));
        }

        return result;
    }

    // Return detached Room copies so request handlers cannot change stored occupancy directly.
    public synchronized Collection<Room> rooms() {
        List<Room> result = new ArrayList<>();

        for (Room room : rooms.values()) {
            result.add(new Room(
                    room.getNumber(),
                    room.getType(),
                    room.getCapacity(),
                    room.getOccupied()
            ));
        }

        return result;
    }

    // Remove extra spaces and commas before writing a value to a CSV file.
    private String clean(String value) {
        if (value == null) {
            return "";
        }

        return value.trim().replace(",", " ");
    }

    // Accept only Paid or Pending as the fee status.
    private String cleanFee(String value) {
        if ("Paid".equalsIgnoreCase(value)) {
            return "Paid";
        }

        return "Pending";
    }

    // Add a new student and optionally assign a room.
    public synchronized void addStudent(String usn, String name, String course,
                                         String phone, String roomNumber, String fee)
            throws IOException {

        usn = clean(usn).toUpperCase();
        name = clean(name);

        if (usn.isEmpty() || name.isEmpty()) {
            throw new IllegalArgumentException("USN and name are required");
        }

        if (students.containsKey(usn)) {
            throw new IllegalArgumentException("USN already exists");
        }

        // If a room number was supplied, check that the room exists and has space.
        if (roomNumber != null && !roomNumber.isEmpty()) {
            Room room = rooms.get(roomNumber);

            if (room == null) {
                throw new IllegalArgumentException("Room not found");
            }

            if (!room.hasSpace()) {
                throw new IllegalArgumentException("Room is full");
            }

            room.occupy();
        }

        Student student = new Student(
                usn, name, clean(course), clean(phone),
                roomNumber == null ? "" : roomNumber, cleanFee(fee)
        );

        students.put(usn, student);
        saveData();
    }

    // Update a student's name, course, phone number and fee status.
    public synchronized void update(String usn, String name, String course,
                                     String phone, String fee) throws IOException {

        Student student = students.get(usn);

        if (student == null) {
            throw new IllegalArgumentException("Student not found");
        }

        student.update(clean(name), clean(course), clean(phone), cleanFee(fee));
        saveData();
    }

    // Delete a student and free the bed assigned to that student.
    public synchronized void delete(String usn) throws IOException {
        Student student = students.remove(usn);

        if (student == null) {
            throw new IllegalArgumentException("Student not found");
        }

        Room room = rooms.get(student.getRoom());

        if (room != null) {
            room.vacate();
        }

        saveData();
    }

    // Move a student into a room, freeing the old room if necessary.
    public synchronized void allocate(String usn, String roomNumber) throws IOException {
        Student student = students.get(usn);
        Room newRoom = rooms.get(roomNumber);

        if (student == null || newRoom == null) {
            throw new IllegalArgumentException("Student or room not found");
        }

        if (student.getRoom().equals(roomNumber)) {
            throw new IllegalArgumentException("Already allocated to this room");
        }

        if (!newRoom.hasSpace()) {
            throw new IllegalArgumentException("Room is full");
        }

        Room oldRoom = rooms.get(student.getRoom());

        if (oldRoom != null) {
            oldRoom.vacate();
        }

        newRoom.occupy();
        student.assignRoom(roomNumber);
        saveData();
    }

    // Remove a student's room allocation without deleting the student.
    public synchronized void vacate(String usn) throws IOException {
        Student student = students.get(usn);

        if (student == null) {
            throw new IllegalArgumentException("Student not found");
        }

        if (student.getRoom().isEmpty()) {
            throw new IllegalArgumentException("No room allocation");
        }

        Room room = rooms.get(student.getRoom());

        if (room != null) {
            room.vacate();
        }

        student.assignRoom("");
        saveData();
    }

    // Add a room after checking its number and bed capacity.
    public synchronized void addRoom(String number, String type, int capacity)
            throws IOException {

        number = clean(number).toUpperCase();

        if (number.isEmpty() || capacity < 1 || capacity > 10) {
            throw new IllegalArgumentException("Capacity must be between 1 and 10");
        }

        if (rooms.containsKey(number)) {
            throw new IllegalArgumentException("Room already exists");
        }

        Room room = new Room(number, clean(type), capacity, 0);
        rooms.put(number, room);
        saveData();
    }

    // Read room and student records from the two CSV files.
    private void loadData() throws IOException {
        Path roomFile = dataFolder.resolve("rooms.csv");

        if (Files.exists(roomFile)) {
            List<String> lines = Files.readAllLines(roomFile);

            for (String line : lines) {
                String[] values = line.split(",", -1);

                if (values.length == 4) {
                    Room room = new Room(
                            values[0], values[1],
                            Integer.parseInt(values[2]),
                            Integer.parseInt(values[3])
                    );

                    rooms.put(room.getNumber(), room);
                }
            }
        }

        Path studentFile = dataFolder.resolve("students.csv");

        if (Files.exists(studentFile)) {
            List<String> lines = Files.readAllLines(studentFile);

            for (String line : lines) {
                String[] values = line.split(",", -1);

                if (values.length == 6) {
                    Student student = new Student(
                            values[0], values[1], values[2],
                            values[3], values[4], values[5]
                    );

                    students.put(student.getUsn(), student);
                }
            }
        }
    }

    // Write all current room and student records back to their CSV files.
    private void saveData() throws IOException {
        List<String> roomLines = new ArrayList<>();

        for (Room room : rooms.values()) {
            String line = room.getNumber() + ","
                    + room.getType() + ","
                    + room.getCapacity() + ","
                    + room.getOccupied();

            roomLines.add(line);
        }

        List<String> studentLines = new ArrayList<>();

        for (Student student : students.values()) {
            String line = student.getUsn() + ","
                    + student.getName() + ","
                    + student.getCourse() + ","
                    + student.getPhone() + ","
                    + student.getRoom() + ","
                    + student.getFee();

            studentLines.add(line);
        }

        Files.write(dataFolder.resolve("rooms.csv"), roomLines);
        Files.write(dataFolder.resolve("students.csv"), studentLines);
    }
}
