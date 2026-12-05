# Complete Code Explanation — Hostel Room Management System

This guide follows the order in which the application works. Keep the source files open beside this document.

## 1. How the project works

The project has four parts:

1. HTML creates webpage elements such as buttons, forms and tables.
2. CSS controls colours, spacing, layout and mobile display.
3. JavaScript reacts to clicks, sends requests and updates the webpage.
4. Java receives requests, applies hostel rules and saves records in CSV files.

Request flow:

Browser button → JavaScript fetch() → HostelServer → HostelService → Student / Room objects → CSV files.

The response returns as JSON and JavaScript updates the webpage.

## 2. Student.java

**Purpose:** represents one student. Each Student object stores a USN, name, course, phone number, room and fee status.

- package com.hostel.model; places the class in the model package. Packages group related classes.
- public class Student declares the Student class. A class is a blueprint for objects.
- private final String usn stores the student's unique USN. private prevents direct access from other classes. final prevents the USN from being reassigned.
- private String name, course, phone, room and fee store the other student details. These can change.
- The constructor public Student(...) runs when another class creates an object with new Student(...).
- Statements such as this.name = name copy the received value into the current object's field. this.name means the field; name on the right is the constructor parameter.
- getUsn(), getName(), getCourse(), getPhone(), getRoom() and getFee() are getter methods. Each returns one private field.
- update(...) changes the student's name, course, phone and fee status. It does not change the USN.
- assignRoom(...) changes the room number when the student is allocated or vacated.

**Concepts:** class, object, constructor, instance variable, private, final, this, getter and encapsulation.

## 3. Room.java

**Purpose:** represents one hostel room and tracks occupied and available beds.

- number stores the room identifier, for example A-101.
- type stores the room type, for example 2 Sharing.
- capacity stores the maximum number of beds. It is final because the capacity is not changed after construction.
- occupied stores the number of beds currently in use.
- The Room constructor receives all four values and stores them in the object's fields using this.
- getNumber(), getType(), getCapacity() and getOccupied() return the matching fields.
- getAvailable() returns capacity - occupied. If capacity is 3 and occupied is 2, one bed is available.
- hasSpace() returns true when occupied is less than capacity. Otherwise it returns false.
- occupy() checks hasSpace(). If the room is full, throw new IllegalStateException(...) reports an error. Otherwise occupied++ adds one to the occupancy.
- vacate() checks occupied > 0 before occupied-- subtracts one. This prevents a negative occupancy.

**Concepts:** boolean method, if condition, comparison operators, throw, increment (++) and decrement (--).

## 4. HostelService.java

**Purpose:** contains the hostel rules. HostelServer calls this class to register, update, delete and search records, add rooms, allocate rooms and save data.

### Imports

- Room and Student are the project's model classes.
- IOException represents a file input/output error.
- Files, Path and Paths are Java file-handling classes.
- ArrayList and List store sequences of records.
- Collection represents a group of objects.
- LinkedHashMap stores key-value pairs and preserves insertion order.
- Map is the interface type implemented by LinkedHashMap.

### Fields and constructor

- students maps each USN to a Student object.
- rooms maps each room number to a Room object.
- dataFolder points to the data directory.
- final prevents the map/path variable from being assigned a different object. The contents of the maps can still change.
- HostelService() is the constructor. It creates the data directory, loads saved records and inserts sample rooms/students only when the matching collection is empty.
- Files.createDirectories(dataFolder) creates the folder if it does not exist.
- loadData() reads existing CSV records.
- rooms.isEmpty() and students.isEmpty() check whether those maps contain any records.

### Reading records

- students() creates a new ArrayList and a new Student object for every stored student.
- rooms() creates a new ArrayList and a new Room object for every stored room.
- These are detached object copies, so request handlers cannot change the stored records by modifying returned objects.
- values() obtains all values from a map.
- synchronized means only one thread at a time can execute a synchronized method on the same HostelService object. This protects the shared maps and service operations when requests arrive close together.

### Cleaning input

- clean(value) returns an empty string if the input is null.
- trim() removes spaces at the beginning and end.
- replace(",", " ") replaces commas so a user-entered comma does not break this simple CSV format.
- cleanFee(value) accepts Paid regardless of letter case. Any other value becomes Pending.

### Adding a student

addStudent(...) performs these steps:

