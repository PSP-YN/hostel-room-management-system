# Hostel Room Management System — Faculty Presentation and Viva Guide

This guide explains the actual project implementation, the Java concepts used, the request flow, the multithreading enhancement, limitations, demonstration steps, and likely faculty questions. It is written for a second-year CSE mini-project presentation.

## 1. Project identity

**Project title:** Hostel Room Management System  
**Application name shown in the interface:** HostelHub  
**Language and technologies:** Core Java 17, HTML, CSS, JavaScript, CSV file handling  
**Execution model:** Local Java HTTP server with a browser-based user interface  
**Storage:** Two CSV files — students.csv and rooms.csv  
**IDE:** Eclipse IDE for Java Developers

### 1.1 Short explanation to say to faculty

"Our project is a Hostel Room Management System. It helps a hostel administrator maintain student records, room details, bed availability, room allocation and fee status. The backend is written in Core Java. HTML and CSS provide the user interface, and JavaScript sends requests to the Java server. We store records in CSV files so that data remains available after restarting the application. We also use a fixed thread pool to handle multiple HTTP requests and synchronized methods to protect shared hostel data."

Do not claim that this is a cloud application, database-backed application, payment gateway, or production hostel ERP. It is a local academic mini-project.

## 2. Problem statement

In a small hostel, records may be maintained manually in notebooks or separate spreadsheets. This can make it difficult to:
- Find a student's room quickly.
- Know how many beds are occupied or vacant.
- Prevent assigning a student to a full room.
- Keep room occupancy correct when a student changes rooms or leaves.
- Track whether a student's hostel fee is paid or pending.
- Keep student and room records organised.

**Problem statement:** Design and implement a simple computer-based system to maintain hostel student records, room capacity, room allocation, vacancy and fee status with persistent local storage.

## 3. Objectives

1. Register and maintain student details.
2. Store room number, room type and room capacity.
3. Allocate a student to an available room.
4. Prevent allocation when a room is full.
5. Vacate a student's room without deleting the student record.
6. Update and delete student records.
7. Track Paid and Pending fee status.
8. Display dashboard totals.
9. Save data locally so that it survives application restarts.
10. Demonstrate Java OOP, collections, file handling, exception handling and multithreading.

## 4. Scope and users

The current academic version has one local administrator workflow. It does not implement separate login accounts or permissions.

| Included | Not included in this version |
|---|---|
| Student registration | Login and role-based access |
| Student editing and deletion | Online payment processing |
| Room creation | SMS or email notifications |
| Room allocation and vacating | Cloud hosting |
| Fee status tracking | Relational database |
| Dashboard totals | Biometric attendance |
| CSV persistence | Multi-hostel management |

These exclusions are deliberate scope decisions, not hidden features.

## 5. System architecture

The project has three logical layers.

1. **Presentation layer:** HTML creates the page structure, CSS styles it and JavaScript handles browser interactions.
2. **Application layer:** HostelServer receives HTTP requests and HostelService applies hostel rules.
3. **Data layer:** Student and Room objects represent records in memory; HostelService reads and writes CSV files.

### 5.1 Request flow

Browser action
→ JavaScript fetch() request
→ HTTP request to localhost:8080
→ HostelServer route handler
→ HostelService business method
→ Student / Room objects and in-memory maps
→ CSV file update when data changes
→ JSON response from Java
→ JavaScript refreshes the page

### 5.2 Example: adding a student

1. The administrator fills the Add Student form.
2. JavaScript reads the form fields.
3. JavaScript sends a POST request to /api/students.
4. HostelServer reads and decodes the submitted fields.
5. HostelServer calls HostelService.addStudent(...).
6. HostelService validates the USN and name.
7. If a room was selected, the service checks that the room exists and has a free bed.
8. The service creates a Student object and stores it in the students map.
9. saveData() writes the current room and student records to CSV files.
10. Java sends a JSON response.
11. JavaScript refreshes the dashboard and student table.

## 6. Project folder structure

- src/main/java/com/hostel/model/Student.java — student data model.
- src/main/java/com/hostel/model/Room.java — room data model and occupancy operations.
- src/main/java/com/hostel/service/HostelService.java — business rules, collections and CSV persistence.
- src/main/java/com/hostel/server/HostelServer.java — HTTP server, API routes and static website files.
- web/index.html — page structure and forms.
- web/css/style.css — layout, colours, tables, cards and responsive design.
- web/js/app.js — browser events, fetch requests and rendering.
- data/students.csv — saved student records.
- data/rooms.csv — saved room records.
- docs/CODE-EXPLANATION.md — existing source-code explanation.
- docs/FACULTY-PRESENTATION-GUIDE.md — this guide.
- .project and .classpath — Eclipse project metadata.
- .settings/org.eclipse.jdt.core.prefs — Java 17 compiler settings.

## 7. Java file 1: Student.java

**Purpose:** Represents one student. It stores student information and provides methods to read or update it.

### 7.1 Package declaration

The first line is package com.hostel.model;.

A package groups related Java classes. It provides a namespace and helps organise a larger program. Student belongs to the model package because it represents application data.

### 7.2 Class declaration

public class Student defines a public class named Student.

A class is a blueprint. An object is an instance created from that blueprint. For example, Aarav and Ananya are two different Student objects.

### 7.3 Fields

- private final String usn;
- private String name;
- private String course;
- private String phone;
- private String room;
- private String fee;

