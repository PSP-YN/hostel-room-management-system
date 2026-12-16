import java.util.ArrayList;
import java.util.Scanner;

public class HostelManagement {

    static ArrayList<Student> students = new ArrayList<Student>();
    static ArrayList<Room> rooms = new ArrayList<Room>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n--- HOSTEL ROOM MANAGEMENT SYSTEM ---");
            System.out.println("1. Add Student");
            System.out.println("2. Add Room");
            System.out.println("3. Allocate Room");
            System.out.println("4. Display Students");
            System.out.println("5. Display Rooms");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = readNumber();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    addRoom();
                    break;
                case 3:
                    allocateRoom();
                    break;
                case 4:
                    displayStudents();
                    break;
                case 5:
                    displayRooms();
                    break;
                case 6:
                    System.out.println("Thank you for using the system.");
                    break;
                default:
                    System.out.println("Invalid choice. Enter a number from 1 to 6.");
            }
        } while (choice != 6);

        sc.close();
    }

    static int readNumber() {
        while (!sc.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            sc.next();
        }
        int number = sc.nextInt();
        sc.nextLine();
        return number;
    }

    static void addStudent() {
        System.out.print("Enter student USN: ");
        String usn = sc.nextLine().trim();

        if (usn.isEmpty() || findStudent(usn) != null) {
            System.out.println("Invalid or duplicate USN.");
            return;
        }

        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter course: ");
        String course = sc.nextLine().trim();

        if (name.isEmpty() || course.isEmpty()) {
            System.out.println("Name and course cannot be empty.");
            return;
        }

        students.add(new Student(usn, name, course));
        System.out.println("Student added successfully.");
    }

    static void addRoom() {
        System.out.print("Enter room number: ");
        String roomNumber = sc.nextLine().trim();

        if (roomNumber.isEmpty() || findRoom(roomNumber) != null) {
            System.out.println("Invalid or duplicate room number.");
            return;
        }

        System.out.print("Enter room capacity: ");
        int capacity = readNumber();

        if (capacity <= 0) {
            System.out.println("Capacity must be greater than zero.");
            return;
        }

        rooms.add(new Room(roomNumber, capacity));
        System.out.println("Room added successfully.");
    }

    static void allocateRoom() {
        System.out.print("Enter student USN: ");
        String usn = sc.nextLine().trim();

        System.out.print("Enter room number: ");
        String roomNumber = sc.nextLine().trim();

        Student student = findStudent(usn);
        Room room = findRoom(roomNumber);

        if (student == null) {
            System.out.println("Student not found.");
        } else if (room == null) {
            System.out.println("Room not found.");
        } else if (!student.getRoomNumber().equals("Not Allocated")) {
            System.out.println("This student already has a room.");
        } else if (!room.isAvailable()) {
            System.out.println("This room is full.");
        } else {
            room.allocateRoom();
            student.setRoomNumber(room.getRoomNumber());
            System.out.println("Room allocated successfully.");
        }
    }

    static Student findStudent(String usn) {
        for (Student student : students) {
            if (student.getUsn().equalsIgnoreCase(usn)) {
                return student;
            }
        }
        return null;
    }

    static Room findRoom(String roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber().equalsIgnoreCase(roomNumber)) {
                return room;
            }
        }
        return null;
    }

    static void displayStudents() {
        System.out.println("\nUSN\tName\tCourse\tRoom Number");
        for (Student student : students) {
            student.display();
        }
        if (students.isEmpty()) {
            System.out.println("No students added.");
        }
    }

    static void displayRooms() {
        System.out.println("\nRoom\tCapacity\tOccupied\tAvailable");
        for (Room room : rooms) {
            room.display();
        }
        if (rooms.isEmpty()) {
            System.out.println("No rooms added.");
        }
    }
}