1. Clean the USN and convert it to uppercase.
2. Clean the name.
3. Reject an empty USN or name using IllegalArgumentException.
4. containsKey(usn) checks whether that USN already exists.
5. If a room was supplied, get(roomNumber) searches for it in the rooms map.
6. Reject a room that does not exist.
7. hasSpace() checks whether the room has a free bed.
8. occupy() increases the room's occupancy.
9. new Student(...) creates the student object.
10. put(usn, student) stores it in the map.
11. saveData() writes the updated records to disk.

throws IOException means the method may report a file error to the code that called it.

### Updating a student

update(...) searches for the student using the USN. If get(usn) returns null, the student does not exist and an error is thrown. Otherwise Student.update(...) changes the editable fields. saveData() stores the change.

### Deleting a student

delete(usn) removes the student from the map and stores the removed object in a variable. If no object was found, it reports Student not found. If the student had a room, the matching Room object is found and vacate() decreases its occupancy. The records are then saved.

### Allocating a room

allocate(usn, roomNumber):

1. Finds the student and requested room.
2. Checks that both exist.
3. Prevents assigning the same room again.
4. Checks that the new room has a free bed.
5. Finds the old room and frees one bed there, if the student had one.
6. Occupies one bed in the new room.
7. Updates the student's room number.
8. Saves the records.

The new room is checked before the old room is vacated. This prevents losing the student's existing room if the requested room is full.

### Vacating a room

vacate(usn) finds the student, confirms a room is assigned, decreases the old room's occupancy, changes the student's room to an empty string and saves the records. The student remains registered.

### Adding a room

addRoom(...) cleans and uppercases the room number. It rejects an empty room number and capacities outside 1 to 10. It prevents duplicate room numbers. It creates a Room object with zero occupied beds, adds it to the map and saves the data.

### Loading CSV files

loadData() reads rooms.csv first, then students.csv.

- dataFolder.resolve(...) builds the file path.
- Files.exists(...) checks whether a file exists.
- Files.readAllLines(...) reads all text lines into a list.
- A for loop processes each line.
- split(",", -1) separates comma-delimited values. The -1 keeps empty values at the end of a line.
- values.length == 4 checks that a room row has four fields.
- Integer.parseInt(...) converts capacity and occupancy from text to integers.
- A Room object is created and stored in the rooms map.
- Student rows must have six fields. The fields create a Student object, stored using its USN as the key.

### Saving CSV files

saveData() creates two lists of text lines.

- For each Room, it joins room number, type, capacity and occupancy with commas.
- For each Student, it joins USN, name, course, phone, room and fee with commas.
- Files.write(...) writes the lists to rooms.csv and students.csv.
- The files are rewritten with the current records after each operation.

**CSV limitation:** this is a simple teaching version. It replaces commas in input values rather than implementing the complete CSV quoting rules.

**Concepts:** Map, LinkedHashMap, ArrayList, loops, conditions, methods, object creation, validation, exceptions, file handling and synchronized.

## 5. HostelServer.java

**Purpose:** starts the local web server, receives browser requests, calls HostelService and sends responses.

### Imports

- Room, Student and HostelService are project classes.
- HttpServer creates the web server.
- HttpExchange represents one browser request and its response.
- IOException handles input/output errors.
- OutputStream writes response bytes.
- InetSocketAddress defines the server port.
- URLDecoder decodes submitted form values.
- StandardCharsets defines UTF-8 encoding.
- Files, Path and Paths locate and read website files.
- ArrayList and List store response rows.
- HashMap and Map store submitted form fields.

### Fields and main method

- service is the HostelService object shared by the request handlers.
- WEB_FOLDER points to the web directory containing HTML, CSS and JavaScript.
- main() is where the Java application starts.
- new HostelService() loads the saved data.
- HttpServer.create(new InetSocketAddress(8080), 0) creates a server on port 8080.
- createContext("/api/", ...) sends API URLs to api().
- createContext("/", ...) sends website-file requests to staticFile().
- start() starts listening for browser requests.
- System.out.println(...) prints the local address and stop instruction.

### quote(value)

JSON text values need quotation marks. This method converts null to an empty string, escapes backslashes, escapes double quotation marks and adds quotation marks around the result.

### decode(value)

URLDecoder.decode(...) converts encoded form text into normal text. For example, it converts plus signs used for spaces back into spaces.

### readParameters(exchange)

1. Creates a HashMap for form field names and values.
2. Reads the request body as UTF-8 text.
3. Splits the body at & to separate fields.
4. Skips empty parts using continue.
5. Splits each field at the first =.
6. Decodes the key and value.
7. Stores them in the map using put().
8. Returns the map.

