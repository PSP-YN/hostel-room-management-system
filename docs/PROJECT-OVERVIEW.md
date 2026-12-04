# Project Overview

## Problem statement
Manual hostel room allocation and student record maintenance can cause duplicate entries, incorrect occupancy counts and difficulty identifying vacant beds.

## Proposed solution
A browser-based application for maintaining student and room records, allocating or vacating beds, and monitoring hostel fee status. Java multithreading monitors pending fees in the background and handles multiple browser requests concurrently.

## Objectives
1. Maintain student details digitally.
2. Track room capacity and occupied beds.
3. Prevent allocation to a full room.
4. Search and update student records.
5. Display hostel occupancy at a glance.
6. Demonstrate basic multithreading and thread-safe data access.

## Modules
Dashboard, Student Management, Room Management, Room Allocation, Room Vacating, Fee Status and Background Fee Monitoring.

## Threading design
- FeeMonitor implements Runnable and checks the number of students with pending fees every 60 seconds.
- HostelServer starts the monitor on a separate named Thread.
- ExecutorService provides five worker threads for concurrent HTTP requests.
- HostelService uses synchronized methods to protect shared student and room collections and CSV updates.
- A shutdown hook interrupts the background monitor and stops the server resources.

## Workflow
Start the Java server, open the browser interface, add rooms, register students, allocate beds and monitor occupancy. In parallel, the background fee monitor periodically reports the number of pending-fee records in the server terminal.

## Limitations
This academic version has no login system and stores records in local CSV files. It is designed for a single-computer demonstration. The fee monitor reports to the terminal only; it does not send reminders to students.
