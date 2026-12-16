# Complete Codebase Explanation — Hostel Room Management System

This document explains the current project: Java model classes, the console program, HTTP server, HTML structure, CSS responsibilities, JavaScript behaviour, request flow, storage, validation and execution. It describes the implementation in this repository.

## 1. What the application does

HostelHub is a small hostel management application. An administrator can maintain student records, define rooms and bed capacity, allocate or vacate rooms, and inspect occupancy totals. The browser is the user interface; Java is the authoritative application logic and in-memory record store.

There are two Java workflows:
- HostelServer is the main entry point for the browser-based HostelHub application.
- HostelManagement is a separate console-based version of the core student/room workflow, useful for demonstrating OOP without a browser.

Run HostelServer for the normal browser demonstration.

## 2. Architecture and request lifecycle

~~~text
Browser
  | loads HTML, CSS and JavaScript
  v
HostelServer (Java HttpServer, port 8080)
  | GET reads records
  | POST creates records or performs actions
  | PUT updates a student
  | DELETE removes a student or empty room
  v
ArrayList<Student>       ArrayList<Room>
  |                           |
  +------ JSON responses -----+
              |
              v
        Browser refreshes UI
~~~

Example student registration:
1. User submits the Students form.
2. app.js reads the form and calls api("/students", "POST", values).
3. api() encodes values as application/x-www-form-urlencoded and sends fetch() to /api/students.
4. HostelServer.handleRequest() matches the URL and method, then calls addStudent().
5. addStudent() validates USN/name, constructs a Student and adds it to students.
6. If a room was requested, Java attempts allocation. If it fails, the new student is removed and an error is returned.
7. Browser receives JSON, closes the form and calls refresh().
8. refresh() requests students, rooms and dashboard totals, then redraws the interface.

## 3. Project folder map

| Path | Purpose |
|---|---|
| src/Student.java | Student data model |
| src/Room.java | Room data model and bed-count rules |
| src/HostelManagement.java | Console menu version |
| src/HostelServer.java | HTTP server, API, validation and records |
| web/index.html | Page structure, navigation, tables and forms |
| web/css/style.css | Colours, spacing, layout, cards, modal and responsive styling |
| web/js/app.js | Browser state, API requests, events and rendering |
| .project | Eclipse project identity and Java nature |
| .classpath | Eclipse source folder, JDK container and output folder |
| run.sh | Compiles Java and starts HostelServer on macOS/Linux |
| scripts/ | Document-generation scripts |
| docs/ | Project, code, execution and viva documentation |
| output/ | Report, slides, notes and screenshots |

## 4. Student.java — student model

Student represents one hostel resident.

Fields:
- usn: unique student identifier.
- name: student's name.
- course: course or branch.
- phone: contact number.
- roomNumber: assigned room; an empty string means unallocated.
- fee: simple status text, normally Paid or Pending.

Fields are private. This is encapsulation: other classes access or update values through public methods.

Constructors:
- Student(usn, name, course) is a shorter constructor. It calls the other constructor with this(), supplying an empty phone and Pending fee status.
- Student(usn, name, course, phone, fee) initializes all details and sets roomNumber to an empty string.

Getters such as getUsn() and getName() return field values. Setters such as setName() and setFee() update editable fields. USN has no setter, so the identifier stays fixed after construction.

display() prints a tab-separated console row. A conditional expression prints Not Allocated when roomNumber is empty.

## 5. Room.java — room model

Room represents one physical room and its bed capacity.

Fields:
- roomNumber: unique room identifier.
- type: description such as Single or 2 Sharing.
- capacity: maximum number of occupants.
- occupied: number of allocated beds.

Constructors:
- The two-argument constructor delegates to the three-argument constructor and supplies Standard as the type.
- The main constructor sets room details and initializes occupied to zero.

Methods:
- getRoomNumber(), getType(), getCapacity(), getOccupied(): return properties.
- getAvailable(): calculates capacity minus occupied.
- isAvailable(): returns true when occupied is less than capacity.
- allocateRoom(): increments occupied only when a bed is available.
- addStudent(): convenience method that delegates to allocateRoom().
- vacateRoom(): decrements occupied only when it is greater than zero.
- display(): prints room number, capacity, occupied and available beds.

The capacity check prevents allocation beyond the configured bed count.

## 6. HostelManagement.java — console workflow

This class is a standalone console version. It uses Scanner for keyboard input and two static ArrayLists.

Data structures:
- students: ArrayList<Student>.
- rooms: ArrayList<Room>.
- sc: Scanner reading standard input.

main() displays a menu in a do-while loop. A switch calls Add Student, Add Room, Allocate Room, Display Students, Display Rooms or Exit. The loop repeats until choice 6. break exits a switch branch; it does not exit the menu loop. sc.close() closes the scanner after exit.

readNumber() checks hasNextInt() before reading. Invalid tokens are consumed and the prompt repeats. nextLine() consumes the rest of the input line so later text prompts work correctly.

