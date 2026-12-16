# Browser UI and Java Server — Simple Explanation

## 1. What the user sees
The browser shows the existing HostelHub dashboard. It has three pages:
- Overview: total students, total rooms, occupied beds, available beds and recent registrations.
- Students: register, search, edit, allocate, vacate and delete student records.
- Rooms: add rooms, view capacity and occupancy, and remove empty rooms. Java rejects deletion if a room has an occupant or a student record still points to it.

The design is in `web/css/style.css`. The page structure is in `web/index.html`.

## 2. How HTML, CSS, JavaScript and Java work together
1. `HostelServer.java` starts a local Java server at `http://localhost:8080`.
2. The browser requests the HTML page, CSS file and JavaScript file from that server.
3. HTML creates the dashboard elements such as buttons, forms, tables and cards.
4. CSS controls colours, spacing, layout, cards and responsive design.
5. JavaScript listens for button clicks and form submissions.
6. JavaScript uses `fetch()` to send a request to Java when a user performs an action.
7. Java updates the `ArrayList` records and sends JSON data back.
8. JavaScript updates the dashboard using the returned data.

## 3. Student.java
- Private fields store USN, name, course, phone, room number and fee status.
- The constructor assigns the initial student details.
- Getters return field values to other classes.
- Setters update editable details and the allocated room.
- `display()` prints the student details for the console version.

## 4. Room.java
- Private fields store room number, room type, capacity and occupied beds.
- The constructor sets the room details and starts occupied beds at zero.
- `getAvailable()` calculates `capacity - occupied`.
- `isAvailable()` checks whether occupied beds are less than capacity.
- `allocateRoom()` increases occupied beds only when a bed is free.
- `vacateRoom()` decreases occupied beds only when at least one bed is occupied.

## 5. HostelServer.java — important methods

| Method | Purpose |
|---|---|
| `main()` | Starts the built-in Java HTTP server on port 8080. |
| `handleRequest()` | Checks the requested URL and calls the correct method. |
| `addStudent()` | Reads form values, checks duplicate USN and creates a Student object. |
| `addRoom()` | Reads room details and rejects duplicate room numbers or invalid capacity. |
| `deleteRoom()` | Removes a room only when it is empty and no student refers to it. |
| `studentAction()` | Handles edit, delete, vacate and allocate actions for a student. |
| `allocate()` | Finds a room, checks availability and assigns it to a student. |
| `removeRoomSeat()` | Reduces room occupancy and clears the student's room number. |
| `findStudent()` | Searches the students ArrayList using USN. |
| `findRoom()` | Searches the rooms ArrayList using room number. |
| `studentsJson()` | Converts student objects into JSON text for the browser. |
| `roomsJson()` | Converts room objects into JSON text for the browser. |
| `dashboardJson()` | Calculates totals shown on the Overview page. |
| `readForm()` | Reads values submitted by an HTML form. |
| `sendFile()` | Sends the HTML, CSS or JavaScript file to the browser. |
| `sendJson()` | Sends JSON data to JavaScript. |
| `sendError()` | Sends an error message when an action is invalid. |

## 6. app.js — important functions
- `api()` sends requests to the Java server.
- `refresh()` downloads current records and updates the dashboard.
- `renderStudents()` displays and filters the student table.
- `renderRooms()` displays room cards and occupancy.
- `showView()` switches between Overview, Students and Rooms.
- `openForm()` displays the popup form.
- The form submit handler sends new or updated details to Java.
- The click handler processes Edit, Delete, Allocate, Vacate and Remove room buttons.

## 7. Room allocation in simple words
1. Search for the student using the USN.
2. Check that the student has not already been allocated a room.
3. Search for the room number.
4. Check that the room has a free bed.
5. Increase the room's occupied count by one.
6. Save the room number in the student's record.

If a check fails, Java returns an error and does not change the allocation.

## 8. Concepts to explain to faculty
- **HTTP server:** the Java program that receives requests from the browser.
- **localhost:** means the application is running on the same computer.
- **Port 8080:** the local communication endpoint used by this project.
- **GET:** requests data, such as the list of students.
- **POST:** sends new data or requests an action, such as adding a room or allocating a student.
- **PUT:** updates an existing student.
- **DELETE:** removes a student record or an empty room. The server blocks deletion of an occupied room.
- **JSON:** a text format used to send structured data between Java and JavaScript.
- **ArrayList:** stores the Student and Room objects while the server is running.
- **fetch():** JavaScript function used to send a request to the Java server.

## 9. Limitations
The application stores records in the `students` and `rooms` ArrayLists in the Java server process memory (RAM). JavaScript only displays the data and sends requests; it is not the permanent record store. When the Java server stops or restarts, both lists are recreated empty and all records are cleared. There is no database, online hosting, login system or payment gateway. Fee status is only a Paid/Pending value for demonstration.
