# Line-by-Line Java Source Code Explanation

This guide follows the exact source files in this project. Every physical source line is listed with its line number and an explanation, including blank lines and braces.

## Student.java

1. public class Student {
   Explanation: Declares the public class. The Java filename must match this class name.
2.     private String usn;
   Explanation: Declares a private text field. Private access prevents direct access from other classes.
3.     private String name;
   Explanation: Declares a private text field. Private access prevents direct access from other classes.
4.     private String course;
   Explanation: Declares a private text field. Private access prevents direct access from other classes.
5.     private String roomNumber;
   Explanation: Declares a private text field. Private access prevents direct access from other classes.
6. 
   Explanation: Blank line separating code sections for readability.
7.     public Student(String usn, String name, String course) {
   Explanation: Constructor. It runs when a new object is created and initializes the object fields.
8.         this.usn = usn;
   Explanation: Assigns a parameter value to a field of the current object. this refers to this object.
9.         this.name = name;
   Explanation: Assigns a parameter value to a field of the current object. this refers to this object.
10.         this.course = course;
   Explanation: Assigns a parameter value to a field of the current object. this refers to this object.
11.         this.roomNumber = "Not Allocated";
   Explanation: Assigns a parameter value to a field of the current object. this refers to this object.
12.     }
   Explanation: Closing brace ends the block opened above.
13. 
   Explanation: Blank line separating code sections for readability.
14.     public String getUsn() {
   Explanation: Getter method that returns a private field value.
15.         return usn;
   Explanation: Returns a value to the calling method and ends this method.
16.     }
   Explanation: Closing brace ends the block opened above.
17. 
   Explanation: Blank line separating code sections for readability.
18.     public String getName() {
   Explanation: Getter method that returns a private field value.
19.         return name;
   Explanation: Returns a value to the calling method and ends this method.
20.     }
   Explanation: Closing brace ends the block opened above.
21. 
   Explanation: Blank line separating code sections for readability.
22.     public String getCourse() {
   Explanation: Getter method that returns a private field value.
23.         return course;
   Explanation: Returns a value to the calling method and ends this method.
24.     }
   Explanation: Closing brace ends the block opened above.
25. 
   Explanation: Blank line separating code sections for readability.
26.     public String getRoomNumber() {
   Explanation: Getter method that returns a private field value.
27.         return roomNumber;
   Explanation: Returns a value to the calling method and ends this method.
28.     }
   Explanation: Closing brace ends the block opened above.
29. 
   Explanation: Blank line separating code sections for readability.
30.     public void setRoomNumber(String roomNumber) {
   Explanation: Setter method that updates a field. void means no value is returned.
31.         this.roomNumber = roomNumber;
   Explanation: Assigns a parameter value to a field of the current object. this refers to this object.
32.     }
   Explanation: Closing brace ends the block opened above.
33. 
   Explanation: Blank line separating code sections for readability.
34.     public void display() {
   Explanation: Declares a public method that performs an operation without returning a value.
35.         System.out.println(usn + "\t" + name + "\t" + course + "\t" + roomNumber);
   Explanation: Prints the text or values to the console and moves to the next line.
36.     }
   Explanation: Closing brace ends the block opened above.
37. }
   Explanation: Closing brace ends the block opened above.

## Room.java