For example, name=Putta+Prasad&fee=Paid becomes name → Putta Prasad and fee → Paid.

### sendJson(exchange, status, json)

1. Converts the JSON string into UTF-8 bytes.
2. Sets the response content type to JSON.
3. Sends the HTTP status code and response length.
4. Opens the response output stream.
5. Writes the bytes to the browser.
6. try-with-resources closes the output stream automatically.

Common status codes: 200 means success, 201 means created, 400 means bad request and 404 means route not found.

### studentToJson(student) and roomToJson(room)

studentToJson() creates a JSON object with a student's fields. Text values are passed through quote().

roomToJson() creates a JSON object with room number, type, capacity, occupied beds and available beds. Numeric values are written as numbers, not quoted text.

### api(exchange)

This method handles every URL beginning with /api/.

- getRequestURI().getPath() gets the requested URL path.
- getRequestMethod() gets GET, POST, PUT or DELETE.
- readParameters(...) reads the submitted form values.
- if and else if choose which operation should run.

| Request | Purpose |
|---|---|
| GET /api/students | Return all students |
| GET /api/rooms | Return all rooms |
| GET /api/dashboard | Return dashboard totals |
| POST /api/students | Register a student |
| POST /api/rooms | Add a room |
| POST /api/students/USN/allocate | Allocate a room |
| POST /api/students/USN/vacate | Vacate a room |
| PUT /api/students/USN | Update a student |
| DELETE /api/students/USN | Delete a student |

For list routes, a loop converts each object into JSON. String.join(",", rows) places commas between the JSON objects.

The dashboard route loops through rooms to calculate occupied beds and total capacity. It loops through students to count Pending fee records. Vacant beds equal total capacity minus occupied beds.

POST, PUT and DELETE routes call the matching HostelService method. sendJson() then returns a success message.

For allocate and vacate routes, substring() removes the fixed URL prefix and suffix to extract the USN. For update and delete routes, substring() removes the student URL prefix.

The catch block catches an error and sends its message to the browser instead of stopping the whole server.

### staticFile(exchange)

1. Reads the requested URL path.
2. Converts / into /index.html.
3. Joins the requested path to the web folder.
4. normalize() removes unnecessary path parts.
5. Checks that the file stays inside the web folder, exists and is not a directory.
6. Sends 404 if the file cannot be found.
7. Chooses the content type from the file extension.
8. Reads the file into bytes.
9. Sends the content type and file size.
10. Writes the file to the browser.

**Concepts:** server, port, HTTP request, HTTP method, API, URL path, JSON, Map, loops, conditions, exception handling and file output.

## 6. HTML: web/index.html

HTML describes the elements shown on the page. It does not perform hostel calculations; Java does that.

- <!doctype html> tells the browser to use modern HTML.
- <html lang="en"> starts the page and identifies its language.
- <head> contains page information and linked resources.
- <meta charset="UTF-8"> enables UTF-8 text.
- The viewport meta tag makes the page fit mobile screen width.
- <title> sets the browser tab title.
- <link rel="stylesheet"...> loads the CSS file.
- <body> contains visible page content.
- <aside> contains the left navigation menu.
- <main> contains the main page content.
- <header> contains the page heading and status.
- <section> groups the dashboard, student and room pages.
- id gives an element a unique name so JavaScript can find it.
- class assigns a style or shared behaviour.
- <button> creates a clickable button.
- data-view stores which page a navigation button should open.
- <article> groups related information into a card or panel.
- <table>, <thead>, <tbody>, <tr>, <th> and <td> create tables.
- <input> accepts user text.
- <select> and <option> create dropdowns.
- <form> groups fields for submission.
- <label> describes a form field.
- <footer> displays the page footer.
- The modal is a popup form used for adding and editing records.
- The toast element displays success or error messages.
- <script src="js/app.js"> loads the JavaScript file.

IDs such as student-rows, room-cards, pending and fields are important because JavaScript uses them to place data into the page.

## 7. CSS: web/css/style.css

CSS controls how HTML elements look. The stylesheet is organised by selectors.

### Main selectors