A field is a variable declared inside a class. Each Student object has its own values.

**private** means the field cannot be accessed directly from unrelated classes. This supports encapsulation.

**final** on usn means that the USN reference cannot be reassigned after the constructor sets it. The student's USN is treated as an identity field.

String stores text. It is an object type, not a primitive type.

### 7.4 Constructor

The Student constructor accepts USN, name, course, phone, room and fee.

A constructor:
- Has the same name as the class.
- Has no return type, not even void.
- Runs when an object is created using new.
- Initialises the object's fields.

Example:
Student student = new Student("4VV23CS010", "Kiran", "CSE", "9876500000", "", "Paid");

### 7.5 this keyword

Inside the constructor, this.usn = usn means:
- this.usn is the field belonging to the current object.
- usn on the right is the constructor parameter.

The keyword this refers to the current object.

### 7.6 Getter methods

getUsn(), getName(), getCourse(), getPhone(), getRoom() and getFee() return private field values.

A getter provides controlled read access. It does not directly expose the field.

### 7.7 update() and assignRoom()

update(...) changes name, course, phone and fee. It does not change USN because USN is final.

assignRoom(...) changes the room field when a student is allocated or vacates a room.

### 7.8 Concepts demonstrated

Class, object, fields, access modifiers, encapsulation, constructor, this, final, String, methods, parameters and return values.

## 8. Java file 2: Room.java

**Purpose:** Represents one hostel room and controls its occupancy count.

### 8.1 Fields

- number: room identifier such as A-101.
- type: room type such as Single or 2 Sharing.
- capacity: total number of beds.
- occupied: current occupied beds.

number, type and capacity are final because they are not changed by the current application. occupied changes as students enter or leave.

### 8.2 getAvailable()

Returns capacity - occupied.

Example: capacity = 3 and occupied = 2, so available = 1.

The available value is calculated instead of stored separately. This avoids maintaining two values that could become inconsistent.

### 8.3 hasSpace()

Returns occupied < capacity.

The comparison produces a boolean result: true or false.

### 8.4 occupy()

First checks if the room has space. If not, it throws IllegalStateException with the message Room is full. Otherwise occupied++ increases occupancy by one.

The ++ operator increases a numeric variable by one.

### 8.5 vacate()

Checks occupied > 0 before using occupied--. This prevents occupancy from becoming negative.

### 8.6 Why are room operations placed in Room?

The Room class owns the occupancy value. Keeping occupy() and vacate() in Room groups the rules with the data they control. This is an example of encapsulation and object-oriented design.

### 8.7 Concepts demonstrated

Class, object, constructor, fields, final, methods, boolean, comparison operators, if, exception, increment and decrement operators.

## 9. Java file 3: HostelService.java

**Purpose:** This is the main business-logic class. It coordinates students, rooms, validation and file storage.

The browser does not directly edit the maps. The server calls methods in HostelService, and HostelService enforces the hostel rules.

### 9.1 Imports

- Student and Room import the project's model classes.
- IOException represents input/output errors.
- Files provides file operations.
- Path represents a file-system path.
- Paths creates Path objects.
- ArrayList provides a resizable list.
- Collection represents a group of objects.
- LinkedHashMap stores key-value pairs and preserves insertion order.
- List represents an ordered collection.
- Map is the general interface for key-value storage.

An import allows a class to refer to another class by its simple name instead of writing its fully qualified package name each time.

### 9.2 Student and room maps

The class declares:

Map<String, Student> students = new LinkedHashMap<>();

Map<String, Room> rooms = new LinkedHashMap<>();

A Map stores key-value pairs.

For the students map:
- Key type is String, containing the USN.
- Value type is Student, containing the complete student object.

For the rooms map:
- Key type is String, containing the room number.
- Value type is Room.

LinkedHashMap preserves insertion order. This makes the display order predictable.

The declaration uses the Map interface and creates a LinkedHashMap implementation. This is programming to an interface.

### 9.3 Generics

<String, Student> is a generic type declaration. It tells Java which key and value types the map stores.

Generics provide compile-time type checking and reduce the need for manual type casting.

### 9.4 Constructor and initial data

The HostelService constructor:
1. Creates the data directory using Files.createDirectories(dataFolder).
2. Calls loadData() to read existing records.
3. Adds sample rooms only if the room map is empty.
4. Adds sample students only if the student map is empty.

This means saved data is loaded before demo records are added. Existing records are not intentionally replaced with the sample data on each start.

### 9.5 students() and rooms()

These methods create new ArrayList objects and new Student or Room objects while holding the service lock.

For each stored record, the method copies its field values into a newly constructed object. The returned collection therefore contains detached object copies rather than references to the mutable objects stored in the maps.

This prevents request handlers from changing stored records by modifying an object returned from students() or rooms(). It also gives the handler a consistent snapshot of each object's fields at the time the synchronized method created the copy.

A deep copy is more work than returning the original map values, but it makes the boundary between the service's shared state and the HTTP response code safer.

### 9.6 synchronized keyword

The service methods that access shared collections are declared synchronized.

A synchronized instance method obtains the monitor lock of the current HostelService object before executing. Another thread cannot simultaneously execute a synchronized instance method on the same service object while that lock is held.

This protects operations on the shared maps from overlapping updates.

Example: if two requests try to allocate the last bed at the same time, synchronized service methods ensure that the validation and update operations do not execute simultaneously on the same HostelService instance.

