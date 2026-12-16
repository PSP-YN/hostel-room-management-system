# Project Explanation

## What the program does
The Hostel Room Management System is a menu-driven Java console program. It stores student and room records in two ArrayLists while the program is running. It can register students, register rooms, allocate a free room and display records.

## The three classes
- Student.java represents one student. It stores USN, name, course and room number.
- Room.java represents one hostel room. It stores room number, capacity and occupied beds.
- HostelManagement.java contains the main menu and coordinates all operations.

## Concepts used
Classes, objects, constructors, encapsulation, private data members, public getters and setters, methods, ArrayList, Scanner, for-each, do-while, switch and if-else.

## Allocation logic
1. Read the student USN and room number.
2. Find the student and room.
3. Reject the operation if either record is missing.
4. Reject the operation if the student already has a room.
5. Reject the operation if the room is full.
6. Otherwise, increase room occupancy and update the student's room number.

## Demonstration data
Student: Preethan H K
USN: 25VVCECSE0048
Course: CSE
Room: A101
Capacity: 2

After allocation, the student record should show A101 and the room should show one occupied bed and one available bed.

## Limitations
Records are stored only in memory. They disappear when the program exits. There is no database, login, web server, GUI or multithreading.

## Study documents
- LINE-BY-LINE-EXPLANATION.md explains each line of the Java source.
- VIVA-QUESTIONS.md contains questions and answers from basic to advanced.
- SHORT-NOTES.md contains quick revision points.
