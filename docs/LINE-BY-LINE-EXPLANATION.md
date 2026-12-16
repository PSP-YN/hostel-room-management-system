# Line-by-Line Java Source Code Explanation

This guide explains every line in the Java source files. The browser interface files are explained separately in `WEB-UI-AND-SERVER-EXPLANATION.md`.

## Student.java

Source file: `src/Student.java`

1. `public class Student {`
   Explanation: Declares a public Java class. The filename matches this class name.
2. `    private String usn;`
   Explanation: Declares a private field that stores data inside the object.
3. `    private String name;`
   Explanation: Declares a private field that stores data inside the object.
4. `    private String course;`
   Explanation: Declares a private field that stores data inside the object.
5. `    private String phone;`
   Explanation: Declares a private field that stores data inside the object.
6. `    private String roomNumber;`
   Explanation: Declares a private field that stores data inside the object.
7. `    private String fee;`
   Explanation: Declares a private field that stores data inside the object.
8. ``
   Explanation: Blank line separates code sections and improves readability.
9. `    public Student(String usn, String name, String course) {`
   Explanation: Constructor. It runs when an object is created and assigns its initial values.
10. `        this(usn, name, course, "", "Pending");`
   Explanation: Executes this Java statement. The semicolon marks its end.
11. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
12. ``
   Explanation: Blank line separates code sections and improves readability.
13. `    public Student(String usn, String name, String course, String phone, String fee) {`
   Explanation: Constructor. It runs when an object is created and assigns its initial values.
14. `        this.usn = usn;`
   Explanation: Stores a value in a field of the current object. `this` refers to the current object.
15. `        this.name = name;`
   Explanation: Stores a value in a field of the current object. `this` refers to the current object.
16. `        this.course = course;`
   Explanation: Stores a value in a field of the current object. `this` refers to the current object.
17. `        this.phone = phone;`
   Explanation: Stores a value in a field of the current object. `this` refers to the current object.
18. `        this.fee = fee;`
   Explanation: Stores a value in a field of the current object. `this` refers to the current object.
19. `        this.roomNumber = "";`
   Explanation: Stores a value in a field of the current object. `this` refers to the current object.
20. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
21. ``
   Explanation: Blank line separates code sections and improves readability.
22. `    public String getUsn() { return usn; }`
   Explanation: This line contributes to the current operation in the method.
23. `    public String getName() { return name; }`
   Explanation: This line contributes to the current operation in the method.
24. `    public String getCourse() { return course; }`
   Explanation: This line contributes to the current operation in the method.
25. `    public String getPhone() { return phone; }`
   Explanation: This line contributes to the current operation in the method.
26. `    public String getRoomNumber() { return roomNumber; }`
   Explanation: This line contributes to the current operation in the method.
27. `    public String getFee() { return fee; }`
   Explanation: This line contributes to the current operation in the method.
28. ``
   Explanation: Blank line separates code sections and improves readability.
29. `    public void setName(String name) { this.name = name; }`
   Explanation: This line contributes to the current operation in the method.
30. `    public void setCourse(String course) { this.course = course; }`
   Explanation: This line contributes to the current operation in the method.
31. `    public void setPhone(String phone) { this.phone = phone; }`
   Explanation: This line contributes to the current operation in the method.
32. `    public void setFee(String fee) { this.fee = fee; }`
   Explanation: This line contributes to the current operation in the method.
33. `    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }`
   Explanation: This line contributes to the current operation in the method.
34. ``
   Explanation: Blank line separates code sections and improves readability.
35. `    public void display() {`
   Explanation: Prints the object details in the console.
36. `        System.out.println(usn + "\t" + name + "\t" + course + "\t"`
   Explanation: Displays a prompt or message in the console.
37. `                + (roomNumber.isEmpty() ? "Not Allocated" : roomNumber));`
   Explanation: Checks whether the string or collection contains no value or items.
38. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
39. `}`
   Explanation: Closes the current method, class, loop or conditional block.

## Room.java

Source file: `src/Room.java`

1. `public class Room {`
   Explanation: Declares a public Java class. The filename matches this class name.
2. `    private String roomNumber;`
   Explanation: Declares a private field that stores data inside the object.
3. `    private String type;`
   Explanation: Declares a private field that stores data inside the object.
4. `    private int capacity;`
   Explanation: Declares a private field that stores data inside the object.
5. `    private int occupied;`
   Explanation: Declares a private field that stores data inside the object.
6. ``
   Explanation: Blank line separates code sections and improves readability.
7. `    public Room(String roomNumber, int capacity) {`
   Explanation: Constructor. It runs when an object is created and assigns its initial values.
8. `        this(roomNumber, "Standard", capacity);`
   Explanation: Executes this Java statement. The semicolon marks its end.
9. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
10. ``
   Explanation: Blank line separates code sections and improves readability.
11. `    public Room(String roomNumber, String type, int capacity) {`
   Explanation: Constructor. It runs when an object is created and assigns its initial values.
12. `        this.roomNumber = roomNumber;`
   Explanation: Stores a value in a field of the current object. `this` refers to the current object.
13. `        this.type = type;`
   Explanation: Stores a value in a field of the current object. `this` refers to the current object.
14. `        this.capacity = capacity;`
   Explanation: Stores a value in a field of the current object. `this` refers to the current object.
15. `        this.occupied = 0;`
   Explanation: Stores a value in a field of the current object. `this` refers to the current object.
16. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
17. ``
   Explanation: Blank line separates code sections and improves readability.
18. `    public String getRoomNumber() { return roomNumber; }`
   Explanation: This line contributes to the current operation in the method.
