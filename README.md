# Hostel Room Management System

A simple, menu-driven Java mini project suitable for a 3rd-semester CSE OOP course.

## Features
- Add a student using USN, name and course.
- Add a room and set its capacity.
- Allocate an available room to a student.
- Display all students and their room allocations.
- Display room capacity, occupied beds and available beds.
- Prevent duplicate students, duplicate rooms and over-allocation.

## Java concepts used
- Classes and objects
- Constructors
- Encapsulation using private data members and public methods
- ArrayList
- Methods
- for-each loop
- do-while loop
- switch statement
- if-else conditions
- Scanner for user input

## Run in Eclipse
1. Open Eclipse.
2. Select **File → Import → Existing Projects into Workspace**.
3. Choose this project folder.
4. Open `src/HostelManagement.java`.
5. Right-click the file and select **Run As → Java Application**.
6. Use the menu in the Console.

## Run from a terminal
Use JDK 8 or later:

```bash
./run.sh
```

Or compile manually:

```bash
javac -d bin src/Student.java src/Room.java src/HostelManagement.java
java -cp bin HostelManagement
```

## Important limitation
The program stores data in ArrayLists in memory. Student and room records are cleared when the application exits. This keeps the project focused on basic Java OOP concepts.

## Project structure
- `src/Student.java` — student details and display method.
- `src/Room.java` — room capacity and occupancy.
- `src/HostelManagement.java` — menu, input, storage and room allocation.
