# Viva Preparation

1. What is the project? A hostel administration application for student records and room allocation.
2. What is a class? A blueprint that defines data and behaviour.
3. What is an object? An instance of a class.
4. What is encapsulation? Keeping fields private and providing controlled access through methods.
5. Why use LinkedHashMap? It stores records by unique key and preserves insertion order.
6. How are duplicate USNs prevented? The service checks the map before inserting a student.
7. How is room over-allocation prevented? The Room class checks available capacity before occupancy is increased.
8. What is exception handling? Handling runtime errors with try, catch and throw.
9. How is data stored? Student and room details are saved in CSV files.
10. What is CRUD? Create, Read, Update and Delete.
11. What does HTML do? Defines the structure of the browser page.
12. What does CSS do? Controls layout, colours and responsive styling.
13. How does Java communicate with the UI? The browser sends HTTP requests and receives JSON responses.
14. What is multithreading? Running multiple threads of execution within one program.
15. What is a thread? A lightweight path of execution within a process.
16. What is Runnable? An interface whose run() method contains the work a thread executes.
17. Why does FeeMonitor implement Runnable? It separates the background task logic from the Thread object.
18. What does start() do? It starts a new thread and then the JVM invokes run() on that thread.
19. What is the difference between start() and run()? start() creates a new execution path; calling run() directly is an ordinary method call.
20. Why use sleep()? It pauses the fee-monitor thread between checks and avoids continuous CPU usage.
21. Why use interrupt()? It requests that a thread stop waiting and exit its task cleanly.
22. What is synchronization? Controlling concurrent access to shared data so operations do not interfere with each other.
23. Why are HostelService methods synchronized? Multiple HTTP worker threads may access the student and room collections at the same time.
24. What is ExecutorService? A Java utility that manages a pool of worker threads.
25. Why use a thread pool? It reuses a fixed number of worker threads instead of creating a new thread for every request.
26. What does the fee monitor do? It counts students whose fee status is Pending every 60 seconds and prints the count in the server terminal.
27. Does the fee monitor update fee status or send SMS? No. It is a read-only demonstration task.
28. What is a future enhancement? JDBC/MySQL, authentication, fee receipts and PDF reports.