Important: synchronized does not make the entire application automatically thread-safe. It protects code paths that use the same lock. All shared-state access must follow a consistent locking design.

### 9.7 clean()

clean(value):
- Returns an empty string if value is null.
- trim() removes leading and trailing whitespace.
- replace(",", " ") replaces commas with spaces.

Why replace commas? The project uses a simple comma-separated storage format. A comma inside a field would otherwise be mistaken for a separator.

Limitation: this is a teaching-level CSV approach, not a complete CSV parser or escaping implementation.

### 9.8 cleanFee()

The method accepts Paid regardless of letter case using equalsIgnoreCase(). Any other input becomes Pending.

This normalises the stored fee status to two expected values.

### 9.9 addStudent()

The method:
1. Cleans the USN and converts it to uppercase.
2. Cleans the name.
3. Rejects empty USN or name.
4. Uses containsKey() to prevent duplicate USNs.
5. If a room was supplied, uses rooms.get(roomNumber) to find it.
6. Rejects a missing room.
7. Rejects a full room.
8. Calls room.occupy().
9. Creates a Student object.
10. Stores it using students.put(usn, student).
11. Calls saveData().

Why is USN the map key? A USN uniquely identifies a student in this project, so lookup, update and delete operations can use it directly.

### 9.10 update()

Finds a student using students.get(usn). If the result is null, the student was not found. Otherwise it calls student.update(...) and saves the data.

### 9.11 delete()

Removes the student from the map. If no student existed, it throws an error.

If the student had a room, the service finds that room and calls vacate() to free one bed. It then saves the records.

### 9.12 allocate()

The method:
1. Finds the student.
2. Finds the requested room.
3. Checks that both exist.
4. Prevents assigning the same room again.
5. Checks that the new room has space.
6. Finds the student's old room.
7. Vacates the old room if one existed.
8. Occupies the new room.
9. Updates the student's room number.
10. Saves the records.

The new room is checked before the old room is vacated. This prevents a student from losing the existing room when the requested room is full.

### 9.13 vacate()

Vacating means removing a room allocation, not deleting the student.

The method checks that the student exists and has a room, decreases the room occupancy, sets the student's room to an empty string and saves the records.

### 9.14 addRoom()

The method:
- Cleans and uppercases the room number.
- Rejects an empty room number.
- Accepts capacity only from 1 to 10.
- Rejects duplicate room numbers.
- Creates a Room object with zero occupied beds.
- Stores it in the map.
- Saves the records.

### 9.15 loadData()

This method reads the CSV files.

For rooms:
1. Builds the path to rooms.csv.
2. Checks Files.exists().
3. Reads all lines using Files.readAllLines().
4. Loops through each line.
5. Splits the line by comma.
6. Checks for exactly four values.
7. Converts capacity and occupancy from String to int using Integer.parseInt().
8. Creates a Room object.
9. Stores it in the rooms map.

For students, it performs the corresponding operation using six fields.

The split(",", -1) argument preserves trailing empty fields. This matters when a student has no room allocation and the final field is empty.

### 9.16 saveData()

This method:
1. Creates a list for room lines.
2. Loops through all rooms.
3. Joins each room's fields with commas.
4. Creates a list for student lines.
5. Loops through all students.
6. Joins each student's fields with commas.
7. Writes the room list to rooms.csv.
8. Writes the student list to students.csv.

Files.write() writes the current list of lines. The files are rewritten after each successful data-changing operation.

### 9.17 Checked and unchecked exceptions

IOException is a checked exception. Java requires code to catch it or declare it with throws.

IllegalArgumentException and IllegalStateException are unchecked exceptions because they extend RuntimeException.

The service uses exceptions to report invalid operations such as duplicate USN, missing student or full room.

### 9.18 Concepts demonstrated

Packages, imports, interfaces, generics, Map, LinkedHashMap, ArrayList, Collection, methods, constructors, loops, conditions, null checks, String methods, exceptions, file handling, Path, Files, synchronized and object references.

## 10. Java file 4: HostelServer.java

**Purpose:** Starts the Java HTTP server, receives browser requests, calls HostelService and sends responses.

### 10.1 Important imports

- HttpServer creates the local HTTP server.
- HttpExchange represents an individual HTTP request and response.
- InetSocketAddress represents the IP address and port.
- OutputStream writes response bytes.
- URLDecoder decodes URL-encoded form data.
- StandardCharsets provides UTF-8.
- Files, Path and Paths locate and read website files.
- HashMap and Map hold form parameters.
- ArrayList and List hold JSON rows.
- ExecutorService and Executors manage the request thread pool.

### 10.2 main() method

The main method is the entry point of a normal Java application.

It:
1. Creates the HostelService object.
2. Creates an HTTP server on port 8080.
3. Registers the /api/ context with the api() handler.
4. Registers the / context with the staticFile() handler.
5. Creates a fixed thread pool with four workers.
6. Assigns the executor to the HTTP server.
7. Registers a shutdown hook to stop the server and release the executor.
8. Starts the server.
9. Prints the browser URL.

### 10.3 What is localhost?

localhost refers to the same computer on which the program is running. The URL http://localhost:8080 means the browser connects to the Java server on port 8080 on that computer.

A port identifies the network service endpoint. If another program already uses port 8080, the server may fail to start.

### 10.4 HTTP methods used

