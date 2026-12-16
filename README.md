# Hostel Room Management System

A simple browser-based hostel management mini-project for the III-semester Object Oriented Programming with Java course. The original HostelHub dashboard design is retained. Java handles the records and room-allocation rules; HTML, CSS and a small amount of JavaScript display the interface.

## Features
- Dashboard showing students, rooms, occupied beds and available beds.
- Register, edit, search and delete student records.
- Add rooms with a room type and bed capacity.
- Remove rooms only when they are empty; occupied rooms cannot be deleted.
- Allocate a room, vacate a room and prevent over-allocation.
- Display room occupancy and student fee status.

## How data is stored
The Java server stores `Student` objects in `ArrayList<Student>` and `Room` objects in `ArrayList<Room>`. These collections live in the server process memory (RAM). The browser does not own the main records: JavaScript sends HTTP requests to `HostelServer`, Java updates the lists and returns JSON. There is no database or file persistence. Stopping or restarting the server clears all records. This is intentional for the basic OOP mini-project version.

## Technologies and Java concepts
- Java classes, objects, constructors and encapsulation.
- ArrayList to store student and room objects.
- Methods, loops and if-else conditions for searching, validation and allocation.
- Java's built-in `HttpServer` to connect the browser to Java.
- HTML, CSS and JavaScript for the retained HostelHub interface.

## Requirements
- JDK 11 or later.
- A modern web browser.
- No external Java libraries, database or internet connection.

## Run on Fedora / Linux
```bash
cd /home/psp/projects/Hostel-Room-Management-System
./run.sh
```
Open `http://localhost:8080` and keep the terminal open. Press `Ctrl+C` to stop the server.

Manual compile and run:
```bash
javac -d bin src/Student.java src/Room.java src/HostelManagement.java src/HostelServer.java
java -cp bin HostelServer
```

## Run in Eclipse
1. Import this folder using File → Import → Existing Projects into Workspace.
2. Open `src/HostelServer.java`.
3. Right-click and choose Run As → Java Application.
4. Keep the Eclipse Console running and open `http://localhost:8080`.

## Room removal rule
Each room card has a **Remove room** action. Java rejects the request if the room has occupied beds or any student record still refers to it. Vacate or reassign the students first, then remove the room.

## Project files
- `src/Student.java` — student data and access methods.
- `src/Room.java` — room capacity and occupancy logic.
- `src/HostelServer.java` — HTTP server, validation and record operations.
- `src/HostelManagement.java` — console version of the core allocation logic.
- `web/` — HTML, CSS and JavaScript for HostelHub.
- `docs/LINE-BY-LINE-EXPLANATION.md` — explanation of every Java source line.
- `docs/PROJECT-EXPLANATION.md` — end-to-end project explanation.
- `docs/EXECUTION-AND-DEMO-GUIDE.md` — terminal, Eclipse and faculty demo steps.
- `docs/VIVA-QUESTIONS.md` — viva questions and answers.
- `output/` — report, presentation and short notes.

## Important limitations
Data is temporary and is lost when the server stops. The application has no database, login/authentication or payment gateway. Fee status is a Paid/Pending field only.
