# Complete Project Explanation — Hostel Room Management System

## 1. Purpose
The project is a small hostel record and room-allocation system. It demonstrates Java classes, objects, constructors, encapsulation, ArrayList, loops, conditions and methods through a browser-based interface.

## 2. Architecture
The browser loads `index.html`, `style.css` and `app.js` from the Java HTTP server. HTML defines the pages and forms. CSS retains the HostelHub design. JavaScript handles clicks and calls the API using `fetch()`. `HostelServer.java` receives those requests, validates them, changes Java objects and returns JSON.

## 3. Data storage
The server declares two class-level collections: `ArrayList<Student> students` and `ArrayList<Room> rooms`. Each student or room is an object stored in its corresponding list. These lists are in RAM, not in a database or file. When the server process stops, its memory is released; a new run creates new empty lists. The UI does not store the authoritative records.

## 4. Java classes
### Student.java
Represents one student. Private fields store USN, name, course, phone, room number and fee status. The constructor initializes the fields. Getters return values and setters update editable values.

### Room.java
Represents one hostel room. It stores room number, type, capacity and occupied beds. Available beds are calculated as `capacity - occupied`. `isAvailable()` checks whether a bed is free. `allocateRoom()` increases occupancy only when capacity permits. `vacateRoom()` decreases occupancy only when at least one bed is occupied.

### HostelManagement.java
Provides the console-based version of the basic student and room allocation workflow. It is useful for understanding the OOP logic separately from the browser interface.

### HostelServer.java
Starts the built-in Java `HttpServer` on port 8080. `handleRequest()` routes each URL and HTTP method. `addStudent()` and `addRoom()` validate and create objects. `studentAction()` updates, deletes, allocates or vacates a student's record. `deleteRoom()` finds a room and allows removal only when the occupied count is zero and no student references the room. Search methods find objects in the ArrayLists. JSON methods send current data to the browser.

## 5. Important room-removal safety rule
The browser sends `DELETE /api/rooms/{roomNumber}`. Java finds the room. If it does not exist, the server returns 404. If it has occupied beds, the server returns an error. It also checks student records to prevent deleting a room that is still referenced. Only an empty, unreferenced room is removed from the rooms ArrayList.

## 6. Request methods
- GET retrieves students, rooms or dashboard totals.
- POST creates a student or room, or performs an allocation/vacate action.
- PUT updates a student.
- DELETE removes a student or an empty room.

## 7. Demonstration
Add two rooms, add students, allocate beds, fill one room, show the full-room rejection, edit and vacate a student, demonstrate that an occupied room cannot be deleted, then remove the empty room.

## 8. Limitations
This is a local, single-user academic demonstration. It has no database persistence, authentication, role management or payment processing. Records are cleared on server restart. The fee field is only a Paid/Pending label.
