# PROJECT EXPLANATION – SIMPLE VERSION

The system stores student and room details. The HTML page provides forms to add students, add rooms and allocate available beds.

## Java files
- Student.java: one student object.
- Room.java: one room object and its bed count.
- HostelServer.java: starts the local server, stores ArrayList objects and processes form requests.

## Concepts to explain
1. Class: a blueprint for objects.
2. Object: an instance of a class.
3. Constructor: assigns initial values.
4. Encapsulation: private variables are accessed using public methods.
5. ArrayList: stores multiple objects.
6. for loop: searches through students or rooms.
7. if condition: checks duplicate values and available beds.
8. Method: a named block of code that performs a task.

## How the page connects to Java
The browser displays web/index.html. JavaScript reads form data and sends it to the Java server. The Java server updates the ArrayList and sends the current records back as JSON. JavaScript displays the updated information in the tables.

## Eclipse demonstration
1. Import the project as an existing Java project.
2. Select JDK 17.
3. Run src/HostelServer.java as a Java Application.
4. Open http://localhost:8080.
5. Add a student and a room.
6. Allocate the student to the room.
7. Show the updated occupancy and available beds.

## Limitation
Records are stored in memory only. They reset when the Java application stops. This is an academic demonstration project.