| Method | Meaning | Project use |
|---|---|---|
| GET | Read data | Fetch students, rooms and dashboard |
| POST | Create or perform an operation | Add student, add room, allocate, vacate |
| PUT | Update an existing resource | Update student |
| DELETE | Remove a resource | Delete student |

### 10.5 API route summary

| Request | Purpose |
|---|---|
| GET /api/students | Return all students |
| GET /api/rooms | Return all rooms |
| GET /api/dashboard | Return dashboard totals |
| POST /api/students | Add student |
| POST /api/rooms | Add room |
| POST /api/students/USN/allocate | Allocate room |
| POST /api/students/USN/vacate | Vacate room |
| PUT /api/students/USN | Update student |
| DELETE /api/students/USN | Delete student |

### 10.6 JSON

JSON means JavaScript Object Notation. It is a text format used to exchange structured data.

Example response:

{
  "usn": "4VV23CS001",
  "name": "Aarav Kumar",
  "course": "CSE",
  "room": "A-101",
  "fee": "Paid"
}

The Java methods studentToJson() and roomToJson() manually convert objects into JSON strings.

This project uses a small manual conversion method to avoid external libraries. A larger application should use a tested JSON library because manual JSON escaping can be incomplete.

### 10.7 quote()

The quote() helper adds JSON quotation marks and escapes backslashes and double quotation marks.

### 10.8 decode() and readParameters()

The browser sends form data in URL-encoded form.

readParameters():
1. Reads the request body.
2. Converts bytes to UTF-8 text.
3. Splits the body into field pairs using &.
4. Splits each pair at the first =.
5. Decodes the field name and value.
6. Stores them in a HashMap.

URLDecoder converts encoded values into readable text.

### 10.9 sendJson()

This method:
1. Converts the JSON string to UTF-8 bytes.
2. Sets Content-Type to application/json.
3. Sends the HTTP status code and response length.
4. Writes the response bytes.
5. Closes the output stream using try-with-resources.

### 10.10 api()

The API handler reads the requested path and HTTP method, then selects the matching operation using if and else if conditions.

It calls HostelService for data operations. If a route does not exist, it returns 404. If an exception occurs, it sends an error response.

Common status codes:
- 200 — successful request.
- 201 — resource created; the current code may use a different success status for some create routes.
- 400 — invalid request or operation error in this implementation.
- 404 — route or requested resource not found, depending on the handler.

Technical limitation: the current catch block maps all caught exceptions to status 400. A production API should distinguish validation errors, missing resources, and internal server errors more precisely.

### 10.11 staticFile()

This method serves the browser files:
- / becomes /index.html.
- The requested file path is resolved under the web folder.
- normalize() removes unnecessary path components.
- A check prevents serving a path outside the web directory.
- Files.exists() checks that the file exists.
- Files.isDirectory() rejects directories.
- The method chooses a content type for HTML, CSS or JavaScript.
- Files.readAllBytes() reads the file.
- The output stream sends it to the browser.

This is how the Java application serves the HTML, CSS and JavaScript files.

## 11. Multithreading — important viva topic

The server has now been configured with a fixed pool of four worker threads. This is an actual multithreading feature in the project.

### 11.1 What is a process?

A process is a running instance of a program. When the Hostel Room Management System runs, the operating system creates a Java process.

### 11.2 What is a thread?

A thread is an execution path within a process. Multiple threads in one process share the process's memory, but each thread has its own call stack and execution state.

### 11.3 Why use threads in this project?

Imagine multiple browser requests arrive close together:
- One request loads the student list.
- Another request loads the room list.
- Another request adds a student.
- Another request reads the dashboard.

A thread pool lets the server process multiple request tasks concurrently instead of making every request wait for one worker.

### 11.4 Exact implementation

The server imports:

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

It creates the pool:

ExecutorService requestExecutor = Executors.newFixedThreadPool(4);

It assigns the pool:

server.setExecutor(requestExecutor);

These statements must run before server.start().

### 11.5 Explain each statement

**ExecutorService** is an interface for managing task execution and lifecycle.

**Executors** is a utility class that provides factory methods for creating executor services.

**newFixedThreadPool(4)** creates a pool that uses at most four worker threads at a time. Tasks are submitted to the pool. If all four workers are busy, additional tasks wait in the queue.

**server.setExecutor(requestExecutor)** tells HttpServer to dispatch HTTP request tasks through this executor.

The Java HTTP server documentation specifies that the configured executor handles HTTP request tasks. The executor must be set before start().

### 11.6 How the request threads work

1. A browser sends an HTTP request.
2. HttpServer receives the request.
3. It submits the request-handling task to the configured executor.
4. An available worker thread executes the handler.
5. The handler calls HostelService.
6. The worker sends the HTTP response.
7. The worker becomes available for another task.

The pool reuses worker threads rather than creating a brand-new thread for every request.

### 11.7 Thread name logging

The API handler logs:

Thread.currentThread().getName()

The Eclipse Console can show names similar to pool-1-thread-1, pool-1-thread-2 and so on. This is a practical way to demonstrate which worker handled an API request.

### 11.8 What is a thread pool?

A thread pool is a group of reusable worker threads. It accepts tasks and assigns them to available workers.

Advantages:
- Avoids creating a new thread for every request.
- Limits the number of simultaneously active worker threads.
- Reuses existing threads.
- Queues extra tasks until a worker becomes available.

A fixed pool of four is a simple choice for this small local demonstration. It is not a claim that four is the ideal number for every server.

### 11.9 What is concurrency?