19. `    public String getType() { return type; }`
   Explanation: This line contributes to the current operation in the method.
20. `    public int getCapacity() { return capacity; }`
   Explanation: This line contributes to the current operation in the method.
21. `    public int getOccupied() { return occupied; }`
   Explanation: This line contributes to the current operation in the method.
22. `    public int getAvailable() { return capacity - occupied; }`
   Explanation: This line contributes to the current operation in the method.
23. `    public boolean isAvailable() { return occupied < capacity; }`
   Explanation: This line contributes to the current operation in the method.
24. ``
   Explanation: Blank line separates code sections and improves readability.
25. `    public void allocateRoom() {`
   Explanation: Increases occupied beds only if the room has free capacity.
26. `        if (isAvailable()) occupied++;`
   Explanation: Checks a condition. The block runs only when the condition is true.
27. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
28. ``
   Explanation: Blank line separates code sections and improves readability.
29. `    public void addStudent() { allocateRoom(); }`
   Explanation: This line contributes to the current operation in the method.
30. ``
   Explanation: Blank line separates code sections and improves readability.
31. `    public void vacateRoom() {`
   Explanation: Reduces occupied beds only when at least one bed is occupied.
32. `        if (occupied > 0) occupied--;`
   Explanation: Checks a condition. The block runs only when the condition is true.
33. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
34. ``
   Explanation: Blank line separates code sections and improves readability.
35. `    public void display() {`
   Explanation: Prints the object details in the console.
36. `        System.out.println(roomNumber + "\t" + capacity + "\t" + occupied`
   Explanation: Displays a prompt or message in the console.
37. `                + "\t" + getAvailable());`
   Explanation: Executes this Java statement. The semicolon marks its end.
38. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
39. `}`
   Explanation: Closes the current method, class, loop or conditional block.

## HostelManagement.java

Source file: `src/HostelManagement.java`

1. `import java.util.ArrayList;`
   Explanation: Imports a Java class used by this source file.
2. `import java.util.Scanner;`
   Explanation: Imports a Java class used by this source file.
3. ``
   Explanation: Blank line separates code sections and improves readability.
4. `public class HostelManagement {`
   Explanation: Declares a public Java class. The filename matches this class name.
5. ``
   Explanation: Blank line separates code sections and improves readability.
6. `    static ArrayList<Student> students = new ArrayList<Student>();`
   Explanation: Creates an ArrayList used to store the project objects.
7. `    static ArrayList<Room> rooms = new ArrayList<Room>();`
   Explanation: Creates an ArrayList used to store the project objects.
8. `    static Scanner sc = new Scanner(System.in);`
   Explanation: Creates a Scanner to read input from the console.
9. ``
   Explanation: Blank line separates code sections and improves readability.
10. `    public static void main(String[] args) {`
   Explanation: Starts the application or server. Java begins execution here.
11. `        int choice;`
   Explanation: Executes this Java statement. The semicolon marks its end.
12. ``
   Explanation: Blank line separates code sections and improves readability.
13. `        do {`
   Explanation: Starts a do-while loop. The block runs at least once.
14. `            System.out.println("\n--- HOSTEL ROOM MANAGEMENT SYSTEM ---");`
   Explanation: Displays a prompt or message in the console.
15. `            System.out.println("1. Add Student");`
   Explanation: Displays a prompt or message in the console.
16. `            System.out.println("2. Add Room");`
   Explanation: Displays a prompt or message in the console.
17. `            System.out.println("3. Allocate Room");`
   Explanation: Displays a prompt or message in the console.
18. `            System.out.println("4. Display Students");`
   Explanation: Displays a prompt or message in the console.
19. `            System.out.println("5. Display Rooms");`
   Explanation: Displays a prompt or message in the console.
20. `            System.out.println("6. Exit");`
   Explanation: Displays a prompt or message in the console.
21. `            System.out.print("Enter your choice: ");`
   Explanation: Displays a prompt or message in the console.
22. ``
   Explanation: Blank line separates code sections and improves readability.
23. `            choice = readNumber();`
   Explanation: Executes this Java statement. The semicolon marks its end.
24. ``
   Explanation: Blank line separates code sections and improves readability.
25. `            switch (choice) {`
   Explanation: Selects an operation based on the value being checked.
26. `                case 1:`
   Explanation: Begins the matching switch option.
27. `                    addStudent();`
   Explanation: Executes this Java statement. The semicolon marks its end.
28. `                    break;`
   Explanation: Exits the current switch case or loop.
29. `                case 2:`
   Explanation: Begins the matching switch option.
30. `                    addRoom();`
   Explanation: Executes this Java statement. The semicolon marks its end.
31. `                    break;`
   Explanation: Exits the current switch case or loop.
32. `                case 3:`
   Explanation: Begins the matching switch option.
33. `                    allocateRoom();`
   Explanation: Executes this Java statement. The semicolon marks its end.
34. `                    break;`
   Explanation: Exits the current switch case or loop.
35. `                case 4:`
   Explanation: Begins the matching switch option.
36. `                    displayStudents();`
   Explanation: Executes this Java statement. The semicolon marks its end.
37. `                    break;`
   Explanation: Exits the current switch case or loop.
38. `                case 5:`
   Explanation: Begins the matching switch option.
39. `                    displayRooms();`
   Explanation: Executes this Java statement. The semicolon marks its end.
40. `                    break;`
   Explanation: Exits the current switch case or loop.
41. `                case 6:`
   Explanation: Begins the matching switch option.
42. `                    System.out.println("Thank you for using the system.");`
   Explanation: Displays a prompt or message in the console.
43. `                    break;`
   Explanation: Exits the current switch case or loop.
