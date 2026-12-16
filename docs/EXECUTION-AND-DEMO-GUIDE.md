# How to Execute and Demonstrate the Project

## A. Run on Fedora / Linux
1. Open Terminal.
2. Run:
   ```bash
   cd /home/psp/projects/Hostel-Room-Management-System
   ./run.sh
   ```
3. Wait for the message that the server is running on `http://localhost:8080`.
4. Open that address in Chrome or Firefox.
5. Keep the terminal open. Press `Ctrl+C` to stop the server.

The run script compiles the Java files and starts the server. Use JDK 11 or later.

## B. Run using Eclipse IDE
1. Import the folder using File → Import → General → Existing Projects into Workspace.
2. Expand `src` and open `HostelServer.java`.
3. Choose Run As → Java Application.
4. Keep the Eclipse Console running and open `http://localhost:8080`.
5. Stop the server from the Eclipse Console when finished.

## C. Suggested faculty demonstration
Start with an empty dashboard. Explain that Java stores the records in two ArrayLists in RAM.

1. Open **Rooms** and click **Add room**. Create A101, type `2 Sharing`, capacity `2`.
2. Add B202, type `Single`, capacity `1`.
3. Open **Students** and add Preethan H K, USN `25VVCECSE0048`, course `CSE`, phone (optional), room A101 and fee status Paid.
4. Show the dashboard: one student, two rooms, one occupied bed and two available beds.
5. Add a second student without a room and use **Allocate** to assign A101.
6. A101 should now show two occupied beds and zero available beds. Explain that another allocation is rejected because the room is full.
7. Demonstrate **Edit**, **Vacate** and **Delete** student actions.
8. Demonstrate room removal: try removing occupied A101 first; Java must reject it. Vacate or delete its allocated students, then remove A101.
9. Remove the empty B202 room. Show the room count and occupancy update on the dashboard.

## D. How data is stored
- `HostelServer.java` owns `ArrayList<Student> students` and `ArrayList<Room> rooms`.
- A new student is constructed and added using `students.add(student)`.
- A new room is constructed and added using `rooms.add(room)`.
- JavaScript uses `fetch()` to send HTTP requests; the server changes the lists and returns JSON.
- These lists exist only in RAM. They are not written to a file or database.
- When the server stops or restarts, the lists are recreated empty. This is why the application opens with no previous records.

## E. Simple explanation of each file
- `Student.java`: student fields, constructor, getters, setters and display method.
- `Room.java`: room fields, capacity, occupied count, available-bed calculation, allocate and vacate methods.
- `HostelManagement.java`: simple console workflow for the core allocation logic.
- `HostelServer.java`: starts the HTTP server, routes requests, validates data and updates ArrayLists.
- `web/index.html`: dashboard structure and forms.
- `web/css/style.css`: original HostelHub design and responsive styling.
- `web/js/app.js`: browser actions, API requests and display refresh.

## F. Troubleshooting
**Port 8080 is in use:** Stop the older server before starting another copy.

**Permission denied:** Run `chmod +x run.sh` once.

**`javac` not found:** Install JDK 11 or later and ensure `java` and `javac` are on PATH.

**Browser cannot connect:** Check the terminal or Eclipse Console; the Java server must still be running.

**Records disappeared:** Expected. The current implementation stores records in RAM only.