1. public class Room {
   Explanation: Declares the public class. The Java filename must match this class name.
2.     private String roomNumber;
   Explanation: Declares a private text field. Private access prevents direct access from other classes.
3.     private int capacity;
   Explanation: Declares a private integer field for a numeric value.
4.     private int occupied;
   Explanation: Declares a private integer field for a numeric value.
5. 
   Explanation: Blank line separating code sections for readability.
6.     public Room(String roomNumber, int capacity) {
   Explanation: Constructor. It runs when a new object is created and initializes the object fields.
7.         this.roomNumber = roomNumber;
   Explanation: Assigns a parameter value to a field of the current object. this refers to this object.
8.         this.capacity = capacity;
   Explanation: Assigns a parameter value to a field of the current object. this refers to this object.
9.         this.occupied = 0;
   Explanation: Assigns a parameter value to a field of the current object. this refers to this object.
10.     }
   Explanation: Closing brace ends the block opened above.
11. 
   Explanation: Blank line separating code sections for readability.
12.     public String getRoomNumber() {
   Explanation: Getter method that returns a private field value.
13.         return roomNumber;
   Explanation: Returns a value to the calling method and ends this method.
14.     }
   Explanation: Closing brace ends the block opened above.
15. 
   Explanation: Blank line separating code sections for readability.
16.     public int getCapacity() {
   Explanation: Getter method that returns a private field value.
17.         return capacity;
   Explanation: Returns a value to the calling method and ends this method.
18.     }
   Explanation: Closing brace ends the block opened above.
19. 
   Explanation: Blank line separating code sections for readability.
20.     public int getOccupied() {
   Explanation: Getter method that returns a private field value.
21.         return occupied;
   Explanation: Returns a value to the calling method and ends this method.
22.     }
   Explanation: Closing brace ends the block opened above.
23. 
   Explanation: Blank line separating code sections for readability.
24.     public boolean isAvailable() {
   Explanation: Declares a method that returns true or false.
25.         return occupied < capacity;
   Explanation: Returns a value to the calling method and ends this method.
26.     }
   Explanation: Closing brace ends the block opened above.
27. 
   Explanation: Blank line separating code sections for readability.
28.     public void allocateRoom() {
   Explanation: Declares a public method that performs an operation without returning a value.
29.         if (isAvailable()) {
   Explanation: Checks a condition and runs the following block only when it is true.
30.             occupied++;
   Explanation: Increments the integer value by one.
31.         }
   Explanation: Closing brace ends the block opened above.
32.     }
   Explanation: Closing brace ends the block opened above.
33. 
   Explanation: Blank line separating code sections for readability.
34.     public void display() {
   Explanation: Declares a public method that performs an operation without returning a value.
35.         System.out.println(roomNumber + "\t" + capacity + "\t" + occupied
   Explanation: Prints the text or values to the console and moves to the next line.
36.                 + "\t" + (capacity - occupied));
   Explanation: Calculates available beds by subtracting occupied beds from total capacity.
37.     }
   Explanation: Closing brace ends the block opened above.
38. }
   Explanation: Closing brace ends the block opened above.

## HostelManagement.java

1. import java.util.ArrayList;
   Explanation: Imports a Java library class so it can be used by its simple name.
2. import java.util.Scanner;
   Explanation: Imports a Java library class so it can be used by its simple name.
3. 
   Explanation: Blank line separating code sections for readability.
