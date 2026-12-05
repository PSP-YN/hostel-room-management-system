# Hostel Room Management System

A simple second-year engineering mini project using Core Java, HTML, CSS and JavaScript.

## Main features
- View hostel students, rooms and bed availability.
- Register, edit, search and delete student records.
- Add rooms and set their bed capacity.
- Allocate a room to a student or vacate the room.
- Track whether hostel fees are Paid or Pending.
- Save records in CSV files so they remain after restarting the program.
- Handle HTTP requests using a four-worker Java thread pool.

## Technologies
- Java 17: classes, objects, constructors, encapsulation, collections, loops, conditions, methods, exceptions, file handling and multithreading.
- HTML: webpage structure.
- CSS: webpage design and responsive layout.
- JavaScript: button actions and communication with the Java server.
- CSV: simple local data storage.

No database, framework, Maven or external Java library is required.

## Open and run in Eclipse IDE

This repository includes Eclipse project configuration files, so it can be imported directly.

1. Open Eclipse IDE for Java Developers.
2. Select **File → Import → General → Existing Projects into Workspace**.
3. Choose **Select root directory** and browse to this project folder.
4. Select **Hostel-Room-Management-System**, then click **Finish**.
5. Expand the Java source folder and open com.hostel.server.HostelServer.
6. Right-click HostelServer.java and choose **Run As → Java Application**.
7. Open http://localhost:8080 in your browser.

Use JDK 17 or newer. The Eclipse project is configured for Java 17. Keep the Eclipse Run Configuration working directory set to the project root so the web and data folders are found. Stop the server from the Eclipse Console using the red Terminate button.

## Run the project

### Linux
1. Open a terminal inside this project folder.
2. Run: chmod +x run.sh
3. Run: ./run.sh
4. Open http://localhost:8080 in a browser.

### Windows
1. Open the project folder.
2. Double-click run.bat.
3. Open http://localhost:8080 in a browser.

Press Ctrl+C in the terminal to stop the server.

## Project folders
- src/main/java/com/hostel/model: Student and Room classes.
- src/main/java/com/hostel/service: hostel operations and CSV file handling.
- src/main/java/com/hostel/server: Java web server, API and request thread pool.
- web/index.html: webpage structure.
- web/css/style.css: webpage styling.
- web/js/app.js: browser actions and API calls.
- docs/CODE-EXPLANATION.md: source-code explanation.
- docs/FACULTY-PRESENTATION-GUIDE.md: detailed project, Java concepts, multithreading explanation and viva questions.

## Multithreading
HostelServer uses Executors.newFixedThreadPool(4) and assigns it to HttpServer before startup. This allows up to four request tasks to run concurrently. HostelService uses synchronized methods to coordinate access to shared student and room data. The API handler logs the worker thread name to the Eclipse Console.

## Data files
The program creates a data folder automatically. It stores:
- students.csv: student information.
- rooms.csv: room information and occupancy.

The data folder is not uploaded to GitHub because it contains records created while running the application.

## Academic scope
This project is designed for a local classroom demonstration. It does not include login, online payments or a database. These can be added as future improvements.