addStudent() reads USN, name and course. It rejects an empty or duplicate USN and empty name/course. It creates a Student and adds it to the list.

addRoom() reads room number and capacity. It rejects an empty/duplicate number and capacity at or below zero. It creates a Room and adds it to the list.

allocateRoom() finds a student and room. It rejects missing objects, a student already allocated, or a full room. On success it increments room occupancy and stores the room number in the student.

findStudent() and findRoom() use enhanced for loops and case-insensitive identifier comparisons. They return the matching object or null.

displayStudents() and displayRooms() print headings and call each object's display() method. They print an empty-list message when needed.

This class is not the browser server. Run HostelServer to launch HostelHub.

## 7. HostelServer.java — main browser server

Imports:
- HttpServer and HttpExchange: Java's built-in HTTP server and request/response object.
- IOException: input/output errors.
- InetSocketAddress: local address and port.
- URLDecoder and StandardCharsets: decode URL-encoded values.
- Files and Path: read HTML, CSS and JavaScript from disk.
- ArrayList: store model objects.
- HashMap and Map: store parsed form fields as key/value pairs.

In-memory collections:
- students is an ArrayList<Student>.
- rooms is an ArrayList<Room>.
They are static so all request handlers use the same lists. They are authoritative while the server runs. Restarting the process recreates empty lists.

main() creates an HTTP server bound to 127.0.0.1:8080, registers / with handleRequest, starts it and prints the local URL. Binding to 127.0.0.1 means it is intended to be opened on the same computer.

handleRequest() reads request path and method, then routes:
- / and /index.html serve HTML.
- /css/style.css serves CSS.
- /js/app.js serves JavaScript.
- GET /api/students returns student JSON.
- GET /api/rooms returns room JSON.
- GET /api/dashboard returns dashboard totals.
- POST /api/students creates a student.
- POST /api/rooms creates a room.
- DELETE /api/rooms/{roomNumber} removes an empty room.
- /api/students/{usn} dispatches student update, delete, allocate or vacate.
Unknown paths return 404. Exceptions are converted into an error response.

addStudent() reads form data, extracts USN/name, rejects missing values or duplicate USN, creates a Student and adds it to the list. If a room was requested, it calls allocate(). If allocation fails, the new student is removed again so a failed registration does not leave a partial record.

addRoom() reads room number, type and capacity. It rejects blank/duplicate numbers and capacity below one, otherwise adds a new Room.

deleteRoom() finds the decoded room number. It returns 404 if absent. It rejects a room with occupied beds. It then checks student records to ensure no student's roomNumber still points to that room. Only an empty, unreferenced room is removed from rooms.

studentAction() splits the URL suffix into USN and optional action. It finds the student, then handles:
- PUT /api/students/{usn}: update name, course, phone and fee.
- DELETE /api/students/{usn}: release an occupied bed and remove the student.
- POST /api/students/{usn}/vacate: release the bed and clear roomNumber.
- POST /api/students/{usn}/allocate: read room number and attempt allocation.

allocate() rejects a missing student, an already allocated student, a missing room or a full room. On success it increments room occupancy and sets the student's room number.

removeRoomSeat() finds the assigned room, decrements its occupied count, and clears the student's room number. It is used by vacate and student deletion.

findStudent() and findRoom() search their ArrayLists using case-insensitive identifiers and return an object or null.

feeValue() normalizes fee status to Paid or Pending, defaulting to Pending for other values.

readForm() reads the request body, splits URL-encoded key/value pairs and decodes them into a HashMap. value() safely retrieves a field, returning an empty string when missing. decode() URL-decodes a path component.

JSON response methods convert student records, room records and dashboard totals into JSON strings. sendFile() reads and sends HTML/CSS/JavaScript with a content type. sendJson() sends JSON. sendError() sends JSON with an HTTP error status. The shared response logic writes bytes and closes the exchange.

## 8. index.html — page structure

HTML defines structure, not Java allocation rules.

- head sets title, character encoding, viewport and stylesheet link.
- Sidebar contains Overview, Students and Rooms navigation buttons.
- main contains the page header and three views.
- Dashboard view contains statistic values, occupancy display, fee summary and recent-student table.
- Students view contains search/filter controls and a table populated by JavaScript.
- Rooms view contains Add room and the room-card container.
- Modal contains a reusable form; JavaScript inserts fields for add/edit operations.
- Toast element displays short success/error messages.
- Script tag loads js/app.js.

IDs such as student-rows, room-cards and s-students are hooks used by JavaScript to update the page.

## 9. style.css — visual design

The stylesheet controls appearance, not data rules. It defines page layout, sidebar, navigation states, typography, buttons, cards, tables, fee badges, room occupancy bars, modal overlay, form fields, toast messages and responsive behaviour.

Class names in CSS correspond to classes in index.html and generated HTML in app.js. For example, sidebar styles navigation, room-card styles each room card and hidden hides inactive views or the modal.

Changing CSS can change appearance without changing Java allocation or validation logic.

## 10. app.js — browser logic

