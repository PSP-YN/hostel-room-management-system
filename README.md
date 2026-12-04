# Hostel Room Management System

A simple second-year engineering mini project using Core Java, HTML and CSS.

## Main features
- View hostel students, rooms and bed availability.
- Register, edit, search and delete student records.
- Add rooms and set their bed capacity.
- Allocate a room to a student or vacate the room.
- Track whether hostel fees are Paid or Pending.
- Save records in CSV files so they remain after restarting the program.

## Technologies
- Java: classes, objects, constructors, encapsulation, collections, loops, conditions, methods, exceptions and file handling.
- HTML: webpage structure.
- CSS: webpage design and responsive layout.
- JavaScript: button actions and communication with the Java server.
- CSV: simple local data storage.

No database, framework, Maven or external Java library is required.

## Run the project

### Linux
1. Open a terminal inside this project folder.
2. Run: `chmod +x run.sh`
3. Run: `./run.sh`
4. Open http://localhost:8080 in a browser.

### Windows
1. Open the project folder.
2. Double-click `run.bat`.
3. Open http://localhost:8080 in a browser.

Press Ctrl+C in the terminal to stop the server.

## Project folders
- `src/main/java/com/hostel/model`: Student and Room classes.
- `src/main/java/com/hostel/service`: hostel operations and CSV file handling.
- `src/main/java/com/hostel/server`: Java web server and API.
- `web/index.html`: webpage structure.
- `web/css/style.css`: webpage styling.
- `web/js/app.js`: browser actions and API calls.
- `docs/CODE-EXPLANATION.md`: detailed explanation of the source code.

## Data files
The program creates a `data` folder automatically. It stores:
- `students.csv`: student information.
- `rooms.csv`: room information and occupancy.

The data folder is not uploaded to GitHub because it contains records created while running the application.

## Academic scope
This project is designed for a local classroom demonstration. It does not include login, online payments or a database. These can be added as future improvements.
