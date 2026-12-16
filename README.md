# Hostel Room Management System

A simple browser-based hostel management mini-project for the III-semester Object Oriented Programming with Java course. The original HostelHub dashboard design is retained. Java handles the records and room-allocation rules; HTML, CSS and a small amount of JavaScript display the interface.

## Features
- Dashboard showing students, rooms, occupied beds and available beds.
- Register, edit, search and delete student records.
- Add rooms with a room type and bed capacity.
- Allocate a room, vacate a room and prevent over-allocation.
- Display room occupancy and student fee status.

## Technologies and Java concepts
- Java classes, objects, constructors and encapsulation.
- ArrayList to store student and room objects.
- Methods, loops and if-else conditions for searching and allocation.
- Java's built-in `HttpServer` to connect the browser to Java.
- HTML for page structure, CSS for the existing dashboard design and JavaScript for button actions.

## Requirements
- JDK 11 or later.
- A modern web browser.
- No external libraries, database or internet connection.

## Run on Fedora / Linux
1. Open Terminal.
2. Go to the project folder:
   `cd /home/psp/projects/Hostel-Room-Management-System`
3. Start the project:
   `./run.sh`
4. Open this address in your browser:
   `http://localhost:8080`
5. Keep the Terminal open while using the application. Press `Ctrl+C` to stop it.

To compile manually:
`javac -d bin src/Student.java src/Room.java src/HostelManagement.java src/HostelServer.java`

To run after compiling:
`java -cp bin HostelServer`

## Run in Eclipse
1. Open Eclipse and import this folder using File → Import → Existing Projects into Workspace.
2. Expand `src` and open `HostelServer.java`.
3. Right-click the file and choose Run As → Java Application.
4. Keep the Eclipse Console running and open `http://localhost:8080` in a browser.
5. Stop the server from the Eclipse Console when finished.

## Project files
- `src/Student.java` — stores student details.
- `src/Room.java` — stores room capacity and occupancy.
- `src/HostelServer.java` — starts the local server and handles browser requests.
- `src/HostelManagement.java` — simple console version of the same core allocation idea.
- `web/index.html` — HostelHub dashboard structure.
- `web/css/style.css` — dashboard styling.
- `web/js/app.js` — form actions, navigation and display updates.
- `docs/LINE-BY-LINE-EXPLANATION.md` — Java source explanation.
- `docs/WEB-UI-AND-SERVER-EXPLANATION.md` — explains the browser interface and Java server.
- `docs/EXECUTION-AND-DEMO-GUIDE.md` — step-by-step terminal, Eclipse and faculty demo instructions.
- `docs/VIVA-QUESTIONS.md` — viva questions and answers.
- `output/` — report, presentation and revision notes.

## Important limitation
Student and room records are stored in ArrayLists in memory. They are cleared when the Java server stops. This keeps the project focused on basic Java OOP and avoids database setup.

## Demonstration data
- Student: Preethan H K
- USN: 25VVCECSE0048
- Course: CSE
- Room: A101
- Room type: 2 Sharing
- Capacity: 2