Concurrency means multiple tasks make progress during overlapping periods. They may take turns on CPU time or execute on different cores.

### 11.10 What is parallelism?

Parallelism means two or more tasks are literally executing at the same time on different CPU cores.

Concurrency is about managing multiple tasks; parallelism is about simultaneous execution.

### 11.11 What is a race condition?

A race condition occurs when the result depends on the timing or interleaving of multiple threads accessing shared data.

Example without protection:
- Room capacity is 2.
- Occupied beds is 1.
- Two requests both check that a bed is available.
- Both requests attempt to occupy it.
- The final count could incorrectly become 3.

The check and update must be protected as one coordinated operation.

### 11.12 synchronized in this project

HostelService methods that read or modify shared collections are synchronized.

A synchronized instance method locks the current HostelService object. Only one thread at a time can execute a synchronized instance method on that same object.

For example, addStudent(), allocate(), vacate() and delete() coordinate access to the same maps and room occupancy data.

This protects the critical operations from concurrent modification through these service methods.

### 11.13 What is a critical section?

A critical section is a part of a program that accesses shared mutable data and must be protected against unsafe concurrent access.

In this project, checking room capacity and changing room occupancy are part of a critical operation.

### 11.14 What is a monitor lock?

Every Java object can act as a monitor for synchronized operations. A thread must acquire the object's monitor before entering a synchronized instance method or block.

When the method finishes, the monitor is released.

### 11.15 What is thread safety?

Thread safety means an object or operation behaves correctly when accessed by multiple threads according to its intended concurrency rules.

The synchronized service methods protect the shared maps and the main update operations in this project. This is not a blanket guarantee for every possible future change. New code that accesses the same mutable data must follow the same locking policy.

### 11.16 Shutdown hook

The code registers:

Runtime.getRuntime().addShutdownHook(new Thread(() -> {
    server.stop(0);
    requestExecutor.shutdown();
}, "hostel-server-shutdown"));

A shutdown hook is a thread that the JVM starts during an orderly shutdown.

It stops the HTTP server and asks the executor to shut down. This is resource cleanup.

The lambda expression is the Runnable task passed to the Thread constructor. The thread is named hostel-server-shutdown.

### 11.17 Thread concepts not directly used

Be honest if asked:
- wait(), notify() and notifyAll() are not used.
- sleep() is not used.
- join() is not used.
- volatile is not used.
- ReentrantLock is not used.
- Thread priority is not configured.
- No custom thread is created for each student.

The project uses ExecutorService, a fixed thread pool, Thread.currentThread() for logging, a shutdown-hook Thread and synchronized service methods.

### 11.18 Difference between Thread and Runnable

Thread is a class representing a thread of execution.

Runnable is an interface representing a task that can be executed by a thread.

The executor accepts tasks and manages worker threads. The shutdown hook creates a Thread with a Runnable lambda.

### 11.19 Difference between start() and run()

start() asks the JVM to start a new thread. The JVM then invokes run() on that new thread.

Calling run() directly is an ordinary method call and does not start a separate thread.

### 11.20 Common thread states

- NEW — thread object created but not started.
- RUNNABLE — eligible to run or running on the CPU.
- BLOCKED — waiting to acquire a monitor lock.
- WAITING — waiting indefinitely for another action.
- TIMED_WAITING — waiting for a limited time.
- TERMINATED — execution has ended.

### 11.21 Deadlock

Deadlock occurs when threads wait indefinitely for locks held by one another.

This project uses one service monitor for its synchronized instance methods, which avoids a multi-lock cycle in the current service design. Future code that introduces multiple locks must acquire them consistently.

### 11.22 Starvation

Starvation occurs when a thread repeatedly fails to get the resources or CPU time it needs because other work keeps taking priority.

### 11.23 Why not create a new Thread for every request?

Creating a thread for every request has overhead and can consume too many resources under load. A fixed thread pool reuses workers and limits active worker count.

### 11.24 Why four threads?

Four is a simple demonstration setting. It allows several request tasks to be active while keeping resource usage bounded. The correct pool size for a real application depends on request workload, blocking operations, CPU resources and load testing.

## 12. HTML, CSS and JavaScript integration

Although Java is the main programming language, the browser interface uses three web technologies.

### HTML

HTML defines the structure: headings, navigation, forms, buttons, tables, cards and dashboard sections.

### CSS

CSS controls presentation: layout, spacing, colours, typography, responsive behaviour and visual status labels.

### JavaScript

JavaScript handles button clicks, form submission, search, filters, API requests and page updates.

### fetch()

fetch() sends an HTTP request from the browser to the Java server. The JavaScript code reads the response and updates the interface.

### Promise and Promise.all()

A Promise represents the eventual result of an asynchronous operation.

Promise.all() waits for multiple promises to complete. The project uses it to fetch student and room data together before rendering the page.

### DOM

DOM means Document Object Model. The browser represents the HTML page as objects. JavaScript uses methods such as getElementById() and querySelectorAll() to access and update those objects.

## 13. Data storage and persistence

### What is CSV?

CSV means Comma-Separated Values. It is a plain-text format in which each line represents a record and commas separate fields.

Example rooms.csv row:

A-101,2 Sharing,2,2

This means:
- Room number: A-101
- Type: 2 Sharing
- Capacity: 2
- Occupied: 2

Example students.csv row:

4VV23CS001,Aarav Kumar,CSE,9876543210,A-101,Paid

### What is persistence?

