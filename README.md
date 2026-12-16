# Hostel Room Management System

HostelHub is a browser-based hostel management mini-project built with Java, HTML, CSS and JavaScript. Java owns the records and business rules; the browser provides the user interface.

## Features
- Dashboard with student, room, occupied-bed, available-bed and pending-fee totals.
- Add, search, edit and delete student records.
- Add rooms with a room number, room type and bed capacity.
- Allocate and vacate student rooms.
- Remove empty rooms. The Java server rejects deletion if a room is occupied or still referenced by a student.
- Prevent duplicate USNs, duplicate room numbers and allocations beyond room capacity.

## 1. Requirements for any computer
Install:
1. Java Development Kit (JDK) 17 or later.
2. Eclipse IDE for Java Developers if you want to use the IDE. Eclipse is optional.
3. A modern browser such as Chrome, Firefox or Edge.

Check Java:
~~~bash
java -version
javac -version
~~~
Both commands should report a JDK installation. A browser or JRE alone is not enough because the source files must be compiled.

No database, Node.js, Maven, Gradle, external Java libraries or internet connection is required after downloading the project.

## 2. Get the project

### Download ZIP
1. Open https://github.com/PSP-YN/hostel-room-management-system
2. Select Code → Download ZIP.
3. Extract the ZIP.
4. Open a terminal in the extracted Hostel-Room-Management-System folder.

### Clone with Git
Install Git, then run:
~~~bash
git clone https://github.com/PSP-YN/hostel-room-management-system.git
cd hostel-room-management-system
~~~
If you downloaded the ZIP, do not clone again; open a terminal in the extracted folder.

## 3. Run from a terminal

### Windows Command Prompt
Open Command Prompt in the project folder:
~~~bat
if not exist bin mkdir bin
javac -d bin src\Student.java src\Room.java src\HostelManagement.java src\HostelServer.java
java -cp bin HostelServer
~~~

### Windows PowerShell
Open PowerShell in the project folder:
~~~powershell
New-Item -ItemType Directory -Force bin | Out-Null
javac -d bin src/Student.java src/Room.java src/HostelManagement.java src/HostelServer.java
java -cp bin HostelServer
~~~

### macOS / Linux
Open Terminal in the project folder:
~~~bash
mkdir -p bin
javac -d bin src/Student.java src/Room.java src/HostelManagement.java src/HostelServer.java
java -cp bin HostelServer
~~~

### One-command run on macOS / Linux
The repository includes run.sh:
~~~bash
./run.sh
~~~
If permission is denied, run chmod +x run.sh once, then retry.

### Open the application
1. Keep the terminal open; it is running the Java server.
2. Open a browser on the same computer.
3. Visit http://localhost:8080.
4. Stop the server with Ctrl+C in the terminal.

The server binds to 127.0.0.1, so it is intended to be accessed on the same computer. It is not configured as a public or LAN-hosted service.

## 4. Run using Eclipse IDE

The repository includes Eclipse project metadata (.project and .classpath).

### Import
1. Start Eclipse IDE for Java Developers.
2. Select File → Import.
3. Choose General → Existing Projects into Workspace → Next.
4. Browse to the extracted Hostel-Room-Management-System folder as the root directory.
5. Ensure the project is selected and click Finish.
6. If Eclipse reports a JRE/JDK problem, open Preferences → Java → Installed JREs and add/select JDK 17 or later. On macOS this is under Eclipse → Settings/Preferences.
7. In Project → Properties → Java Build Path → Libraries, confirm the project uses that JDK.

### Run the browser application
1. In Package Explorer, expand the project and open src → HostelServer.java.
2. Right-click in the editor and select Run As → Java Application.
3. Keep the Eclipse Console open.
4. Open http://localhost:8080 in your browser.

HostelServer is the main class. Do not run Student.java or Room.java directly; they are model classes.

### If Run As → Java Application is unavailable
1. Select Run → Run Configurations → Java Application.
2. Create a new configuration.
3. Set Project to Hostel-Room-Management-System.
4. Set Main class to HostelServer.
5. Under Arguments → Working directory, choose Other and select the project root (the folder containing src and web).
6. Click Apply → Run.
7. Open http://localhost:8080.

The working directory matters because the Java server reads web/index.html, web/css/style.css and web/js/app.js using relative paths.

## 5. Use the application
1. Open Rooms → Add room. Enter a unique room number, type and positive bed capacity.
2. Open Students → Add student. Enter a unique USN and student details. You may select a room with a free bed during registration.
3. Use Edit to update name, course, phone or fee status.
4. Use Allocate to assign a room to an unallocated student.
5. Use Vacate to release the current bed.
6. Use Delete to remove a student. If assigned, the server also releases that room's occupied-bed count.
7. Use Remove room on a room card to delete an empty room. Occupied or student-referenced rooms are protected.
8. Return to Overview to see updated totals.

## 6. Troubleshooting
- Port 8080 already in use: stop the other application using port 8080, then restart HostelServer. Do not run two copies simultaneously.
- javac not recognized: install a JDK, configure PATH/JAVA_HOME and reopen the terminal.
- Eclipse unresolved JRE: add an installed JDK under Java → Installed JREs and select it in the project build path.
- Browser cannot connect: confirm the Java server is still running and use exactly http://localhost:8080.
- Page has no styling: check web/css/style.css exists and start Java with the project root as working directory.
- Java cannot find web files: change to the project root before running. In Eclipse, set the Run Configuration working directory to the project root.
- Room deletion rejected: vacate or delete every student assigned to that room first.
- Records disappear after restart: expected; see the data-storage section.

## 7. How data is stored
The Java server holds live records in two in-memory collections:
- ArrayList<Student> students — Student objects.
- ArrayList<Room> rooms — Room objects.

The browser requests the records from Java. Java updates the ArrayLists and returns JSON. The browser renders that response. There is no database and no file persistence. Records exist only in the Java process RAM and are lost when the server stops or restarts. This is a deliberate simplification for this academic mini-project.

## 8. Codebase map
~~~text
Hostel-Room-Management-System/
├── src/
│   ├── Student.java              Student model
│   ├── Room.java                 Room model and capacity rules
│   ├── HostelManagement.java     Console-based OOP workflow
│   └── HostelServer.java         Browser server, API and in-memory data
├── web/
│   ├── index.html                Page structure and forms
│   ├── css/style.css             HostelHub appearance and responsive layout
│   └── js/app.js                 Browser events, API calls and rendering
├── docs/                         Project and code explanations, execution and viva
├── output/                       Report, presentation, notes and screenshots
├── scripts/                      Document-generation scripts
├── .project and .classpath       Eclipse project configuration
└── run.sh                        Compile and run helper for macOS/Linux
~~~

## 9. Full code explanation
Read docs/COMPLETE-CODEBASE-EXPLANATION.md for the architecture, every source file's role, important methods, API routes, browser-to-Java request lifecycle, validation and limitations.

For a literal line-by-line explanation of Java and browser source files, read docs/LINE-BY-LINE-EXPLANATION.md.

## 10. Academic project details
- Project: Hostel Room Management System (HostelHub)
- Student: Preethan H K
- USN: 25VVCECSE0048
- Programme: Computer Science and Engineering
- Course context: Object Oriented Programming with Java

## 11. Current limitations
- Data disappears when the Java server stops.
- The application is intended for local, single-computer demonstration.
- There is no database, login/authentication, role management or real payment processing.
- Fee status is only a Paid/Pending field; no money is collected.
- The application uses Java's built-in HTTP server and requires no external backend service.
