# Project Explanation

## What the project does
Hostel Room Management System is a small Java application with a browser dashboard. It stores student details, stores room details and assigns available beds to students. The HostelHub dashboard layout is kept as the user interface.

## How the application works
1. The browser loads `web/index.html` and `web/css/style.css` from the Java server.
2. Buttons and forms run simple JavaScript functions in `web/js/app.js`.
3. JavaScript sends form values to `HostelServer.java`.
4. The Java server updates the `ArrayList` objects and sends the latest records back as JSON.
5. The dashboard displays the updated student and room information.

## The Java classes
- `Student`: stores USN, name, course, phone, room number and fee status. Private fields are accessed through public methods.
- `Room`: stores room number, room type, capacity and occupied beds. It checks availability before increasing occupancy.
- `HostelServer`: starts the local web server, receives browser requests, finds students and rooms, and performs registration, editing, deletion and allocation.
- `HostelManagement`: keeps a small console-based version of the core OOP allocation logic for basic Java practice.

## Room allocation logic
1. Find the student using the USN.
2. Check that the student does not already have a room.
3. Find the selected room.
4. Check that the room has at least one available bed.
5. Increase the room's occupied count and store the room number in the student record.

If any check fails, the server returns an error message and does not allocate the room.

## Concepts used
Classes, objects, constructors, encapsulation, private fields, getters, setters, ArrayList, methods, loops, if-else statements, HTTP request handling, HTML forms and JavaScript fetch requests.

## Limitations
- Data is kept in memory and is lost when the server stops.
- The application runs locally on the same computer.
- It is an academic mini-project, not a production hostel platform.
- Fee status is a simple Paid/Pending field; it does not process payments.

## Demonstration data
Student: Preethan H K  
USN: 25VVCECSE0048  
Course: CSE  
Room: A101  
Room type: 2 Sharing  
Capacity: 2