Persistence means data remains stored after the program stops. The service writes data to files, then loads those files when the program starts again.

### Why CSV instead of a database?

CSV is simple, readable and requires no database installation or JDBC driver. It is suitable for a small academic demonstration.

A database would be better for larger systems requiring multiple users, transactions, complex searches, access control and stronger data integrity.

### Current storage limitations

- CSV fields are handled using a simple comma split.
- The project replaces commas in input rather than implementing full CSV escaping.
- There is no database transaction.
- There is no backup or recovery mechanism.
- The whole file is rewritten after a data-changing operation.
- This is suitable for a small demonstration, not high-volume production storage.

## 14. Important Java concepts — quick reference

| Concept | Meaning | Where it appears |
|---|---|---|
| Class | Blueprint for objects | Student, Room, HostelService |
| Object | Instance of a class | Student and Room records |
| Constructor | Initialises an object | Student(), Room(), HostelService() |
| Encapsulation | Hides internal data | private fields and methods |
| Access modifier | Controls visibility | public, private |
| final | Prevents reassignment | USN, room number, capacity |
| static | Belongs to class, not each object | main() and server fields |
| this | Refers to current object | Student constructor |
| Method | Performs a task | allocate(), saveData() |
| Parameter | Input to a method | addStudent arguments |
| Return value | Result returned by a method | getAvailable(), hasSpace() |
| Interface | Defines a contract | Map, Collection, ExecutorService |
| Generics | Type parameters | Map<String, Student> |
| ArrayList | Resizable array-based list | snapshots and output rows |
| LinkedHashMap | Ordered key-value collection | students and rooms |
| Loop | Repeats instructions | reading and writing records |
| if / else | Conditional execution | validation and routing |
| Exception | Represents an error condition | IOException and IllegalArgumentException |
| try-with-resources | Closes a resource automatically | response output stream |
| File handling | Reads and writes files | loadData(), saveData() |
| Thread | Independent execution path | HTTP workers and shutdown hook |
| Thread pool | Reusable worker threads | Executors.newFixedThreadPool(4) |
| Synchronization | Coordinates shared access | synchronized service methods |
| HTTP | Browser-server communication protocol | localhost:8080 |
| API | Programmatic interface | /api/students and other routes |
| JSON | Structured text exchange format | API responses |
| CRUD | Create, Read, Update, Delete | student management |

## 15. Operators and syntax used

- = assignment operator: stores a value.
- == equality comparison for primitive values or reference identity; for String content use equals().
- != not-equal comparison.
- < and > less-than and greater-than.
- ++ increment by one.
- -- decrement by one.
- + addition or String concatenation.
- && logical AND; both conditions must be true.
- || logical OR; at least one condition must be true.
- ! logical NOT; reverses a boolean result.
- ?: ternary conditional operator.
- . accesses a field or calls a method on an object.
- () invokes a method or constructor.
- {} defines a block.
- [] accesses an array element.
- ; terminates a Java statement.

## 16. Common viva questions and model answers

### Basic Java

**Q1. What is Java?**  
Java is a high-level, class-based, object-oriented programming language. Java source code is compiled into bytecode, which runs on the Java Virtual Machine.

**Q2. What is JVM?**  
JVM stands for Java Virtual Machine. It executes Java bytecode and provides runtime services such as memory management.

**Q3. What is JDK?**  
JDK stands for Java Development Kit. It includes tools needed to develop Java programs, including the compiler.

**Q4. What is JRE?**  
JRE stands for Java Runtime Environment. It provides the runtime components required to run Java applications. Modern JDK distributions include the runtime.

**Q5. What is bytecode?**  
Bytecode is the intermediate instruction format generated by the Java compiler. The JVM executes it.

**Q6. What is a class?**  
A class is a blueprint that defines fields and methods for its objects.

**Q7. What is an object?**  
An object is an instance of a class with its own state and access to the class's methods.

**Q8. What is a constructor?**  
A constructor initialises a new object. It has the same name as the class and no return type.

**Q9. What is encapsulation?**  
Encapsulation combines data and related methods in a class and restricts direct access to internal state. We use private fields and public methods.

**Q10. What is the difference between private and public?**  
private members are accessible within their declaring class. public members are accessible from other classes subject to normal Java access rules.

**Q11. Why is USN final?**  
The project treats USN as a student's identity key. It should not change during the object's lifetime.

**Q12. What is this?**  
this refers to the current object. It distinguishes an object's field from a parameter with the same name.

**Q13. What is the difference between == and equals()?**  
For objects, == compares references. String.equals() compares text content.

**Q14. What is null?**  
null means a reference does not currently refer to an object.

**Q15. What is a method?**  
A method is a named block of code that performs an operation and may accept parameters and return a result.

### OOP

**Q16. What are the four main OOP principles?**  
Encapsulation, abstraction, inheritance and polymorphism.

**Q17. Which OOP concepts are clearly demonstrated here?**  
Encapsulation is demonstrated through private fields and methods. Objects and classes are used throughout. The project does not demonstrate a meaningful inheritance hierarchy or runtime polymorphism.

**Q18. What is abstraction?**  
Abstraction exposes the operations needed by a caller while hiding implementation details. For example, the server calls HostelService.allocate() without needing to know every internal map update.

**Q19. What is inheritance?**  
Inheritance allows one class to extend another class and reuse or specialise its behaviour. This project does not need a custom inheritance hierarchy.

