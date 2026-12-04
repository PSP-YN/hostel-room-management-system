# Hostel Room Management System

A beginner-friendly academic mini project built with Core Java, HTML, CSS and vanilla JavaScript.

## Features
- Dashboard: students, rooms, occupied beds, vacant beds and pending fees
- Student registration, editing, searching and deletion
- Room creation and capacity tracking
- Room allocation and vacating with full-room validation
- Fee status tracking (Paid / Pending)
- CSV file storage that persists records after restart
- Background fee monitor using Java threads
- Concurrent HTTP request handling using a fixed thread pool
- Responsive browser interface

## Technology
- Java 17: object-oriented programming, collections, file handling, exception handling and multithreading
- HTML5 and CSS3
- Vanilla JavaScript Fetch API
- CSV files for local persistence
- Java built-in HttpServer and ExecutorService

No Maven, external Java libraries, database server or framework is required.

## Run on Linux / macOS
    chmod +x run.sh
    ./run.sh

## Run on Windows
Double-click run.bat or execute it from Command Prompt.

Open http://localhost:8080. Stop the server with Ctrl+C. First run creates sample rooms and students. Runtime records are stored in data/students.csv and data/rooms.csv.

## Threading concepts
1. Runnable: FeeMonitor implements Runnable and contains the background task.
2. Thread: HostelServer creates and starts a named Thread for the fee monitor.
3. sleep(): the monitor waits 60 seconds between checks instead of continuously using CPU.
4. interrupt(): the shutdown hook interrupts the monitor so it can stop cleanly.
5. ExecutorService: a fixed pool of five worker threads handles HTTP requests concurrently.
6. synchronized: public data operations in HostelService protect shared student and room data from concurrent updates.

The fee monitor is read-only. It counts pending-fee records and prints a summary in the terminal once per minute. It does not send messages or change fee statuses.

## Structure
- src/main/java/com/hostel/model: Student and Room classes
- src/main/java/com/hostel/service: hostel operations, CSV persistence and FeeMonitor
- src/main/java/com/hostel/server: Java HTTP server and API routes
- web/index.html: page structure
- web/css/style.css: responsive styles
- web/js/app.js: UI interactions and API requests
- docs: project and viva documentation

## Engineering concepts demonstrated
| Concept | Implementation |
|---|---|
| Classes and objects | Student, Room, HostelService and FeeMonitor |
| Encapsulation | Private fields and public methods |
| Constructors | Model and service initialisation |
| Collections | LinkedHashMap and ArrayList |
| Conditional statements and loops | Validation and room operations |
| Exception handling | Invalid input and full-room errors |
| File handling | CSV reading and writing |
| HTTP request/response | Java built-in HttpServer |
| Multithreading | Thread, Runnable, sleep and interrupt |
| Thread safety | synchronized service methods |
| Thread pool | ExecutorService with five workers |

## Academic scope
This version is intended for a local classroom demonstration. It has no authentication and uses CSV files to keep the implementation easy to understand. JDBC/MySQL, login roles, fee receipts and PDF reports are suitable future enhancements.

## License
MIT
