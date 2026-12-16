# Hostel Room Management System — Short Notes

## Project summary
A Java console program that registers students, registers hostel rooms, allocates available beds and displays records.

## Three classes
- Student: stores USN, name, course and allocated room.
- Room: stores room number, capacity and occupied count.
- HostelManagement: displays the menu and performs operations.

## OOP concepts
- Class: blueprint for creating objects.
- Object: instance of a class.
- Constructor: initializes an object.
- Encapsulation: keeps fields private and accesses them through public methods.
- Getter: returns a private field value.
- Setter: updates a field.
- ArrayList: resizable collection of objects.
- Method: named block of code that performs an operation.

## Program flow
1. Display the menu.
2. Read the user's choice.
3. switch selects the required operation.
4. Methods validate input and update ArrayLists.
5. do-while repeats until Exit is selected.

## Room allocation conditions
1. Student must exist.
2. Room must exist.
3. Student must not already have a room.
4. Room must have a free bed.
5. Increase occupied and update the student's room number.

## Important expressions
- new Student(...) creates a Student object.
- students.add(...) stores it in the ArrayList.
- student == null means no matching student was found.
- equalsIgnoreCase() compares text without case sensitivity.
- occupied < capacity means the room has a free bed.
- occupied++ increases the occupied count by one.
- capacity - occupied gives free beds.
- return exits the current method.
- break exits a switch branch.

## Sample demonstration
Student: Preethan H K
USN: 25VVCECSE0048
Course: CSE
Room: A101
Capacity: 2
After one allocation: occupied = 1, available = 1.

## Limitations
Data is held only in memory and disappears when the program exits. There is no database, login, GUI, network server or multithreading.

## Run
```bash
cd /home/psp/projects/Hostel-Room-Management-System
javac -d bin src/Student.java src/Room.java src/HostelManagement.java
java -cp bin HostelManagement
```
