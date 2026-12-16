# Hostel Room Management System — Short Notes

## Project summary
A Java application with the existing HostelHub browser dashboard. It registers students, adds rooms, allocates beds and displays hostel occupancy.

## Main Java classes
- Student: stores USN, name, course, phone, room number and fee status.
- Room: stores room number, room type, capacity and occupied beds.
- HostelServer: connects the browser to Java and performs the operations.
- HostelManagement: contains the simple console version of the core allocation idea.

## Technologies
- Java: application logic and data objects.
- HTML: dashboard structure.
- CSS: dashboard design.
- JavaScript: button actions and display updates.
- Java HttpServer: local connection between browser and Java.
- ArrayList: temporary in-memory storage.

## How the application works
1. Start `HostelServer.java`.
2. Open `http://localhost:8080` in a browser.
3. HTML displays the HostelHub dashboard.
4. JavaScript sends requests to Java when buttons are used.
5. Java updates Student and Room objects in ArrayLists.
6. Java sends updated JSON data to the browser.

## Room allocation conditions
1. Student must exist.
2. Student must not already have a room.
3. Room must exist.
4. Room must have a free bed.
5. Increase occupied beds and update the student's room number.

## Important Java expressions
- `new Student(...)` creates a Student object.
- `students.add(...)` stores the object in an ArrayList.
- `student == null` means the student was not found.
- `equalsIgnoreCase()` compares text without case sensitivity.
- `occupied < capacity` means the room has a free bed.
- `occupied++` increases the occupied count by one.
- `capacity - occupied` gives the number of available beds.

## Important web terms
- HTTP server: receives requests from the browser.
- localhost: the same computer on which the application is running.
- GET: retrieve data.
- POST: submit data or perform an action.
- PUT: update data.
- DELETE: remove data.
- JSON: text format used to exchange data.
- `fetch()`: sends requests from JavaScript to Java.

## Sample demonstration
Student: Preethan H K  
USN: 25VVCECSE0048  
Course: CSE  
Room: A101  
Room type: 2 Sharing  
Capacity: 2  
After one allocation: occupied = 1, available = 1.

## Limitations
Records are stored in memory and are cleared when the server stops. There is no database, login system or payment gateway. Fee status is a simple Paid/Pending field.

## Run on Fedora / Linux
```bash
cd /home/psp/projects/Hostel-Room-Management-System
./run.sh
```
Then open `http://localhost:8080` in a browser. Keep the terminal open while using the application. For Eclipse steps and a faculty demo sequence, read `docs/EXECUTION-AND-DEMO-GUIDE.md`.