4. public class HostelManagement {
   Explanation: Declares the public class. The Java filename must match this class name.
5. 
   Explanation: Blank line separating code sections for readability.
6.     static ArrayList<Student> students = new ArrayList<Student>();
   Explanation: Creates a class-level resizable list to store objects of the specified type.
7.     static ArrayList<Room> rooms = new ArrayList<Room>();
   Explanation: Creates a class-level resizable list to store objects of the specified type.
8.     static Scanner sc = new Scanner(System.in);
   Explanation: Creates a class-level Scanner connected to keyboard input.
9. 
   Explanation: Blank line separating code sections for readability.
10.     public static void main(String[] args) {
   Explanation: Java application entry point. public makes it accessible; static means no object is needed.
11.         int choice;
   Explanation: Declares an integer variable.
12. 
   Explanation: Blank line separating code sections for readability.
13.         do {
   Explanation: Starts a do-while loop. Its body executes at least once.
14.             System.out.println("\n--- HOSTEL ROOM MANAGEMENT SYSTEM ---");
   Explanation: Prints the text or values to the console and moves to the next line.
15.             System.out.println("1. Add Student");
   Explanation: Prints the text or values to the console and moves to the next line.
16.             System.out.println("2. Add Room");
   Explanation: Prints the text or values to the console and moves to the next line.
17.             System.out.println("3. Allocate Room");
   Explanation: Prints the text or values to the console and moves to the next line.
18.             System.out.println("4. Display Students");
   Explanation: Prints the text or values to the console and moves to the next line.
19.             System.out.println("5. Display Rooms");
   Explanation: Prints the text or values to the console and moves to the next line.
20.             System.out.println("6. Exit");
   Explanation: Prints the text or values to the console and moves to the next line.
21.             System.out.print("Enter your choice: ");
   Explanation: Prints a prompt without moving to the next line.
22. 
   Explanation: Blank line separating code sections for readability.
23.             choice = readNumber();
   Explanation: Calls the helper method that reads and validates an integer.
24. 
   Explanation: Blank line separating code sections for readability.
25.             switch (choice) {
   Explanation: Selects an operation based on the menu choice.
26.                 case 1:
   Explanation: Begins the branch for this matching switch value.
27.                     addStudent();
   Explanation: Executes the operation shown in this statement. Read it together with the surrounding method or condition.
28.                     break;
   Explanation: Exits the current switch branch or loop.
29.                 case 2:
   Explanation: Begins the branch for this matching switch value.
30.                     addRoom();
   Explanation: Executes the operation shown in this statement. Read it together with the surrounding method or condition.
31.                     break;
   Explanation: Exits the current switch branch or loop.
32.                 case 3:
   Explanation: Begins the branch for this matching switch value.
33.                     allocateRoom();
   Explanation: Calls the Room method that increments occupancy only when a bed is available.
34.                     break;
   Explanation: Exits the current switch branch or loop.
35.                 case 4:
   Explanation: Begins the branch for this matching switch value.
36.                     displayStudents();
   Explanation: Executes the operation shown in this statement. Read it together with the surrounding method or condition.
37.                     break;
   Explanation: Exits the current switch branch or loop.
38.                 case 5:
   Explanation: Begins the branch for this matching switch value.
39.                     displayRooms();
   Explanation: Executes the operation shown in this statement. Read it together with the surrounding method or condition.
40.                     break;
   Explanation: Exits the current switch branch or loop.
41.                 case 6:
   Explanation: Begins the branch for this matching switch value.
42.                     System.out.println("Thank you for using the system.");
   Explanation: Prints the text or values to the console and moves to the next line.
43.                     break;
   Explanation: Exits the current switch branch or loop.
44.                 default:
   Explanation: Fallback branch when no switch case matches.
45.                     System.out.println("Invalid choice. Enter a number from 1 to 6.");
   Explanation: Prints the text or values to the console and moves to the next line.
46.             }
   Explanation: Closing brace ends the block opened above.
47.         } while (choice != 6);
   Explanation: Ends the do-while loop and checks whether the menu should repeat. The loop continues while the choice is not 6.
48. 
   Explanation: Blank line separating code sections for readability.
49.         sc.close();
   Explanation: Executes the operation shown in this statement. Read it together with the surrounding method or condition.
50.     }
   Explanation: Closing brace ends the block opened above.
51. 
   Explanation: Blank line separating code sections for readability.
52.     static int readNumber() {
   Explanation: Calls the helper method that reads and validates an integer.
53.         while (!sc.hasNextInt()) {
   Explanation: Repeats the loop while the condition remains true.
54.             System.out.print("Enter a valid number: ");
   Explanation: Prints a prompt without moving to the next line.
55.             sc.next();
   Explanation: Consumes the next token, including invalid input, so validation can continue.
56.         }
   Explanation: Closing brace ends the block opened above.
57.         int number = sc.nextInt();
   Explanation: Declares an integer variable.
58.         sc.nextLine();
   Explanation: Reads a complete input line. trim removes leading and trailing whitespace when chained.
59.         return number;
   Explanation: Returns a value to the calling method and ends this method.
60.     }
   Explanation: Closing brace ends the block opened above.
61. 
   Explanation: Blank line separating code sections for readability.
62.     static void addStudent() {
   Explanation: Executes the operation shown in this statement. Read it together with the surrounding method or condition.
63.         System.out.print("Enter student USN: ");
   Explanation: Prints a prompt without moving to the next line.
64.         String usn = sc.nextLine().trim();
   Explanation: Declares a String variable for storing text.
65. 
   Explanation: Blank line separating code sections for readability.
66.         if (usn.isEmpty() || findStudent(usn) != null) {
   Explanation: Checks a condition and runs the following block only when it is true.
67.             System.out.println("Invalid or duplicate USN.");
   Explanation: Prints the text or values to the console and moves to the next line.
68.             return;
   Explanation: Executes the operation shown in this statement. Read it together with the surrounding method or condition.
69.         }
   Explanation: Closing brace ends the block opened above.
70. 
   Explanation: Blank line separating code sections for readability.
71.         System.out.print("Enter student name: ");
   Explanation: Prints a prompt without moving to the next line.
72.         String name = sc.nextLine().trim();
   Explanation: Declares a String variable for storing text.
73. 
   Explanation: Blank line separating code sections for readability.
74.         System.out.print("Enter course: ");
   Explanation: Prints a prompt without moving to the next line.
75.         String course = sc.nextLine().trim();
   Explanation: Declares a String variable for storing text.
76. 
   Explanation: Blank line separating code sections for readability.
77.         if (name.isEmpty() || course.isEmpty()) {
   Explanation: Checks a condition and runs the following block only when it is true.
78.             System.out.println("Name and course cannot be empty.");
   Explanation: Prints the text or values to the console and moves to the next line.
79.             return;
   Explanation: Executes the operation shown in this statement. Read it together with the surrounding method or condition.
80.         }
   Explanation: Closing brace ends the block opened above.
81. 
   Explanation: Blank line separating code sections for readability.
82.         students.add(new Student(usn, name, course));
   Explanation: Creates a Student object by calling its constructor and stores it in the students list.
83.         System.out.println("Student added successfully.");
   Explanation: Prints the text or values to the console and moves to the next line.
84.     }
   Explanation: Closing brace ends the block opened above.
85. 
   Explanation: Blank line separating code sections for readability.
86.     static void addRoom() {
   Explanation: Executes the operation shown in this statement. Read it together with the surrounding method or condition.
87.         System.out.print("Enter room number: ");
   Explanation: Prints a prompt without moving to the next line.
88.         String roomNumber = sc.nextLine().trim();
   Explanation: Declares a String variable for storing text.
89. 
   Explanation: Blank line separating code sections for readability.
90.         if (roomNumber.isEmpty() || findRoom(roomNumber) != null) {
   Explanation: Checks a condition and runs the following block only when it is true.
91.             System.out.println("Invalid or duplicate room number.");
   Explanation: Prints the text or values to the console and moves to the next line.
92.             return;
   Explanation: Executes the operation shown in this statement. Read it together with the surrounding method or condition.
93.         }
   Explanation: Closing brace ends the block opened above.
94. 
   Explanation: Blank line separating code sections for readability.
95.         System.out.print("Enter room capacity: ");
   Explanation: Prints a prompt without moving to the next line.
96.         int capacity = readNumber();
   Explanation: Declares an integer variable.
97. 
   Explanation: Blank line separating code sections for readability.
98.         if (capacity <= 0) {
   Explanation: Checks a condition and runs the following block only when it is true.
99.             System.out.println("Capacity must be greater than zero.");
   Explanation: Prints the text or values to the console and moves to the next line.
100.             return;
   Explanation: Executes the operation shown in this statement. Read it together with the surrounding method or condition.
101.         }
   Explanation: Closing brace ends the block opened above.
102. 
   Explanation: Blank line separating code sections for readability.
103.         rooms.add(new Room(roomNumber, capacity));
   Explanation: Creates a Room object by calling its constructor and stores it in the rooms list.
104.         System.out.println("Room added successfully.");
   Explanation: Prints the text or values to the console and moves to the next line.
105.     }
   Explanation: Closing brace ends the block opened above.
106. 
   Explanation: Blank line separating code sections for readability.
107.     static void allocateRoom() {
   Explanation: Calls the Room method that increments occupancy only when a bed is available.
108.         System.out.print("Enter student USN: ");
   Explanation: Prints a prompt without moving to the next line.
109.         String usn = sc.nextLine().trim();
   Explanation: Declares a String variable for storing text.
110. 
   Explanation: Blank line separating code sections for readability.
111.         System.out.print("Enter room number: ");
   Explanation: Prints a prompt without moving to the next line.
112.         String roomNumber = sc.nextLine().trim();
   Explanation: Declares a String variable for storing text.
113. 
   Explanation: Blank line separating code sections for readability.
114.         Student student = findStudent(usn);
   Explanation: Declares a reference variable for a Student object; it may also hold null.
115.         Room room = findRoom(roomNumber);
   Explanation: Declares a reference variable for a Room object; it may also hold null.
116. 
   Explanation: Blank line separating code sections for readability.
117.         if (student == null) {
   Explanation: Checks a condition and runs the following block only when it is true.
118.             System.out.println("Student not found.");
   Explanation: Prints the text or values to the console and moves to the next line.
119.         } else if (room == null) {
   Explanation: Closes the previous if block and begins another conditional branch. This condition is checked only if the earlier condition was false.
120.             System.out.println("Room not found.");
   Explanation: Prints the text or values to the console and moves to the next line.
121.         } else if (!student.getRoomNumber().equals("Not Allocated")) {
   Explanation: Closes the previous if block and begins another conditional branch. This condition is checked only if the earlier condition was false.
122.             System.out.println("This student already has a room.");
   Explanation: Prints the text or values to the console and moves to the next line.
123.         } else if (!room.isAvailable()) {
   Explanation: Closes the previous if block and begins another conditional branch. This condition is checked only if the earlier condition was false.
124.             System.out.println("This room is full.");
   Explanation: Prints the text or values to the console and moves to the next line.
125.         } else {
   Explanation: Closes the previous conditional block and begins the final alternative branch when all earlier conditions were false.
126.             room.allocateRoom();
   Explanation: Calls the Room method that increments occupancy only when a bed is available.
127.             student.setRoomNumber(room.getRoomNumber());
   Explanation: Updates the Student object with the selected room number.
128.             System.out.println("Room allocated successfully.");
   Explanation: Prints the text or values to the console and moves to the next line.
129.         }
   Explanation: Closing brace ends the block opened above.
130.     }
   Explanation: Closing brace ends the block opened above.
131. 
   Explanation: Blank line separating code sections for readability.
132.     static Student findStudent(String usn) {
   Explanation: Calls the student search method and receives the matching object or null.
133.         for (Student student : students) {
   Explanation: Loops through the elements in the specified collection.
134.             if (student.getUsn().equalsIgnoreCase(usn)) {
   Explanation: Checks a condition and runs the following block only when it is true.
135.                 return student;
   Explanation: Returns a value to the calling method and ends this method.
136.             }
   Explanation: Closing brace ends the block opened above.
137.         }
   Explanation: Closing brace ends the block opened above.
138.         return null;
   Explanation: Returns a value to the calling method and ends this method.
139.     }
   Explanation: Closing brace ends the block opened above.
140. 
   Explanation: Blank line separating code sections for readability.
141.     static Room findRoom(String roomNumber) {
   Explanation: Calls the room search method and receives the matching object or null.
142.         for (Room room : rooms) {
   Explanation: Loops through the elements in the specified collection.
143.             if (room.getRoomNumber().equalsIgnoreCase(roomNumber)) {
   Explanation: Checks a condition and runs the following block only when it is true.
144.                 return room;
   Explanation: Returns a value to the calling method and ends this method.
145.             }
   Explanation: Closing brace ends the block opened above.
146.         }
   Explanation: Closing brace ends the block opened above.
147.         return null;
   Explanation: Returns a value to the calling method and ends this method.
148.     }
   Explanation: Closing brace ends the block opened above.
149. 
   Explanation: Blank line separating code sections for readability.
150.     static void displayStudents() {
   Explanation: Executes the operation shown in this statement. Read it together with the surrounding method or condition.
151.         System.out.println("\nUSN\tName\tCourse\tRoom Number");
   Explanation: Prints the text or values to the console and moves to the next line.
152.         for (Student student : students) {
   Explanation: Loops through the elements in the specified collection.
153.             student.display();
   Explanation: Calls the display method on the current object.
154.         }
   Explanation: Closing brace ends the block opened above.
155.         if (students.isEmpty()) {
   Explanation: Checks a condition and runs the following block only when it is true.
156.             System.out.println("No students added.");
   Explanation: Prints the text or values to the console and moves to the next line.
157.         }
   Explanation: Closing brace ends the block opened above.
158.     }
   Explanation: Closing brace ends the block opened above.
159. 
   Explanation: Blank line separating code sections for readability.
160.     static void displayRooms() {
   Explanation: Executes the operation shown in this statement. Read it together with the surrounding method or condition.
161.         System.out.println("\nRoom\tCapacity\tOccupied\tAvailable");
   Explanation: Prints the text or values to the console and moves to the next line.
162.         for (Room room : rooms) {
   Explanation: Loops through the elements in the specified collection.
163.             room.display();
   Explanation: Calls the display method on the current object.
164.         }
   Explanation: Closing brace ends the block opened above.
165.         if (rooms.isEmpty()) {
   Explanation: Checks a condition and runs the following block only when it is true.
166.             System.out.println("No rooms added.");
   Explanation: Prints the text or values to the console and moves to the next line.
167.         }
   Explanation: Closing brace ends the block opened above.
168.     }
   Explanation: Closing brace ends the block opened above.
169. }
   Explanation: Closing brace ends the block opened above.