44. `                default:`
   Explanation: Runs when none of the switch cases match.
45. `                    System.out.println("Invalid choice. Enter a number from 1 to 6.");`
   Explanation: Displays a prompt or message in the console.
46. `            }`
   Explanation: Closes the current method, class, loop or conditional block.
47. `        } while (choice != 6);`
   Explanation: Executes this Java statement. The semicolon marks its end.
48. ``
   Explanation: Blank line separates code sections and improves readability.
49. `        sc.close();`
   Explanation: Executes this Java statement. The semicolon marks its end.
50. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
51. ``
   Explanation: Blank line separates code sections and improves readability.
52. `    static int readNumber() {`
   Explanation: Declares a method. Its name and parameters describe the operation it performs.
53. `        while (!sc.hasNextInt()) {`
   Explanation: Repeats the block while the condition remains true.
54. `            System.out.print("Enter a valid number: ");`
   Explanation: Displays a prompt or message in the console.
55. `            sc.next();`
   Explanation: Executes this Java statement. The semicolon marks its end.
56. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
57. `        int number = sc.nextInt();`
   Explanation: Executes this Java statement. The semicolon marks its end.
58. `        sc.nextLine();`
   Explanation: Executes this Java statement. The semicolon marks its end.
59. `        return number;`
   Explanation: Returns a value to the calling method and ends this method.
60. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
61. ``
   Explanation: Blank line separates code sections and improves readability.
62. `    static void addStudent() {`
   Explanation: Reads student form values, checks required fields and duplicate USN, then creates a Student object.
63. `        System.out.print("Enter student USN: ");`
   Explanation: Displays a prompt or message in the console.
64. `        String usn = sc.nextLine().trim();`
   Explanation: Executes this Java statement. The semicolon marks its end.
65. ``
   Explanation: Blank line separates code sections and improves readability.
66. `        if (usn.isEmpty() || findStudent(usn) != null) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
67. `            System.out.println("Invalid or duplicate USN.");`
   Explanation: Displays a prompt or message in the console.
68. `            return;`
   Explanation: Executes this Java statement. The semicolon marks its end.
69. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
70. ``
   Explanation: Blank line separates code sections and improves readability.
71. `        System.out.print("Enter student name: ");`
   Explanation: Displays a prompt or message in the console.
72. `        String name = sc.nextLine().trim();`
   Explanation: Executes this Java statement. The semicolon marks its end.
73. ``
   Explanation: Blank line separates code sections and improves readability.
74. `        System.out.print("Enter course: ");`
   Explanation: Displays a prompt or message in the console.
75. `        String course = sc.nextLine().trim();`
   Explanation: Executes this Java statement. The semicolon marks its end.
76. ``
   Explanation: Blank line separates code sections and improves readability.
77. `        if (name.isEmpty() || course.isEmpty()) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
78. `            System.out.println("Name and course cannot be empty.");`
   Explanation: Displays a prompt or message in the console.
79. `            return;`
   Explanation: Executes this Java statement. The semicolon marks its end.
80. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
81. ``
   Explanation: Blank line separates code sections and improves readability.
82. `        students.add(new Student(usn, name, course));`
   Explanation: Adds the object to the corresponding ArrayList.
83. `        System.out.println("Student added successfully.");`
   Explanation: Displays a prompt or message in the console.
84. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
85. ``
   Explanation: Blank line separates code sections and improves readability.
86. `    static void addRoom() {`
   Explanation: Reads room details, checks duplicate room number and positive capacity, then creates a Room object.
87. `        System.out.print("Enter room number: ");`
   Explanation: Displays a prompt or message in the console.
88. `        String roomNumber = sc.nextLine().trim();`
   Explanation: Executes this Java statement. The semicolon marks its end.
89. ``
   Explanation: Blank line separates code sections and improves readability.
90. `        if (roomNumber.isEmpty() || findRoom(roomNumber) != null) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
91. `            System.out.println("Invalid or duplicate room number.");`
   Explanation: Displays a prompt or message in the console.
92. `            return;`
   Explanation: Executes this Java statement. The semicolon marks its end.
93. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
94. ``
   Explanation: Blank line separates code sections and improves readability.
95. `        System.out.print("Enter room capacity: ");`
   Explanation: Displays a prompt or message in the console.
96. `        int capacity = readNumber();`
   Explanation: Executes this Java statement. The semicolon marks its end.
97. ``
   Explanation: Blank line separates code sections and improves readability.
98. `        if (capacity <= 0) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
99. `            System.out.println("Capacity must be greater than zero.");`
   Explanation: Displays a prompt or message in the console.
100. `            return;`
   Explanation: Executes this Java statement. The semicolon marks its end.
101. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
102. ``
   Explanation: Blank line separates code sections and improves readability.
103. `        rooms.add(new Room(roomNumber, capacity));`
   Explanation: Adds the object to the corresponding ArrayList.
104. `        System.out.println("Room added successfully.");`
   Explanation: Displays a prompt or message in the console.
105. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
106. ``
   Explanation: Blank line separates code sections and improves readability.
107. `    static void allocateRoom() {`
   Explanation: Coordinates room allocation: reads the student and room identifiers, checks both records and validates availability before updating them.
108. `        System.out.print("Enter student USN: ");`
   Explanation: Displays a prompt or message in the console.
109. `        String usn = sc.nextLine().trim();`
   Explanation: Executes this Java statement. The semicolon marks its end.
110. ``
   Explanation: Blank line separates code sections and improves readability.
111. `        System.out.print("Enter room number: ");`
   Explanation: Displays a prompt or message in the console.
