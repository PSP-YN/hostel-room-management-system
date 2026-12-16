# Hostel Room Management System — Project Explanation

## 1. Project overview
The Hostel Room Management System is a simple Java console application. It maintains student details, room details and room allocations. The user operates it through a numbered menu in the Eclipse Console.

## 2. Main features
1. Add a student.
2. Add a room with its capacity.
3. Allocate a room to a student.
4. Display all students.
5. Display all rooms and their occupancy.
6. Exit the program.

## 3. Java source files

### Student.java
The Student class represents one hostel student. Its private data members are USN, name, course and room number. The constructor initializes these values. Getter methods return the values, setRoomNumber updates the allocation, and display prints the student record.

### Room.java
The Room class represents one hostel room. It stores the room number, total capacity and occupied count. isAvailable checks whether a bed is free. allocateRoom increases the occupied count only when space is available. display prints the room details.

### HostelManagement.java
This is the main class. It contains the ArrayLists, Scanner, menu and methods for adding students, adding rooms, finding records, allocating rooms and displaying records.

## 4. OOP and Java concepts

| Concept | Where it is used |
|---|---|
| Class | Student, Room and HostelManagement |
| Object | Each Student and Room created with new |
| Constructor | Initializes Student and Room objects |
| Encapsulation | Private data members with public getter/setter methods |
| ArrayList | Stores multiple Student and Room objects |
| Method | addStudent, addRoom, allocateRoom, display and search methods |
| for-each loop | Searches and displays objects in ArrayLists |
| do-while loop | Repeats the menu until Exit is selected |
| switch | Selects the menu operation |
| if-else | Validates input and checks allocation conditions |
| Scanner | Reads input from the keyboard |

## 5. Room allocation logic
1. The user enters a student USN and room number.
2. The program searches the students ArrayList.
3. The program searches the rooms ArrayList.
4. It checks that both records exist.
5. It checks that the student has not already been allocated a room.
6. It checks that the room has an available bed.
7. If all checks pass, the room's occupied count increases and the student's room number is updated.

## 6. How to run in Eclipse
1. Import the folder as an existing Java project.
2. Open src/HostelManagement.java.
3. Select Run As → Java Application.
4. Use the numbered menu in the Console.

## 7. Sample demonstration
- Add student: USN 4VV23CS001, name Ananya, course CSE.
- Add room: room number A101, capacity 2.
- Allocate room: USN 4VV23CS001 to room A101.
- Display Students to verify the allocation.
- Display Rooms to verify occupied and available beds.

## 8. Limitations
- Records are stored only while the program is running.
- Data is not saved to a database or file.
- The application is a single-user console demonstration.
- It does not include login, billing or maintenance modules.

## 9. Future enhancements
A database, login system or graphical interface could be added in a future version. These are not part of the current mini project because the current implementation is intentionally limited to basic Java OOP topics.