**Q20. What is polymorphism?**  
Polymorphism allows the same interface or parent type to refer to different implementations. The project uses interface references such as Map with a LinkedHashMap implementation, which demonstrates programming to an interface. It does not use a custom overridden class hierarchy.

### Collections and data structures

**Q21. What is a collection?**  
A collection stores and manages a group of objects.

**Q22. What is a Map?**  
A Map stores key-value pairs. Each key identifies a value.

**Q23. Why use LinkedHashMap?**  
It provides key-based lookup and preserves insertion order, which makes record display predictable.

**Q24. What is the difference between ArrayList and LinkedHashMap?**  
ArrayList stores an ordered sequence of elements accessed by index. LinkedHashMap stores values associated with unique keys.

**Q25. Why use USN as the student key?**  
It is treated as a unique identifier, so lookup, update and deletion are straightforward.

**Q26. What is a generic?**  
A generic type parameter specifies which data types a class or interface can work with, such as Map<String, Student>.

**Q27. What does containsKey() do?**  
It checks whether a key is present in a map.

**Q28. What does get() return if a key is missing?**  
For this map, get() returns null when the key is absent.

### Exceptions and file handling

**Q29. What is an exception?**  
An exception is an event that disrupts normal program execution and can be handled by exception-handling code.

**Q30. What is the difference between checked and unchecked exceptions?**  
Checked exceptions must be caught or declared. Unchecked exceptions extend RuntimeException and do not have that compile-time requirement.

**Q31. Why does the service use IOException?**  
Reading and writing files can fail, so methods declare IOException to report file-operation failures.

**Q32. What is try-with-resources?**  
It automatically closes resources that implement AutoCloseable when the try block ends.

**Q33. What is CSV?**  
CSV is a text format where commas separate fields and each line generally represents one record.

**Q34. What is persistence?**  
Persistence means retaining data beyond the lifetime of the running program.

**Q35. What happens when the application restarts?**  
HostelService creates the data folder if necessary, loads rooms.csv and students.csv, and adds sample data only if the corresponding maps are empty.

### Project logic

**Q36. How do you prevent duplicate students?**  
The service uses students.containsKey(usn) before inserting a new student.

**Q37. How do you prevent over-allocation?**  
The service checks room.hasSpace() before calling occupy().

**Q38. What happens when a student vacates a room?**  
The room occupancy decreases and the student's room field becomes empty. The student record remains.

**Q39. What happens when a student is deleted?**  
The student is removed and the assigned room's occupancy is decreased, if a room was assigned.

**Q40. How is available bed count calculated?**  
Available beds equal capacity minus occupied beds.

**Q41. Why is the room checked before vacating the old room during allocation?**  
If the new room is full, the student's existing allocation remains unchanged.

**Q42. Why are sample records inserted?**  
They make the application immediately demonstrable on its first run when no saved records exist.

### Web and networking

**Q43. What is HTTP?**  
HTTP is a request-response protocol used for communication between a browser and a server.

**Q44. What is an API?**  
An API defines how one software component requests operations or data from another component.

**Q45. What is JSON?**  
JSON is a text format for structured data exchange.

**Q46. What is localhost?**  
localhost refers to the same computer that is running the application.

**Q47. What is a port?**  
A port is a logical endpoint used to direct network traffic to an application service. This project listens on port 8080.

**Q48. What is the difference between GET and POST?**  
GET requests data. POST submits data or requests an operation that creates or changes state.

**Q49. What is the difference between PUT and DELETE?**  
PUT updates a resource. DELETE requests removal of a resource.

**Q50. Why does JavaScript use fetch()?**  
fetch() sends HTTP requests to the Java backend without requiring a full page reload.

### Threads and concurrency

**Q51. What is a thread?**  
A thread is an execution path within a process.

**Q52. Why use multithreading here?**  
It allows multiple HTTP request tasks to be handled concurrently.

**Q53. Which class manages the worker pool?**  
ExecutorService represents the service, and Executors creates it using newFixedThreadPool(4).

**Q54. What does fixed thread pool of four mean?**  
At most four worker threads actively execute tasks at a time. Extra tasks wait in the executor queue.

**Q55. What is synchronization?**  
Synchronization coordinates access to shared data so that protected code does not execute concurrently under the same monitor lock.

**Q56. Why is synchronized used in HostelService?**  
Multiple request threads can access the same students and rooms maps. Synchronization protects the service operations that read or update those shared structures.

**Q57. What is a race condition?**  
A race condition occurs when concurrent operations produce an incorrect result because their execution order affects shared data.

**Q58. What is a deadlock?**  
Deadlock occurs when threads wait indefinitely for locks held by one another.

**Q59. What is a thread pool?**  
A thread pool is a group of reusable worker threads that execute submitted tasks.

**Q60. What is the difference between concurrency and parallelism?**  
Concurrency means tasks make progress in overlapping periods. Parallelism means tasks execute simultaneously on different processing units.

**Q61. What is the difference between start() and run()?**  
start() creates a new thread of execution. Calling run() directly does not create a new thread.

**Q62. What is ExecutorService.shutdown()?**  
It starts an orderly shutdown: previously submitted tasks can finish, but new tasks are not accepted.

**Q63. Why not use synchronized on every method in every class?**  
Synchronization should protect shared mutable state where needed. Unnecessary locking can reduce concurrency and complicate the design.