112. `        String roomNumber = sc.nextLine().trim();`
   Explanation: Executes this Java statement. The semicolon marks its end.
113. ``
   Explanation: Blank line separates code sections and improves readability.
114. `        Student student = findStudent(usn);`
   Explanation: Executes this Java statement. The semicolon marks its end.
115. `        Room room = findRoom(roomNumber);`
   Explanation: Executes this Java statement. The semicolon marks its end.
116. ``
   Explanation: Blank line separates code sections and improves readability.
117. `        if (student == null) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
118. `            System.out.println("Student not found.");`
   Explanation: Displays a prompt or message in the console.
119. `        } else if (room == null) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
120. `            System.out.println("Room not found.");`
   Explanation: Displays a prompt or message in the console.
121. `        } else if (!student.getRoomNumber().isEmpty()) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
122. `            System.out.println("This student already has a room.");`
   Explanation: Displays a prompt or message in the console.
123. `        } else if (!room.isAvailable()) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
124. `            System.out.println("This room is full.");`
   Explanation: Displays a prompt or message in the console.
125. `        } else {`
   Explanation: Runs this block when the previous if condition was false.
126. `            room.allocateRoom();`
   Explanation: Executes this Java statement. The semicolon marks its end.
127. `            student.setRoomNumber(room.getRoomNumber());`
   Explanation: Executes this Java statement. The semicolon marks its end.
128. `            System.out.println("Room allocated successfully.");`
   Explanation: Displays a prompt or message in the console.
129. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
130. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
131. ``
   Explanation: Blank line separates code sections and improves readability.
132. `    static Student findStudent(String usn) {`
   Explanation: Searches the students ArrayList and returns a matching Student object.
133. `        for (Student student : students) {`
   Explanation: Repeats the block for each item in the collection or each loop step.
134. `            if (student.getUsn().equalsIgnoreCase(usn)) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
135. `                return student;`
   Explanation: Returns a value to the calling method and ends this method.
136. `            }`
   Explanation: Closes the current method, class, loop or conditional block.
137. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
138. `        return null;`
   Explanation: Returns a value to the calling method and ends this method.
139. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
140. ``
   Explanation: Blank line separates code sections and improves readability.
141. `    static Room findRoom(String roomNumber) {`
   Explanation: Searches the rooms ArrayList and returns a matching Room object.
142. `        for (Room room : rooms) {`
   Explanation: Repeats the block for each item in the collection or each loop step.
143. `            if (room.getRoomNumber().equalsIgnoreCase(roomNumber)) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
144. `                return room;`
   Explanation: Returns a value to the calling method and ends this method.
145. `            }`
   Explanation: Closes the current method, class, loop or conditional block.
146. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
147. `        return null;`
   Explanation: Returns a value to the calling method and ends this method.
148. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
149. ``
   Explanation: Blank line separates code sections and improves readability.
150. `    static void displayStudents() {`
   Explanation: Declares a method. Its name and parameters describe the operation it performs.
151. `        System.out.println("\nUSN\tName\tCourse\tRoom Number");`
   Explanation: Displays a prompt or message in the console.
152. `        for (Student student : students) {`
   Explanation: Repeats the block for each item in the collection or each loop step.
153. `            student.display();`
   Explanation: Executes this Java statement. The semicolon marks its end.
154. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
155. `        if (students.isEmpty()) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
156. `            System.out.println("No students added.");`
   Explanation: Displays a prompt or message in the console.
157. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
158. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
159. ``
   Explanation: Blank line separates code sections and improves readability.
160. `    static void displayRooms() {`
   Explanation: Declares a method. Its name and parameters describe the operation it performs.
161. `        System.out.println("\nRoom\tCapacity\tOccupied\tAvailable");`
   Explanation: Displays a prompt or message in the console.
162. `        for (Room room : rooms) {`
   Explanation: Repeats the block for each item in the collection or each loop step.
163. `            room.display();`
   Explanation: Executes this Java statement. The semicolon marks its end.
164. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
165. `        if (rooms.isEmpty()) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
166. `            System.out.println("No rooms added.");`
   Explanation: Displays a prompt or message in the console.
167. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
168. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
169. `}`
   Explanation: Closes the current method, class, loop or conditional block.

## HostelServer.java

Source file: `src/HostelServer.java`

1. `import com.sun.net.httpserver.HttpExchange;`
   Explanation: Imports a Java class used by this source file.
2. `import com.sun.net.httpserver.HttpServer;`
   Explanation: Imports a Java class used by this source file.
3. `import java.io.IOException;`
   Explanation: Imports a Java class used by this source file.
4. `import java.net.InetSocketAddress;`
   Explanation: Imports a Java class used by this source file.
5. `import java.net.URLDecoder;`
   Explanation: Imports a Java class used by this source file.
6. `import java.nio.charset.StandardCharsets;`
   Explanation: Imports a Java class used by this source file.
7. `import java.nio.file.Files;`
   Explanation: Imports a Java class used by this source file.
8. `import java.nio.file.Path;`
   Explanation: Imports a Java class used by this source file.
9. `import java.util.ArrayList;`
   Explanation: Imports a Java class used by this source file.
10. `import java.util.HashMap;`
   Explanation: Imports a Java class used by this source file.
11. `import java.util.Map;`
   Explanation: Imports a Java class used by this source file.
12. ``
   Explanation: Blank line separates code sections and improves readability.
13. `public class HostelServer {`
   Explanation: Declares a public Java class. The filename matches this class name.
14. `    private static final ArrayList<Student> students = new ArrayList<Student>();`
   Explanation: Declares a class-level constant that cannot be reassigned.
15. `    private static final ArrayList<Room> rooms = new ArrayList<Room>();`
   Explanation: Declares a class-level constant that cannot be reassigned.
16. ``
   Explanation: Blank line separates code sections and improves readability.
17. `    public static void main(String[] args) throws IOException {`
   Explanation: Starts the application or server. Java begins execution here.
18. `        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 8080), 0);`
   Explanation: Executes this Java statement. The semicolon marks its end.
19. `        server.createContext("/", HostelServer::handleRequest);`
   Explanation: Executes this Java statement. The semicolon marks its end.
20. `        server.start();`
   Explanation: Executes this Java statement. The semicolon marks its end.
21. `        System.out.println("Hostel Management System is running.");`
   Explanation: Displays a prompt or message in the console.
22. `        System.out.println("Open http://localhost:8080 in your browser.");`
   Explanation: Displays a prompt or message in the console.
23. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
24. ``
   Explanation: Blank line separates code sections and improves readability.
25. `    private static void handleRequest(HttpExchange exchange) throws IOException {`
   Explanation: Checks the browser URL and HTTP method, then calls the matching operation.
26. `        String path = exchange.getRequestURI().getPath();`
   Explanation: Executes this Java statement. The semicolon marks its end.
27. `        String method = exchange.getRequestMethod();`
   Explanation: Executes this Java statement. The semicolon marks its end.
28. ``
   Explanation: Blank line separates code sections and improves readability.
29. `        try {`
   Explanation: Starts a block in which an operation may throw an exception.
30. `            if (path.equals("/") || path.equals("/index.html")) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
31. `                sendFile(exchange, "web/index.html", "text/html");`
   Explanation: Executes this Java statement. The semicolon marks its end.
32. `            } else if (path.equals("/css/style.css")) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
33. `                sendFile(exchange, "web/css/style.css", "text/css");`
   Explanation: Executes this Java statement. The semicolon marks its end.
34. `            } else if (path.equals("/js/app.js")) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
35. `                sendFile(exchange, "web/js/app.js", "application/javascript");`
   Explanation: Executes this Java statement. The semicolon marks its end.
36. `            } else if (path.equals("/api/students") && method.equals("GET")) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
37. `                sendJson(exchange, studentsJson());`
   Explanation: Executes this Java statement. The semicolon marks its end.
38. `            } else if (path.equals("/api/rooms") && method.equals("GET")) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
39. `                sendJson(exchange, roomsJson());`
   Explanation: Executes this Java statement. The semicolon marks its end.
40. `            } else if (path.equals("/api/dashboard") && method.equals("GET")) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
41. `                sendJson(exchange, dashboardJson());`
   Explanation: Executes this Java statement. The semicolon marks its end.
42. `            } else if (path.equals("/api/students") && method.equals("POST")) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
43. `                addStudent(exchange);`
   Explanation: Executes this Java statement. The semicolon marks its end.
44. `            } else if (path.equals("/api/rooms") && method.equals("POST")) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
45. `                addRoom(exchange);`
   Explanation: Executes this Java statement. The semicolon marks its end.
