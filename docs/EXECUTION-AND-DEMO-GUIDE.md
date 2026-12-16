# How to Execute and Demonstrate the Project

## A. Run on Fedora / Linux

1. Open Terminal.
2. Move to the project folder:

   ```bash
   cd /home/psp/projects/Hostel-Room-Management-System
   ```

3. Start the project:

   ```bash
   ./run.sh
   ```

4. Wait for the message:

   ```text
   Hostel Management System is running.
   Open http://localhost:8080 in your browser.
   ```

5. Open Firefox or Chrome and visit `http://localhost:8080`.
6. Keep the terminal open while demonstrating the application.
7. Press `Ctrl+C` in the terminal to stop the server.

The run script compiles the Java source files and then starts the server. You do not need to compile manually every time.

## B. Run using Eclipse IDE

1. Open Eclipse.
2. Choose File → Import → General → Existing Projects into Workspace.
3. Select `/home/psp/projects/Hostel-Room-Management-System` and finish importing.
4. In the Package Explorer, expand `src`.
5. Open `HostelServer.java`.
6. Right-click inside the file and choose Run As → Java Application.
7. Check the Eclipse Console for the server-running message.
8. Open `http://localhost:8080` in Chrome or Firefox.
9. Keep Eclipse running while using the dashboard. Click the red Stop button in the Console to stop the server.

Use JDK 11 or later. If Eclipse reports that no JRE is configured, open Window → Preferences → Java → Installed JREs, add the installed JDK and select it.

## C. Suggested faculty demonstration

Start with an empty dashboard and explain that Java stores Student and Room objects in ArrayLists.

1. Open the **Rooms** page and click **Add room**.
2. Enter room number `A101`, room type `2 Sharing`, capacity `2` and save.
3. Add another room: `B202`, type `Single`, capacity `1`.
4. Open the **Students** page and click **Add student**.
5. Enter name `Preethan H K`, USN `25VVCECSE0048`, course `CSE`, choose room `A101`, and set fee status to `Paid`.
6. Save and show that the student appears in the student directory.
7. Return to **Overview**. Show the student count, room count, occupied beds and available beds.
8. Explain that A101 now has one occupied bed and one available bed.
9. Add a second student without a room, then use the **Allocate** action to assign that student to A101.
10. Show that A101 is now full. Attempting to allocate another student to A101 must be rejected.
11. Demonstrate **Edit**, **Vacate** and **Delete** if time permits.

## D. What to explain in simple words

- HTML defines the dashboard elements.
- CSS controls the appearance and layout.
- JavaScript handles clicks, forms and browser updates.
- `HostelServer.java` receives browser requests and performs the operations in Java.
- `Student.java` stores student information.
- `Room.java` stores room capacity and occupied beds.
- `ArrayList` stores the Student and Room objects while the server is running.
- `allocate()` checks the student, selected room and available capacity before changing the records.

## E. Troubleshooting

**Port 8080 is already in use:** Stop any older running copy of the project, then run `./run.sh` again.

**`Permission denied` for run.sh:** Run `chmod +x run.sh` once, then run `./run.sh`.

**`javac: command not found`:** Install a JDK and ensure `java` and `javac` are available in the terminal PATH.

**Browser says it cannot connect:** Check that the Java server is still running in Terminal or Eclipse and that the address is exactly `http://localhost:8080`.

**Records disappeared:** This is expected after stopping the server. The current project uses in-memory ArrayLists and does not save records to a database or file.