- @import loads DM Sans and Manrope fonts from Google Fonts. Fallback fonts are used if they cannot load.
- :root defines reusable colour variables such as --ink, --muted, --line, --orange and --navy.
- * selects every element. box-sizing: border-box includes padding and borders in width calculations.
- body sets the page margin, background, text colour and default font.
- .sidebar styles the left navigation panel.
- .brand arranges the logo and project name.
- .nav styles navigation buttons; .nav.active highlights the selected page.
- .admin styles the administrator label at the bottom of the sidebar.
- main positions the content beside the sidebar.
- header arranges the page heading and system status.
- .hero styles the dashboard introduction panel.
- .stats uses CSS Grid to arrange summary cards.
- .columns arranges the occupancy and fee panels.
- .panel styles white content cards.
- .table-wrap allows wide tables to scroll horizontally.
- table, th and td style the data tables.
- .toolbar arranges a page heading and Add button.
- .primary and .secondary style main and secondary buttons.
- .filters arranges the search field and fee dropdown.
- .fee, .Paid and .Pending style fee status labels.
- .room-grid and .room-card style room cards.
- .bar and .bar span create the occupancy progress bar.
- .shade creates the dark background behind the popup.
- .modal styles the popup form.
- .fields arranges form fields in columns.
- .field styles each label and input group.
- .toast styles temporary messages.
- .hidden hides an element using display: none.

### CSS properties

- display: flex arranges items in a row or column.
- display: grid arranges items in rows and columns.
- position: fixed keeps an element attached to the browser window.
- margin controls space outside an element.
- padding controls space inside an element.
- width and height set dimensions.
- background sets background colour.
- color sets text colour.
- border draws an outline.
- border-radius rounds corners.
- font-size changes text size.
- font-weight changes text thickness.
- gap controls space between flex or grid items.
- justify-content aligns items along the main direction.
- align-items aligns items across the other direction.
- grid-template-columns defines grid columns.
- overflow-x: auto adds horizontal scrolling when needed.
- @media applies styles at specific screen widths.

The first media query adjusts the layout for medium screens. The second adjusts the sidebar, cards, columns and form for mobile screens.

## 8. JavaScript: web/js/app.js

JavaScript makes the webpage interactive and communicates with Java.

### Data and helper functions

- getElement(id) returns an HTML element using its ID.
- students stores the latest student data received from Java.
- rooms stores the latest room data received from Java.
- editing stores the USN of the student being edited. null means a new student is being registered.
- api(path, options) uses fetch() to send an HTTP request to Java. It reads the JSON response. If the response is unsuccessful, it throws an error.
- formData(values) converts an object into URL-encoded form data.
- encode(value) safely encodes a value before putting it into a URL.
- showMessage(message) displays a message and hides it after 2.6 seconds.
- feeBadge(fee) returns HTML for a Paid or Pending label.
- studentRows(list, showActions) converts student objects into table rows. When showActions is true, it adds Edit, Vacate or Allocate, and Delete buttons.

### Loading and displaying data

refresh() requests the student list and room list. Promise.all() sends both requests and waits for both. It then requests dashboard totals and writes the returned values into the matching HTML elements.

The occupancy percentage is room.occupied / room.capacity * 100. This percentage becomes the width of the progress bar.

slice(-5) selects the last five students. reverse() reverses their order so the newest appears first.

renderStudents() reads the search text and fee filter. filter() keeps only students that match both conditions. It then updates the student table.

renderRooms() loops through rooms and creates one card for each room.

### Navigation

showView(viewName) hides all page sections, displays the selected section, updates the active navigation button and changes the page heading.

querySelectorAll(".nav") finds navigation buttons. forEach() attaches a click handler to each button.

oninput runs when the user types in the search box. onchange runs when the fee dropdown changes. Both call renderStudents().

### Popup form

openModal(title, fields, initialValues) creates the popup form.

- It changes the popup title.
- It loops through the field descriptions.
- If a field has options, it creates a dropdown.
- Otherwise, it creates an input.
- It adds required, type, placeholder and value attributes when supplied.
- It inserts the generated fields and shows the popup.

closeModal() hides the popup. The Close and Cancel buttons call this function.

### Add buttons

The Add student button clears editing, creates a list of rooms with free beds and opens the student form.

The Add room button opens a form with room number, room type and capacity.

### Form submission

The form's onsubmit function:

1. Calls preventDefault() so the browser does not reload the page.
2. Reads the fields using FormData.
3. Converts them into a JavaScript object using Object.fromEntries().
4. If roomNumber exists, sends POST to add a room.
5. Otherwise, if editing contains a USN, sends PUT to update that student.
6. Otherwise, sends POST to register a new student.
7. Closes the popup and calls refresh().
8. If an error occurs, displays its message.