46. `            } else if (path.startsWith("/api/students/")) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
47. `                studentAction(exchange, path.substring("/api/students/".length()), method);`
   Explanation: Executes this Java statement. The semicolon marks its end.
48. `            } else {`
   Explanation: Runs this block when the previous if condition was false.
49. `                sendError(exchange, 404, "Page not found");`
   Explanation: Executes this Java statement. The semicolon marks its end.
50. `            }`
   Explanation: Closes the current method, class, loop or conditional block.
51. `        } catch (Exception error) {`
   Explanation: Opens a code block for a method or control statement.
52. `            sendError(exchange, 400, "Please check the entered details");`
   Explanation: Executes this Java statement. The semicolon marks its end.
53. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
54. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
55. ``
   Explanation: Blank line separates code sections and improves readability.
56. `    private static void addStudent(HttpExchange exchange) throws IOException {`
   Explanation: Reads student form values, checks required fields and duplicate USN, then creates a Student object.
57. `        Map<String, String> form = readForm(exchange);`
   Explanation: Executes this Java statement. The semicolon marks its end.
58. `        String usn = value(form, "usn");`
   Explanation: Executes this Java statement. The semicolon marks its end.
59. `        String name = value(form, "name");`
   Explanation: Executes this Java statement. The semicolon marks its end.
60. `        if (usn.isEmpty() || name.isEmpty() || findStudent(usn) != null) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
61. `            sendError(exchange, 400, "Enter a name and a unique USN");`
   Explanation: Executes this Java statement. The semicolon marks its end.
62. `            return;`
   Explanation: Executes this Java statement. The semicolon marks its end.
63. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
64. `        Student student = new Student(usn, name, value(form, "course"),`
   Explanation: Creates a new object by calling its constructor.
65. `                value(form, "phone"), feeValue(value(form, "fee")));`
   Explanation: Executes this Java statement. The semicolon marks its end.
66. `        students.add(student);`
   Explanation: Adds the object to the corresponding ArrayList.
67. `        String room = value(form, "room");`
   Explanation: Executes this Java statement. The semicolon marks its end.
68. `        if (!room.isEmpty() && !allocate(student, room)) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
69. `            students.remove(student);`
   Explanation: Executes this Java statement. The semicolon marks its end.
70. `            sendError(exchange, 400, "That room is not available");`
   Explanation: Executes this Java statement. The semicolon marks its end.
71. `            return;`
   Explanation: Executes this Java statement. The semicolon marks its end.
72. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
73. `        sendJson(exchange, "{\"message\":\"Student registered\"}");`
   Explanation: Executes this Java statement. The semicolon marks its end.
74. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
75. ``
   Explanation: Blank line separates code sections and improves readability.
76. `    private static void addRoom(HttpExchange exchange) throws IOException {`
   Explanation: Reads room details, checks duplicate room number and positive capacity, then creates a Room object.
77. `        Map<String, String> form = readForm(exchange);`
   Explanation: Executes this Java statement. The semicolon marks its end.
78. `        String number = value(form, "roomNumber");`
   Explanation: Executes this Java statement. The semicolon marks its end.
79. `        int capacity = Integer.parseInt(value(form, "capacity"));`
   Explanation: Executes this Java statement. The semicolon marks its end.
80. `        if (number.isEmpty() || capacity < 1 || findRoom(number) != null) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
81. `            sendError(exchange, 400, "Enter a unique room number and a capacity above zero");`
   Explanation: Executes this Java statement. The semicolon marks its end.
82. `            return;`
   Explanation: Executes this Java statement. The semicolon marks its end.
83. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
84. `        rooms.add(new Room(number, value(form, "type"), capacity));`
   Explanation: Adds the object to the corresponding ArrayList.
85. `        sendJson(exchange, "{\"message\":\"Room added\"}");`
   Explanation: Executes this Java statement. The semicolon marks its end.
86. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
87. ``
   Explanation: Blank line separates code sections and improves readability.
88. `    private static void studentAction(HttpExchange exchange, String action, String method)`
   Explanation: This line contributes to the current operation in the method.
89. `            throws IOException {`
   Explanation: Opens a code block for a method or control statement.
90. `        String[] parts = action.split("/");`
   Explanation: Executes this Java statement. The semicolon marks its end.
91. `        Student student = findStudent(decode(parts[0]));`
   Explanation: Executes this Java statement. The semicolon marks its end.
92. `        if (student == null) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
93. `            sendError(exchange, 404, "Student not found");`
   Explanation: Executes this Java statement. The semicolon marks its end.
94. `            return;`
   Explanation: Executes this Java statement. The semicolon marks its end.
95. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
96. ``
   Explanation: Blank line separates code sections and improves readability.
97. `        if (parts.length == 1 && method.equals("PUT")) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
98. `            Map<String, String> form = readForm(exchange);`
   Explanation: Executes this Java statement. The semicolon marks its end.
99. `            if (!value(form, "name").isEmpty()) student.setName(value(form, "name"));`
   Explanation: Checks a condition. The block runs only when the condition is true.
100. `            student.setCourse(value(form, "course"));`
   Explanation: Executes this Java statement. The semicolon marks its end.
101. `            student.setPhone(value(form, "phone"));`
   Explanation: Executes this Java statement. The semicolon marks its end.
102. `            student.setFee(feeValue(value(form, "fee")));`
   Explanation: Executes this Java statement. The semicolon marks its end.
103. `            sendJson(exchange, "{\"message\":\"Student updated\"}");`
   Explanation: Executes this Java statement. The semicolon marks its end.
104. `        } else if (parts.length == 1 && method.equals("DELETE")) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
105. `            removeRoomSeat(student);`
   Explanation: Executes this Java statement. The semicolon marks its end.
106. `            students.remove(student);`
   Explanation: Executes this Java statement. The semicolon marks its end.
107. `            sendJson(exchange, "{\"message\":\"Student deleted\"}");`
   Explanation: Executes this Java statement. The semicolon marks its end.
108. `        } else if (parts.length == 2 && parts[1].equals("vacate")) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
109. `            removeRoomSeat(student);`
   Explanation: Executes this Java statement. The semicolon marks its end.
110. `            sendJson(exchange, "{\"message\":\"Room vacated\"}");`
   Explanation: Executes this Java statement. The semicolon marks its end.
111. `        } else if (parts.length == 2 && parts[1].equals("allocate")) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
112. `            Map<String, String> form = readForm(exchange);`
   Explanation: Executes this Java statement. The semicolon marks its end.
113. `            if (!allocate(student, value(form, "room"))) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
114. `                sendError(exchange, 400, "Student or room is not available");`
   Explanation: Executes this Java statement. The semicolon marks its end.
115. `                return;`
   Explanation: Executes this Java statement. The semicolon marks its end.
116. `            }`
   Explanation: Closes the current method, class, loop or conditional block.
117. `            sendJson(exchange, "{\"message\":\"Room allocated\"}");`
   Explanation: Executes this Java statement. The semicolon marks its end.
118. `        } else {`
   Explanation: Runs this block when the previous if condition was false.
119. `            sendError(exchange, 404, "Action not found");`
   Explanation: Executes this Java statement. The semicolon marks its end.
120. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
121. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
122. ``
   Explanation: Blank line separates code sections and improves readability.
123. `    private static boolean allocate(Student student, String roomNumber) {`
   Explanation: Checks the student and room, then assigns one free bed.
124. `        if (student == null || !student.getRoomNumber().isEmpty()) return false;`
   Explanation: Checks a condition. The block runs only when the condition is true.
125. `        Room room = findRoom(roomNumber);`
   Explanation: Executes this Java statement. The semicolon marks its end.
126. `        if (room == null || !room.isAvailable()) return false;`
   Explanation: Checks a condition. The block runs only when the condition is true.
127. `        room.allocateRoom();`
   Explanation: Executes this Java statement. The semicolon marks its end.
128. `        student.setRoomNumber(room.getRoomNumber());`
   Explanation: Executes this Java statement. The semicolon marks its end.
129. `        return true;`
   Explanation: Returns a value to the calling method and ends this method.
130. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
131. ``
   Explanation: Blank line separates code sections and improves readability.
132. `    private static void removeRoomSeat(Student student) {`
   Explanation: Decreases room occupancy and clears the student room value.
133. `        if (student.getRoomNumber().isEmpty()) return;`
   Explanation: Checks a condition. The block runs only when the condition is true.
134. `        Room room = findRoom(student.getRoomNumber());`
   Explanation: Executes this Java statement. The semicolon marks its end.
135. `        if (room != null) room.vacateRoom();`
   Explanation: Checks a condition. The block runs only when the condition is true.
136. `        student.setRoomNumber("");`
   Explanation: Executes this Java statement. The semicolon marks its end.
137. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
138. ``
   Explanation: Blank line separates code sections and improves readability.
139. `    private static Student findStudent(String usn) {`
   Explanation: Searches the students ArrayList and returns a matching Student object.
140. `        for (Student student : students) {`
   Explanation: Repeats the block for each item in the collection or each loop step.
141. `            if (student.getUsn().equalsIgnoreCase(usn)) return student;`
   Explanation: Checks a condition. The block runs only when the condition is true.
142. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
143. `        return null;`
   Explanation: Returns a value to the calling method and ends this method.
144. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
145. ``
   Explanation: Blank line separates code sections and improves readability.
146. `    private static Room findRoom(String number) {`
   Explanation: Searches the rooms ArrayList and returns a matching Room object.
147. `        for (Room room : rooms) {`
   Explanation: Repeats the block for each item in the collection or each loop step.
148. `            if (room.getRoomNumber().equalsIgnoreCase(number)) return room;`
   Explanation: Checks a condition. The block runs only when the condition is true.
149. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
150. `        return null;`
   Explanation: Returns a value to the calling method and ends this method.
151. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
152. ``
   Explanation: Blank line separates code sections and improves readability.
153. `    private static String studentsJson() {`
   Explanation: Builds JSON text containing the student records for the browser.
154. `        StringBuilder json = new StringBuilder("[");`
   Explanation: Executes this Java statement. The semicolon marks its end.
155. `        for (int i = 0; i < students.size(); i++) {`
   Explanation: Repeats the block for each item in the collection or each loop step.
156. `            Student s = students.get(i);`
   Explanation: Executes this Java statement. The semicolon marks its end.
157. `            if (i > 0) json.append(',');`
   Explanation: Checks a condition. The block runs only when the condition is true.
158. `            json.append("{\"usn\":\"").append(escape(s.getUsn()))`
   Explanation: This line contributes to the current operation in the method.
159. `                .append("\",\"name\":\"").append(escape(s.getName()))`
   Explanation: This line contributes to the current operation in the method.
160. `                .append("\",\"course\":\"").append(escape(s.getCourse()))`
   Explanation: This line contributes to the current operation in the method.
161. `                .append("\",\"phone\":\"").append(escape(s.getPhone()))`
   Explanation: This line contributes to the current operation in the method.
162. `                .append("\",\"room\":\"").append(escape(s.getRoomNumber()))`
   Explanation: This line contributes to the current operation in the method.
163. `                .append("\",\"fee\":\"").append(escape(s.getFee())).append("\"}");`
   Explanation: Executes this Java statement. The semicolon marks its end.
164. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
165. `        return json.append(']').toString();`
   Explanation: Returns a value to the calling method and ends this method.
166. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
167. ``
   Explanation: Blank line separates code sections and improves readability.
168. `    private static String roomsJson() {`
   Explanation: Builds JSON text containing the room records for the browser.
169. `        StringBuilder json = new StringBuilder("[");`
   Explanation: Executes this Java statement. The semicolon marks its end.
170. `        for (int i = 0; i < rooms.size(); i++) {`
   Explanation: Repeats the block for each item in the collection or each loop step.
171. `            Room r = rooms.get(i);`
   Explanation: Executes this Java statement. The semicolon marks its end.
172. `            if (i > 0) json.append(',');`
   Explanation: Checks a condition. The block runs only when the condition is true.
173. `            json.append("{\"roomNumber\":\"").append(escape(r.getRoomNumber()))`
   Explanation: This line contributes to the current operation in the method.
174. `                .append("\",\"type\":\"").append(escape(r.getType()))`
   Explanation: This line contributes to the current operation in the method.
175. `                .append("\",\"capacity\":").append(r.getCapacity())`
   Explanation: This line contributes to the current operation in the method.
176. `                .append(",\"occupied\":").append(r.getOccupied())`
   Explanation: This line contributes to the current operation in the method.
177. `                .append(",\"available\":").append(r.getAvailable()).append('}');`
   Explanation: Executes this Java statement. The semicolon marks its end.
178. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
179. `        return json.append(']').toString();`
   Explanation: Returns a value to the calling method and ends this method.
180. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
181. ``
   Explanation: Blank line separates code sections and improves readability.
182. `    private static String dashboardJson() {`
   Explanation: Calculates dashboard totals and returns them as JSON.
183. `        int occupied = 0;`
   Explanation: Executes this Java statement. The semicolon marks its end.
184. `        int vacant = 0;`
   Explanation: Executes this Java statement. The semicolon marks its end.
185. `        int pending = 0;`
   Explanation: Executes this Java statement. The semicolon marks its end.
186. `        for (Room room : rooms) {`
   Explanation: Repeats the block for each item in the collection or each loop step.
187. `            occupied += room.getOccupied();`
   Explanation: Executes this Java statement. The semicolon marks its end.
188. `            vacant += room.getAvailable();`
   Explanation: Executes this Java statement. The semicolon marks its end.
189. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
190. `        for (Student student : students) {`
   Explanation: Repeats the block for each item in the collection or each loop step.
191. `            if (student.getFee().equals("Pending")) pending++;`
   Explanation: Checks a condition. The block runs only when the condition is true.
192. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
193. `        return "{\"students\":" + students.size() + ",\"rooms\":" + rooms.size()`
   Explanation: Returns a value to the calling method and ends this method.
194. `                + ",\"occupied\":" + occupied + ",\"vacant\":" + vacant`
   Explanation: This line contributes to the current operation in the method.
195. `                + ",\"pendingFees\":" + pending + "}";`
   Explanation: Executes this Java statement. The semicolon marks its end.
196. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
197. ``
   Explanation: Blank line separates code sections and improves readability.
198. `    private static Map<String, String> readForm(HttpExchange exchange) throws IOException {`
   Explanation: Reads submitted form data and stores its values in a Map.
199. `        String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);`
   Explanation: Gets the data submitted by the browser.
200. `        Map<String, String> values = new HashMap<String, String>();`
   Explanation: Executes this Java statement. The semicolon marks its end.
201. `        for (String pair : body.split("&")) {`
   Explanation: Repeats the block for each item in the collection or each loop step.
202. `            String[] item = pair.split("=", 2);`
   Explanation: Executes this Java statement. The semicolon marks its end.
203. `            if (item.length == 2) values.put(decode(item[0]), decode(item[1]));`
   Explanation: Checks a condition. The block runs only when the condition is true.
204. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
205. `        return values;`
   Explanation: Returns a value to the calling method and ends this method.
206. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
207. ``
   Explanation: Blank line separates code sections and improves readability.
208. `    private static String value(Map<String, String> form, String key) {`
   Explanation: Returns a form value after removing surrounding spaces.
209. `        return form.getOrDefault(key, "").trim();`
   Explanation: Returns a value to the calling method and ends this method.
210. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
211. ``
   Explanation: Blank line separates code sections and improves readability.
212. `    private static String feeValue(String fee) {`
   Explanation: Returns the supported fee status value.
213. `        return fee.equals("Paid") ? "Paid" : "Pending";`
   Explanation: Returns a value to the calling method and ends this method.
214. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
215. ``
   Explanation: Blank line separates code sections and improves readability.
216. `    private static String decode(String value) {`
   Explanation: Converts URL-encoded form text into normal text.
217. `        return URLDecoder.decode(value, StandardCharsets.UTF_8);`
   Explanation: Returns a value to the calling method and ends this method.
218. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
219. ``
   Explanation: Blank line separates code sections and improves readability.
220. `    private static String escape(String value) {`
   Explanation: Escapes special characters before adding text to JSON.
221. `        return value.replace("\\", "\\\\").replace("\"", "\\\"")`
   Explanation: Returns a value to the calling method and ends this method.
222. `                .replace("\n", "\\n").replace("\r", "\\r");`
   Explanation: Executes this Java statement. The semicolon marks its end.
223. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
224. ``
   Explanation: Blank line separates code sections and improves readability.
225. `    private static void sendFile(HttpExchange exchange, String file, String type)`
   Explanation: This line contributes to the current operation in the method.
226. `            throws IOException {`
   Explanation: Opens a code block for a method or control statement.
227. `        byte[] data = Files.readAllBytes(Path.of(file));`
   Explanation: Executes this Java statement. The semicolon marks its end.
228. `        exchange.getResponseHeaders().set("Content-Type", type + "; charset=UTF-8");`
   Explanation: Executes this Java statement. The semicolon marks its end.
229. `        exchange.sendResponseHeaders(200, data.length);`
   Explanation: Sends the HTTP response status and content length to the browser.
230. `        exchange.getResponseBody().write(data);`
   Explanation: Gets the output stream used to send the response body.
231. `        exchange.close();`
   Explanation: Executes this Java statement. The semicolon marks its end.
232. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
233. ``
   Explanation: Blank line separates code sections and improves readability.
234. `    private static void sendJson(HttpExchange exchange, String json) throws IOException {`
   Explanation: Sends JSON data to the browser.
235. `        byte[] data = json.getBytes(StandardCharsets.UTF_8);`
   Explanation: Executes this Java statement. The semicolon marks its end.
236. `        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");`
   Explanation: Executes this Java statement. The semicolon marks its end.
237. `        exchange.sendResponseHeaders(200, data.length);`
   Explanation: Sends the HTTP response status and content length to the browser.
238. `        exchange.getResponseBody().write(data);`
   Explanation: Gets the output stream used to send the response body.
239. `        exchange.close();`
   Explanation: Executes this Java statement. The semicolon marks its end.
240. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
241. ``
   Explanation: Blank line separates code sections and improves readability.
242. `    private static void sendError(HttpExchange exchange, int status, String message)`
   Explanation: This line contributes to the current operation in the method.
243. `            throws IOException {`
   Explanation: Opens a code block for a method or control statement.
244. `        byte[] data = ("{\"error\":\"" + escape(message) + "\"}")`
   Explanation: This line contributes to the current operation in the method.
245. `                .getBytes(StandardCharsets.UTF_8);`
   Explanation: Executes this Java statement. The semicolon marks its end.
246. `        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");`
   Explanation: Executes this Java statement. The semicolon marks its end.
247. `        exchange.sendResponseHeaders(status, data.length);`
   Explanation: Sends the HTTP response status and content length to the browser.
248. `        exchange.getResponseBody().write(data);`
   Explanation: Gets the output stream used to send the response body.
249. `        exchange.close();`
   Explanation: Executes this Java statement. The semicolon marks its end.
250. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
251. `}`
   Explanation: Closes the current method, class, loop or conditional block.