**Q64. Does synchronized make every object in the application thread-safe?**  
No. It only coordinates code that uses the same monitor. All access to shared mutable state must follow the same protection strategy.

### Design and evaluation

**Q65. Why did you choose Java?**  
Java supports object-oriented programming, collections, exception handling, file operations and multithreading, which are relevant to our second-year syllabus.

**Q66. Why did you not use MySQL?**  
The scope is a small mini-project. CSV keeps setup simple and allows us to focus on Java fundamentals. A database is a possible future improvement.

**Q67. What is the main limitation?**  
The application is a local academic prototype. It has no authentication, database transactions, production-grade CSV parsing, or deployment configuration.

**Q68. How can the project be improved?**  
Add a database using JDBC, user authentication, role-based access, input validation, audit logs, reports, backups, and a deployed server.

**Q69. What did you learn?**  
We applied OOP, collections, file handling, exception handling, HTTP communication, frontend integration and multithreading in one working application.

**Q70. What is the most important class?**  
HostelService is the central business-logic class because it coordinates student and room operations, validation, synchronisation and persistence.

## 17. Demonstration plan in Eclipse

Before the demonstration:
1. Open the project in Eclipse.
2. Confirm JDK 17 is selected.
3. Expand src/main/java.
4. Keep Student.java, Room.java, HostelService.java and HostelServer.java easy to open.
5. Ensure port 8080 is free.
6. Do not run two copies of the server at the same time.

Recommended explanation and demo order:

| Step | What to show | What to explain |
|---|---|---|
| 1 | Student.java | Class, fields, constructor, encapsulation |
| 2 | Room.java | Capacity, occupancy, validation |
| 3 | HostelService.java | Collections, CRUD, CSV, synchronized |
| 4 | HostelServer.java | HTTP server, API routes, thread pool |
| 5 | Eclipse Console | Server startup and worker thread names |
| 6 | Browser dashboard | Dashboard counts |
| 7 | Add student | POST request and object creation |
| 8 | Allocate room | Capacity check and occupancy update |
| 9 | Vacate room | Occupancy decrease without deleting student |
| 10 | Fee update | Update operation |
| 11 | Restart application | CSV persistence |

### Thread demonstration

1. Run HostelServer.java as a Java Application in Eclipse.
2. Open the application in the browser.
3. Refresh the dashboard and open the Students and Rooms pages.
4. Look at the Eclipse Console.
5. Explain that API request logs show the worker thread name, such as pool-1-thread-1.
6. If multiple requests arrive close together, the pool can use different workers.
7. Explain that synchronized service methods protect the shared data.

Do not promise that every refresh will show a different thread. A thread pool reuses workers, and short requests may be handled by the same worker.

## 18. Sample two-minute presentation script

"Good morning. Our mini-project is Hostel Room Management System, developed using Core Java, HTML, CSS and JavaScript.

The objective is to simplify hostel administration by maintaining student details, room capacity, room allocation, vacancy and fee status.

We divided the Java backend into three main parts. Student and Room are model classes. HostelService contains the business logic and uses LinkedHashMap collections to store objects. HostelServer starts a local HTTP server and exposes API routes to the browser.

When the administrator performs an action, JavaScript sends an HTTP request. The Java server receives it and calls the corresponding service method. The service validates the operation, updates the objects and saves the records into CSV files. The browser then refreshes the displayed data.

We also implemented multithreading using a fixed thread pool of four workers. This allows multiple HTTP request tasks to be processed concurrently. Since the student and room maps are shared, the service methods use synchronized to protect the main data operations.

The project demonstrates object-oriented programming, collections, exception handling, file handling, HTTP communication and multithreading. Thank you."

## 19. Honest limitations to remember

1. The application is intended for a local classroom demonstration.
2. It has no authentication or role-based authorisation.
3. CSV is used instead of a relational database.
4. The CSV implementation is intentionally simple and does not support every CSV escaping rule.
5. The API's error handling is simplified.
6. Manual JSON generation is used to avoid external dependencies.
7. The thread pool is fixed at four workers for demonstration; it is not load-tested for production.
8. Synchronization protects the service's main map operations, but future shared-state code must follow the same locking discipline.
9. There is no online payment integration.
10. There is no cloud deployment in the current local version.

## 20. Future enhancements

- JDBC and MySQL or PostgreSQL.
- Admin login and role-based access.
- Separate student and warden dashboards.
- Fee receipts and payment gateway integration.
- Room-wise and month-wise reports.
- Search by USN, name, room and fee status.
- Export reports to PDF or Excel.
- Audit log of allocation and fee changes.
- Automated backup and restore.
- Better validation and robust CSV or database transactions.
- Deployment to a secure server.

## 21. Final revision checklist

Before facing faculty, make sure you can explain without reading:
- What each of the four Java classes does.
- Why Student and Room are separate classes.
- What constructor, object, private, final and this mean.
- Why LinkedHashMap is used.
- How addStudent(), allocate(), vacate() and delete() work.
- How CSV data is loaded and saved.
- What GET, POST, PUT and DELETE mean.
- What JSON and localhost mean.
- What a thread and thread pool are.
- Why the server uses four worker threads.
- Why synchronized is used in HostelService.
- What a race condition is.
- What the current limitations are.

**Best preparation strategy:** First understand the four Java files in order: Student.java → Room.java → HostelService.java → HostelServer.java. Then rehearse the request flow and the thread-pool explanation. If you understand those, most questions about this project can be answered from the actual implementation.