### Table actions

The document click listener handles buttons created dynamically in the student table.

- Edit finds the selected student and opens the form with existing values.
- Delete asks for confirmation, sends DELETE and refreshes the data.
- Vacate asks for confirmation, sends POST to the vacate route and refreshes.
- Allocate finds rooms with free beds, asks for a room number, sends POST and refreshes.

try contains code that may fail. catch displays the error without stopping the browser script.

At the end, refresh() loads the initial data when the webpage opens.

## 9. Run scripts

### run.sh for Linux

- #!/usr/bin/env bash tells Linux to use Bash.
- set -e stops the script if a command fails.
- cd "$(dirname "$0")" changes to the folder containing this script.
- mkdir -p out creates the compiled output folder if needed.
- find ... -name "*.java" finds Java source files.
- javac ... -d out compiles the files and places class files in out.
- java -cp out ... starts HostelServer using the compiled files.

### run.bat for Windows

- @echo off prevents commands from being printed before execution.
- cd /d "%~dp0" changes to the folder containing the batch file.
- if not exist out mkdir out creates the output folder if needed.
- dir /s /b ... lists Java source files and writes their paths to sources.txt.
- javac ... @sources.txt compiles the listed files.
- if errorlevel 1 exit /b 1 stops if compilation failed.
- java -cp out ... starts the server.

## 10. Important terms

| Term | Meaning in this project |
|---|---|
| Class | Blueprint for creating objects |
| Object | One created Student or Room |
| Constructor | Special method that initialises an object |
| Encapsulation | Keeping variables private and accessing them through methods |
| Method | Named block of code that performs a task |
| ArrayList | Resizable list |
| LinkedHashMap | Key-value storage that preserves insertion order |
| Loop | Repeats code for each record |
| Condition | Runs code only when a test is true |
| Exception | Error that interrupts normal execution |
| CSV | Text file with comma-separated values |
| HTTP | Communication between browser and Java server |
| API | URL through which the browser asks Java to perform an operation |
| JSON | Text format used to send structured data |
| CRUD | Create, Read, Update and Delete |

## 11. Demonstration order

1. Start the application.
2. Show dashboard totals.
3. Register a new student.
4. Search for that student by USN.
5. Edit the student's fee status.
6. Allocate the student to a room with free beds.
7. Vacate the room and show the available-bed count increase.
8. Delete the temporary student.
9. Add a room and show it in the Rooms page.
10. Restart the application to demonstrate CSV persistence.

## 12. Optional components not included

The optional background fee-monitor task and viva-question document are not part of the application. The HTTP server now uses a small fixed thread pool to demonstrate multithreading in a practical way. The project keeps the application logic focused on the required hostel features.

## 13. Multithreading added to HostelServer.java

The server now uses a fixed thread pool to handle HTTP request tasks concurrently.

### Imports
- ExecutorService is the interface used to manage the pool and its lifecycle.
- Executors is a utility class that creates common executor implementations.

### Creating and assigning the pool

    ExecutorService requestExecutor = Executors.newFixedThreadPool(4);
    server.setExecutor(requestExecutor);

- newFixedThreadPool(4) creates a pool with at most four active worker threads.
- HTTP request tasks are submitted to this executor.
- If all workers are busy, extra tasks wait in the executor queue.
- setExecutor() must be called before server.start().

### Logging the worker name

The API handler prints Thread.currentThread().getName(). This lets the developer see which worker handled each API request in the Eclipse Console. Names normally look like pool-1-thread-1.

### Synchronization

HostelService uses synchronized instance methods around operations on its shared maps. The synchronized methods use the same HostelService object monitor, so two such methods on the same service instance cannot execute at the same time.

The students() and rooms() methods also create detached Student and Room copies while holding the service lock. This allows the HTTP handler to format response data without exposing the original mutable objects stored in the maps.

### Shutdown hook

Runtime.getRuntime().addShutdownHook(...) registers a thread that runs during orderly JVM shutdown. It stops the HTTP server and calls requestExecutor.shutdown() to release the worker pool cleanly.

### Important distinction

The thread pool allows request-handler tasks to run concurrently. The synchronized service methods deliberately coordinate access to shared hostel data. Therefore, the request processing can overlap, while protected changes to shared records are serialised through the service lock.

The project does not implement a separate background fee-monitor thread, wait()/notify(), sleep(), join(), or a custom thread for every student.