Browser-side state:
- students and rooms are JavaScript arrays containing the latest data fetched from Java. They are display copies, not permanent storage.
- editingUsn tracks whether the modal edits an existing student.

byId() wraps document.getElementById().

api() builds HTTP options, URL-encodes form values for requests with bodies, calls fetch("/api" + path), parses JSON and throws an error for unsuccessful responses.

safe() escapes HTML-sensitive characters before user-entered values are inserted into HTML strings. This reduces the risk that input is interpreted as markup.

message() displays a toast and uses setTimeout() to hide it after a short delay.

showView() hides all views, displays the selected view, updates active navigation and changes the page heading.

Navigation handlers call showView() when a sidebar button is clicked.

feeBadge() creates the Paid/Pending label. studentRow() builds a table row and, when requested, includes Edit, Allocate or Vacate, and Delete actions.

renderStudents() reads search text and fee filter, filters the browser-side student array and renders matching rows. It displays an empty state when there are no matches.

renderRooms() creates one room card per room, calculates occupancy percentage for its progress bar, shows occupied/available beds and adds a Remove room action. Java makes the final decision whether deletion is allowed.

refresh() fetches students, rooms and dashboard totals concurrently using Promise.all(). It updates dashboard counters, occupancy list, recent students, student table and room cards. It runs after changes so the UI reflects Java's latest data.

openForm() builds form controls from field definitions. It supports text, number, telephone and select controls, and can prefill values for editing. closeForm() hides the modal.

Add Student prepares student fields and a room drop-down containing only rooms with available beds. Add Room prepares room number, type and capacity fields. Form submission chooses whether to add a room, update a student or register a student, then refreshes the UI.

The global click handler uses data attributes:
- data-room-delete: confirms and sends DELETE for a room.
- data-edit: opens the student form with current values.
- data-delete: confirms and deletes a student.
- data-vacate: confirms and vacates the student's room.
- data-allocate: asks for an available room and sends an allocation request.

Errors are caught and shown as toast messages.

On initial load, the URL hash may open Students or Rooms. Then refresh() fetches initial data. If Java is not running, a connection error is displayed.

## 11. API route summary

| Method | Route | Purpose |
|---|---|---|
| GET | /api/students | List students |
| GET | /api/rooms | List rooms |
| GET | /api/dashboard | Dashboard totals |
| POST | /api/students | Register a student |
| POST | /api/rooms | Add a room |
| PUT | /api/students/{usn} | Edit student |
| DELETE | /api/students/{usn} | Delete student and release bed |
| POST | /api/students/{usn}/allocate | Allocate a room |
| POST | /api/students/{usn}/vacate | Vacate a room |
| DELETE | /api/rooms/{roomNumber} | Delete empty, unreferenced room |

## 12. Validation rules

1. Student USN must be present and unique.
2. Room number must be present and unique.
3. Room capacity must be a positive integer.
4. A student already allocated cannot be allocated again before vacating.
5. A room cannot exceed its capacity.
6. An occupied room cannot be deleted.
7. A room referenced by a student cannot be deleted.
8. Vacating or deleting an allocated student releases one occupied bed.

## 13. OOP and Java concepts

- Class: blueprint such as Student or Room.
- Object: instance created with new.
- Encapsulation: private fields with public getters/setters.
- Constructor: initializes an object.
- Constructor overloading: multiple constructors with different parameters.
- this(): calls another constructor in the same class.
- ArrayList: resizable collection of model objects.
- Static member: belongs to the class and is shared.
- Method: reusable named block of code.
- Loop: iterates through collections.
- Condition: selects behaviour using boolean expressions.
- switch: selects a console menu operation.
- Exception handling: catches request-processing errors.
- HTTP server: accepts browser requests and sends responses.
- JSON: data format exchanged by Java and JavaScript.

## 14. Build and run

From the project root:
~~~bash
mkdir -p bin
javac -d bin src/Student.java src/Room.java src/HostelManagement.java src/HostelServer.java
java -cp bin HostelServer
~~~
On Windows PowerShell create bin with New-Item -ItemType Directory -Force bin. Open http://localhost:8080 while the server is running. In Eclipse, run HostelServer.java and set the working directory to the project root.

## 15. Storage and limitations

The server uses ArrayList<Student> and ArrayList<Room> in RAM. JavaScript keeps temporary display copies. There is no database, file persistence, authentication, role management or real payment integration. All records are lost when the Java server stops or restarts.

The server binds to 127.0.0.1:8080, so it is intended for local demonstration on the same computer, not multi-computer hosting or production use.

## 16. Suggested faculty demonstration

1. Start HostelServer and open the browser.
2. Add room A101 with capacity 2 and room B202 with capacity 1.
3. Register a student and assign A101.
4. Register another student and assign A101.
5. Show that A101 is full and explain the capacity check.
6. Try removing A101 while occupied; explain the server-side rejection.
7. Vacate or delete the assigned students.
8. Remove A101 and B202 once empty.
9. Show dashboard totals update.
10. Explain that records are temporary because the project uses ArrayLists rather than a database.
