# Hostel Room Management System

A simple menu-driven Java console mini-project for the III-semester Object Oriented Programming with Java course.

## Features
- Register a student using USN, name and course.
- Register a room and set its capacity.
- Allocate an available room to a student.
- Display student records and room occupancy.
- Reject duplicate USNs, duplicate room numbers, repeated allocations and full rooms.

## Java concepts
Classes, objects, constructors, encapsulation, private fields, public methods, ArrayList, Scanner, methods, for-each, do-while, switch and if-else.

## Requirements
- JDK 8 or later.
- Eclipse IDE (optional).
- No external libraries, database, web server or internet connection.

## Run locally in Fedora/Linux terminal
1. Open Terminal.
2. Move to the project folder:
   `cd /home/psp/projects/Hostel-Room-Management-System`
3. Compile:
   `mkdir -p bin`
   `javac -d bin src/Student.java src/Room.java src/HostelManagement.java`
4. Run:
   `java -cp bin HostelManagement`

You can also run `./run.sh` from the project folder.

## Run in Eclipse
1. Open Eclipse.
2. Select File → Import → General → Existing Projects into Workspace.
3. Select the Hostel-Room-Management-System folder and finish importing.
4. Open src/HostelManagement.java.
5. Right-click inside the file and choose Run As → Java Application.
6. Enter menu choices in the Eclipse Console.

If Eclipse does not detect Java, open Window → Preferences → Java → Installed JREs, add your installed JDK and select it for the project.

## Project files
- src/Student.java — student details and methods.
- src/Room.java — room capacity and occupancy.
- src/HostelManagement.java — menu, input, searching and allocation.
- docs/LINE-BY-LINE-EXPLANATION.md — explanation of every source line.
- docs/VIVA-QUESTIONS.md — viva questions from basic to advanced.
- docs/SHORT-NOTES.md — quick revision.
- output/ — final report, presentation and short-notes PDF.

## Important limitation
Records are stored in ArrayLists in memory and are cleared when the program exits. This is intentional to keep the project focused on introductory Java OOP.

## Demonstration data
Student: Preethan H K
USN: 25VVCECSE0048
Course: CSE
Room: A101
Capacity: 2
