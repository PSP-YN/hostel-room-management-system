# Full Line-by-Line Code Explanation — Java and Web UI

This guide explains every line in the four Java source files and the three browser files (HTML, CSS and JavaScript). The separate web explanation gives the overall architecture and request flow.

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
46. `            } else if (path.startsWith("/api/rooms/") && method.equals("DELETE")) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
47. `                deleteRoom(exchange, path.substring("/api/rooms/".length()));`
   Explanation: Executes this Java statement. The semicolon marks its end.
48. `            } else if (path.startsWith("/api/students/")) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
49. `                studentAction(exchange, path.substring("/api/students/".length()), method);`
   Explanation: Executes this Java statement. The semicolon marks its end.
50. `            } else {`
   Explanation: Runs this block when the previous if condition was false.
51. `                sendError(exchange, 404, "Page not found");`
   Explanation: Executes this Java statement. The semicolon marks its end.
52. `            }`
   Explanation: Closes the current method, class, loop or conditional block.
53. `        } catch (Exception error) {`
   Explanation: Opens a code block for a method or control statement.
54. `            sendError(exchange, 400, "Please check the entered details");`
   Explanation: Executes this Java statement. The semicolon marks its end.
55. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
56. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
57. ``
   Explanation: Blank line separates code sections and improves readability.
58. `    private static void addStudent(HttpExchange exchange) throws IOException {`
   Explanation: Reads student form values, checks required fields and duplicate USN, then creates a Student object.
59. `        Map<String, String> form = readForm(exchange);`
   Explanation: Executes this Java statement. The semicolon marks its end.
60. `        String usn = value(form, "usn");`
   Explanation: Executes this Java statement. The semicolon marks its end.
61. `        String name = value(form, "name");`
   Explanation: Executes this Java statement. The semicolon marks its end.
62. `        if (usn.isEmpty() || name.isEmpty() || findStudent(usn) != null) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
63. `            sendError(exchange, 400, "Enter a name and a unique USN");`
   Explanation: Executes this Java statement. The semicolon marks its end.
64. `            return;`
   Explanation: Executes this Java statement. The semicolon marks its end.
65. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
66. `        Student student = new Student(usn, name, value(form, "course"),`
   Explanation: Creates a new object by calling its constructor.
67. `                value(form, "phone"), feeValue(value(form, "fee")));`
   Explanation: Executes this Java statement. The semicolon marks its end.
68. `        students.add(student);`
   Explanation: Adds the object to the corresponding ArrayList.
69. `        String room = value(form, "room");`
   Explanation: Executes this Java statement. The semicolon marks its end.
70. `        if (!room.isEmpty() && !allocate(student, room)) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
71. `            students.remove(student);`
   Explanation: Executes this Java statement. The semicolon marks its end.
72. `            sendError(exchange, 400, "That room is not available");`
   Explanation: Executes this Java statement. The semicolon marks its end.
73. `            return;`
   Explanation: Executes this Java statement. The semicolon marks its end.
74. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
75. `        sendJson(exchange, "{\"message\":\"Student registered\"}");`
   Explanation: Executes this Java statement. The semicolon marks its end.
76. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
77. ``
   Explanation: Blank line separates code sections and improves readability.
78. `    private static void addRoom(HttpExchange exchange) throws IOException {`
   Explanation: Reads room details, checks duplicate room number and positive capacity, then creates a Room object.
79. `        Map<String, String> form = readForm(exchange);`
   Explanation: Executes this Java statement. The semicolon marks its end.
80. `        String number = value(form, "roomNumber");`
   Explanation: Executes this Java statement. The semicolon marks its end.
81. `        int capacity = Integer.parseInt(value(form, "capacity"));`
   Explanation: Executes this Java statement. The semicolon marks its end.
82. `        if (number.isEmpty() || capacity < 1 || findRoom(number) != null) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
83. `            sendError(exchange, 400, "Enter a unique room number and a capacity above zero");`
   Explanation: Executes this Java statement. The semicolon marks its end.
84. `            return;`
   Explanation: Executes this Java statement. The semicolon marks its end.
85. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
86. `        rooms.add(new Room(number, value(form, "type"), capacity));`
   Explanation: Adds the object to the corresponding ArrayList.
87. `        sendJson(exchange, "{\"message\":\"Room added\"}");`
   Explanation: Executes this Java statement. The semicolon marks its end.
88. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
89. ``
   Explanation: Blank line separates code sections and improves readability.
90. `    private static void deleteRoom(HttpExchange exchange, String roomNumber) throws IOException {`
   Explanation: Finds a room and removes it only when it has no occupied beds and no student refers to it.
91. `        Room room = findRoom(decode(roomNumber));`
   Explanation: Executes this Java statement. The semicolon marks its end.
92. `        if (room == null) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
93. `            sendError(exchange, 404, "Room not found");`
   Explanation: Executes this Java statement. The semicolon marks its end.
94. `            return;`
   Explanation: Executes this Java statement. The semicolon marks its end.
95. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
96. `        if (room.getOccupied() > 0) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
97. `            sendError(exchange, 400, "Vacate all students from this room before deleting it");`
   Explanation: Executes this Java statement. The semicolon marks its end.
98. `            return;`
   Explanation: Executes this Java statement. The semicolon marks its end.
99. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
100. `        for (Student student : students) {`
   Explanation: Repeats the block for each item in the collection or each loop step.
101. `            if (student.getRoomNumber().equalsIgnoreCase(room.getRoomNumber())) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
102. `                sendError(exchange, 400, "This room is still assigned to a student");`
   Explanation: Executes this Java statement. The semicolon marks its end.
103. `                return;`
   Explanation: Executes this Java statement. The semicolon marks its end.
104. `            }`
   Explanation: Closes the current method, class, loop or conditional block.
105. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
106. `        rooms.remove(room);`
   Explanation: Executes this Java statement. The semicolon marks its end.
107. `        sendJson(exchange, "{\"message\":\"Room deleted\"}");`
   Explanation: Executes this Java statement. The semicolon marks its end.
108. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
109. ``
   Explanation: Blank line separates code sections and improves readability.
110. `    private static void studentAction(HttpExchange exchange, String action, String method)`
   Explanation: This line contributes to the current operation in the method.
111. `            throws IOException {`
   Explanation: Opens a code block for a method or control statement.
112. `        String[] parts = action.split("/");`
   Explanation: Executes this Java statement. The semicolon marks its end.
113. `        Student student = findStudent(decode(parts[0]));`
   Explanation: Executes this Java statement. The semicolon marks its end.
114. `        if (student == null) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
115. `            sendError(exchange, 404, "Student not found");`
   Explanation: Executes this Java statement. The semicolon marks its end.
116. `            return;`
   Explanation: Executes this Java statement. The semicolon marks its end.
117. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
118. ``
   Explanation: Blank line separates code sections and improves readability.
119. `        if (parts.length == 1 && method.equals("PUT")) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
120. `            Map<String, String> form = readForm(exchange);`
   Explanation: Executes this Java statement. The semicolon marks its end.
121. `            if (!value(form, "name").isEmpty()) student.setName(value(form, "name"));`
   Explanation: Checks a condition. The block runs only when the condition is true.
122. `            student.setCourse(value(form, "course"));`
   Explanation: Executes this Java statement. The semicolon marks its end.
123. `            student.setPhone(value(form, "phone"));`
   Explanation: Executes this Java statement. The semicolon marks its end.
124. `            student.setFee(feeValue(value(form, "fee")));`
   Explanation: Executes this Java statement. The semicolon marks its end.
125. `            sendJson(exchange, "{\"message\":\"Student updated\"}");`
   Explanation: Executes this Java statement. The semicolon marks its end.
126. `        } else if (parts.length == 1 && method.equals("DELETE")) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
127. `            removeRoomSeat(student);`
   Explanation: Executes this Java statement. The semicolon marks its end.
128. `            students.remove(student);`
   Explanation: Executes this Java statement. The semicolon marks its end.
129. `            sendJson(exchange, "{\"message\":\"Student deleted\"}");`
   Explanation: Executes this Java statement. The semicolon marks its end.
130. `        } else if (parts.length == 2 && parts[1].equals("vacate")) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
131. `            removeRoomSeat(student);`
   Explanation: Executes this Java statement. The semicolon marks its end.
132. `            sendJson(exchange, "{\"message\":\"Room vacated\"}");`
   Explanation: Executes this Java statement. The semicolon marks its end.
133. `        } else if (parts.length == 2 && parts[1].equals("allocate")) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
134. `            Map<String, String> form = readForm(exchange);`
   Explanation: Executes this Java statement. The semicolon marks its end.
135. `            if (!allocate(student, value(form, "room"))) {`
   Explanation: Checks a condition. The block runs only when the condition is true.
136. `                sendError(exchange, 400, "Student or room is not available");`
   Explanation: Executes this Java statement. The semicolon marks its end.
137. `                return;`
   Explanation: Executes this Java statement. The semicolon marks its end.
138. `            }`
   Explanation: Closes the current method, class, loop or conditional block.
139. `            sendJson(exchange, "{\"message\":\"Room allocated\"}");`
   Explanation: Executes this Java statement. The semicolon marks its end.
140. `        } else {`
   Explanation: Runs this block when the previous if condition was false.
141. `            sendError(exchange, 404, "Action not found");`
   Explanation: Executes this Java statement. The semicolon marks its end.
142. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
143. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
144. ``
   Explanation: Blank line separates code sections and improves readability.
145. `    private static boolean allocate(Student student, String roomNumber) {`
   Explanation: Checks the student and room, then assigns one free bed.
146. `        if (student == null || !student.getRoomNumber().isEmpty()) return false;`
   Explanation: Checks a condition. The block runs only when the condition is true.
147. `        Room room = findRoom(roomNumber);`
   Explanation: Executes this Java statement. The semicolon marks its end.
148. `        if (room == null || !room.isAvailable()) return false;`
   Explanation: Checks a condition. The block runs only when the condition is true.
149. `        room.allocateRoom();`
   Explanation: Executes this Java statement. The semicolon marks its end.
150. `        student.setRoomNumber(room.getRoomNumber());`
   Explanation: Executes this Java statement. The semicolon marks its end.
151. `        return true;`
   Explanation: Returns a value to the calling method and ends this method.
152. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
153. ``
   Explanation: Blank line separates code sections and improves readability.
154. `    private static void removeRoomSeat(Student student) {`
   Explanation: Decreases room occupancy and clears the student room value.
155. `        if (student.getRoomNumber().isEmpty()) return;`
   Explanation: Checks a condition. The block runs only when the condition is true.
156. `        Room room = findRoom(student.getRoomNumber());`
   Explanation: Executes this Java statement. The semicolon marks its end.
157. `        if (room != null) room.vacateRoom();`
   Explanation: Checks a condition. The block runs only when the condition is true.
158. `        student.setRoomNumber("");`
   Explanation: Executes this Java statement. The semicolon marks its end.
159. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
160. ``
   Explanation: Blank line separates code sections and improves readability.
161. `    private static Student findStudent(String usn) {`
   Explanation: Searches the students ArrayList and returns a matching Student object.
162. `        for (Student student : students) {`
   Explanation: Repeats the block for each item in the collection or each loop step.
163. `            if (student.getUsn().equalsIgnoreCase(usn)) return student;`
   Explanation: Checks a condition. The block runs only when the condition is true.
164. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
165. `        return null;`
   Explanation: Returns a value to the calling method and ends this method.
166. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
167. ``
   Explanation: Blank line separates code sections and improves readability.
168. `    private static Room findRoom(String number) {`
   Explanation: Searches the rooms ArrayList and returns a matching Room object.
169. `        for (Room room : rooms) {`
   Explanation: Repeats the block for each item in the collection or each loop step.
170. `            if (room.getRoomNumber().equalsIgnoreCase(number)) return room;`
   Explanation: Checks a condition. The block runs only when the condition is true.
171. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
172. `        return null;`
   Explanation: Returns a value to the calling method and ends this method.
173. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
174. ``
   Explanation: Blank line separates code sections and improves readability.
175. `    private static String studentsJson() {`
   Explanation: Builds JSON text containing the student records for the browser.
176. `        StringBuilder json = new StringBuilder("[");`
   Explanation: Executes this Java statement. The semicolon marks its end.
177. `        for (int i = 0; i < students.size(); i++) {`
   Explanation: Repeats the block for each item in the collection or each loop step.
178. `            Student s = students.get(i);`
   Explanation: Executes this Java statement. The semicolon marks its end.
179. `            if (i > 0) json.append(',');`
   Explanation: Checks a condition. The block runs only when the condition is true.
180. `            json.append("{\"usn\":\"").append(escape(s.getUsn()))`
   Explanation: This line contributes to the current operation in the method.
181. `                .append("\",\"name\":\"").append(escape(s.getName()))`
   Explanation: This line contributes to the current operation in the method.
182. `                .append("\",\"course\":\"").append(escape(s.getCourse()))`
   Explanation: This line contributes to the current operation in the method.
183. `                .append("\",\"phone\":\"").append(escape(s.getPhone()))`
   Explanation: This line contributes to the current operation in the method.
184. `                .append("\",\"room\":\"").append(escape(s.getRoomNumber()))`
   Explanation: This line contributes to the current operation in the method.
185. `                .append("\",\"fee\":\"").append(escape(s.getFee())).append("\"}");`
   Explanation: Executes this Java statement. The semicolon marks its end.
186. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
187. `        return json.append(']').toString();`
   Explanation: Returns a value to the calling method and ends this method.
188. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
189. ``
   Explanation: Blank line separates code sections and improves readability.
190. `    private static String roomsJson() {`
   Explanation: Builds JSON text containing the room records for the browser.
191. `        StringBuilder json = new StringBuilder("[");`
   Explanation: Executes this Java statement. The semicolon marks its end.
192. `        for (int i = 0; i < rooms.size(); i++) {`
   Explanation: Repeats the block for each item in the collection or each loop step.
193. `            Room r = rooms.get(i);`
   Explanation: Executes this Java statement. The semicolon marks its end.
194. `            if (i > 0) json.append(',');`
   Explanation: Checks a condition. The block runs only when the condition is true.
195. `            json.append("{\"roomNumber\":\"").append(escape(r.getRoomNumber()))`
   Explanation: This line contributes to the current operation in the method.
196. `                .append("\",\"type\":\"").append(escape(r.getType()))`
   Explanation: This line contributes to the current operation in the method.
197. `                .append("\",\"capacity\":").append(r.getCapacity())`
   Explanation: This line contributes to the current operation in the method.
198. `                .append(",\"occupied\":").append(r.getOccupied())`
   Explanation: This line contributes to the current operation in the method.
199. `                .append(",\"available\":").append(r.getAvailable()).append('}');`
   Explanation: Executes this Java statement. The semicolon marks its end.
200. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
201. `        return json.append(']').toString();`
   Explanation: Returns a value to the calling method and ends this method.
202. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
203. ``
   Explanation: Blank line separates code sections and improves readability.
204. `    private static String dashboardJson() {`
   Explanation: Calculates dashboard totals and returns them as JSON.
205. `        int occupied = 0;`
   Explanation: Executes this Java statement. The semicolon marks its end.
206. `        int vacant = 0;`
   Explanation: Executes this Java statement. The semicolon marks its end.
207. `        int pending = 0;`
   Explanation: Executes this Java statement. The semicolon marks its end.
208. `        for (Room room : rooms) {`
   Explanation: Repeats the block for each item in the collection or each loop step.
209. `            occupied += room.getOccupied();`
   Explanation: Executes this Java statement. The semicolon marks its end.
210. `            vacant += room.getAvailable();`
   Explanation: Executes this Java statement. The semicolon marks its end.
211. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
212. `        for (Student student : students) {`
   Explanation: Repeats the block for each item in the collection or each loop step.
213. `            if (student.getFee().equals("Pending")) pending++;`
   Explanation: Checks a condition. The block runs only when the condition is true.
214. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
215. `        return "{\"students\":" + students.size() + ",\"rooms\":" + rooms.size()`
   Explanation: Returns a value to the calling method and ends this method.
216. `                + ",\"occupied\":" + occupied + ",\"vacant\":" + vacant`
   Explanation: This line contributes to the current operation in the method.
217. `                + ",\"pendingFees\":" + pending + "}";`
   Explanation: Executes this Java statement. The semicolon marks its end.
218. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
219. ``
   Explanation: Blank line separates code sections and improves readability.
220. `    private static Map<String, String> readForm(HttpExchange exchange) throws IOException {`
   Explanation: Reads submitted form data and stores its values in a Map.
221. `        String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);`
   Explanation: Gets the data submitted by the browser.
222. `        Map<String, String> values = new HashMap<String, String>();`
   Explanation: Executes this Java statement. The semicolon marks its end.
223. `        for (String pair : body.split("&")) {`
   Explanation: Repeats the block for each item in the collection or each loop step.
224. `            String[] item = pair.split("=", 2);`
   Explanation: Executes this Java statement. The semicolon marks its end.
225. `            if (item.length == 2) values.put(decode(item[0]), decode(item[1]));`
   Explanation: Checks a condition. The block runs only when the condition is true.
226. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
227. `        return values;`
   Explanation: Returns a value to the calling method and ends this method.
228. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
229. ``
   Explanation: Blank line separates code sections and improves readability.
230. `    private static String value(Map<String, String> form, String key) {`
   Explanation: Returns a form value after removing surrounding spaces.
231. `        return form.getOrDefault(key, "").trim();`
   Explanation: Returns a value to the calling method and ends this method.
232. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
233. ``
   Explanation: Blank line separates code sections and improves readability.
234. `    private static String feeValue(String fee) {`
   Explanation: Returns the supported fee status value.
235. `        return fee.equals("Paid") ? "Paid" : "Pending";`
   Explanation: Returns a value to the calling method and ends this method.
236. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
237. ``
   Explanation: Blank line separates code sections and improves readability.
238. `    private static String decode(String value) {`
   Explanation: Converts URL-encoded form text into normal text.
239. `        return URLDecoder.decode(value, StandardCharsets.UTF_8);`
   Explanation: Returns a value to the calling method and ends this method.
240. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
241. ``
   Explanation: Blank line separates code sections and improves readability.
242. `    private static String escape(String value) {`
   Explanation: Escapes special characters before adding text to JSON.
243. `        return value.replace("\\", "\\\\").replace("\"", "\\\"")`
   Explanation: Returns a value to the calling method and ends this method.
244. `                .replace("\n", "\\n").replace("\r", "\\r");`
   Explanation: Executes this Java statement. The semicolon marks its end.
245. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
246. ``
   Explanation: Blank line separates code sections and improves readability.
247. `    private static void sendFile(HttpExchange exchange, String file, String type)`
   Explanation: This line contributes to the current operation in the method.
248. `            throws IOException {`
   Explanation: Opens a code block for a method or control statement.
249. `        byte[] data = Files.readAllBytes(Path.of(file));`
   Explanation: Executes this Java statement. The semicolon marks its end.
250. `        exchange.getResponseHeaders().set("Content-Type", type + "; charset=UTF-8");`
   Explanation: Executes this Java statement. The semicolon marks its end.
251. `        exchange.sendResponseHeaders(200, data.length);`
   Explanation: Sends the HTTP response status and content length to the browser.
252. `        exchange.getResponseBody().write(data);`
   Explanation: Gets the output stream used to send the response body.
253. `        exchange.close();`
   Explanation: Executes this Java statement. The semicolon marks its end.
254. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
255. ``
   Explanation: Blank line separates code sections and improves readability.
256. `    private static void sendJson(HttpExchange exchange, String json) throws IOException {`
   Explanation: Sends JSON data to the browser.
257. `        byte[] data = json.getBytes(StandardCharsets.UTF_8);`
   Explanation: Executes this Java statement. The semicolon marks its end.
258. `        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");`
   Explanation: Executes this Java statement. The semicolon marks its end.
259. `        exchange.sendResponseHeaders(200, data.length);`
   Explanation: Sends the HTTP response status and content length to the browser.
260. `        exchange.getResponseBody().write(data);`
   Explanation: Gets the output stream used to send the response body.
261. `        exchange.close();`
   Explanation: Executes this Java statement. The semicolon marks its end.
262. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
263. ``
   Explanation: Blank line separates code sections and improves readability.
264. `    private static void sendError(HttpExchange exchange, int status, String message)`
   Explanation: This line contributes to the current operation in the method.
265. `            throws IOException {`
   Explanation: Opens a code block for a method or control statement.
266. `        byte[] data = ("{\"error\":\"" + escape(message) + "\"}")`
   Explanation: This line contributes to the current operation in the method.
267. `                .getBytes(StandardCharsets.UTF_8);`
   Explanation: Executes this Java statement. The semicolon marks its end.
268. `        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");`
   Explanation: Executes this Java statement. The semicolon marks its end.
269. `        exchange.sendResponseHeaders(status, data.length);`
   Explanation: Sends the HTTP response status and content length to the browser.
270. `        exchange.getResponseBody().write(data);`
   Explanation: Gets the output stream used to send the response body.
271. `        exchange.close();`
   Explanation: Executes this Java statement. The semicolon marks its end.
272. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
273. `}`
   Explanation: Closes the current method, class, loop or conditional block.

## index.html

Source file: `web/index.html`

1. `<!doctype html>`
   Explanation: Defines an HTML element or text node in the page structure.
2. `<html lang="en">`
   Explanation: Starts the root HTML element.
3. `<head>`
   Explanation: Starts the document metadata section.
4. `    <meta charset="UTF-8">`
   Explanation: Provides browser or document metadata such as character encoding or viewport size.
5. `    <meta name="viewport" content="width=device-width, initial-scale=1">`
   Explanation: Provides browser or document metadata such as character encoding or viewport size.
6. `    <title>HostelHub | Room Management</title>`
   Explanation: Sets the title shown in the browser tab.
7. `    <link rel="stylesheet" href="css/style.css">`
   Explanation: Loads an external resource such as the CSS stylesheet.
8. `</head>`
   Explanation: Closes the current HTML element.
9. `<body>`
   Explanation: Starts the visible page content.
10. `    <!-- Left navigation menu -->`
   Explanation: Defines an HTML element or text node in the page structure.
11. `    <aside class="sidebar">`
   Explanation: Defines a supporting or side navigation region.
12. `        <div class="brand">`
   Explanation: Creates a container used to group and position page elements.
13. `            <b>H</b>`
   Explanation: Emphasizes important text.
14. `            <span>`
   Explanation: Creates an inline element for styling or displaying a small value.
15. `                <strong>HostelHub</strong>`
   Explanation: Emphasizes important text.
16. `                <small>ROOM MANAGEMENT</small>`
   Explanation: Displays supporting text in a smaller style.
17. `            </span>`
   Explanation: Closes the current HTML element.
18. `        </div>`
   Explanation: Closes the current HTML element.
19. ``
   Explanation: Blank line separates code sections and improves readability.
20. `        <p class="nav-label">WORKSPACE</p>`
   Explanation: Displays a paragraph of text.
21. `        <button class="nav active" data-view="dashboard">▦ &nbsp; Overview</button>`
   Explanation: Creates a button that the JavaScript can respond to.
22. `        <button class="nav" data-view="students">♙ &nbsp; Students</button>`
   Explanation: Creates a button that the JavaScript can respond to.
23. `        <button class="nav" data-view="rooms">▤ &nbsp; Rooms</button>`
   Explanation: Creates a button that the JavaScript can respond to.
24. ``
   Explanation: Blank line separates code sections and improves readability.
25. `        <div class="admin">● &nbsp; Hostel Administrator</div>`
   Explanation: Creates a container used to group and position page elements.
26. `    </aside>`
   Explanation: Closes the current HTML element.
27. ``
   Explanation: Blank line separates code sections and improves readability.
28. `    <!-- Main page content -->`
   Explanation: Defines an HTML element or text node in the page structure.
29. `    <main>`
   Explanation: Marks the main content area of the page.
30. `        <header>`
   Explanation: Starts the document metadata section.
31. `            <div>`
   Explanation: Creates a container used to group and position page elements.
32. `                <small>HOSTEL ADMINISTRATION</small>`
   Explanation: Displays supporting text in a smaller style.
33. `                <h1 id="title">Overview</h1>`
   Explanation: Displays a heading at the corresponding HTML heading level.
34. `            </div>`
   Explanation: Closes the current HTML element.
35. `            <span class="online">● System online</span>`
   Explanation: Creates an inline element for styling or displaying a small value.
36. `        </header>`
   Explanation: Closes the current HTML element.
37. ``
   Explanation: Blank line separates code sections and improves readability.
38. `        <!-- Dashboard page -->`
   Explanation: Defines an HTML element or text node in the page structure.
39. `        <section id="dashboard" class="view">`
   Explanation: Groups a related page section or dashboard view.
40. `            <div class="hero">`
   Explanation: Creates a container used to group and position page elements.
41. `                <small>HOSTEL OPERATIONS</small>`
   Explanation: Displays supporting text in a smaller style.
42. `                <h2>Good management starts here.</h2>`
   Explanation: Displays a heading at the corresponding HTML heading level.
43. `                <p>Manage student records, room allocations and hostel occupancy.</p>`
   Explanation: Displays a paragraph of text.
44. `            </div>`
   Explanation: Closes the current HTML element.
45. ``
   Explanation: Blank line separates code sections and improves readability.
46. `            <div class="stats">`
   Explanation: Creates a container used to group and position page elements.
47. `                <article>`
   Explanation: Defines an HTML element or text node in the page structure.
48. `                    <label>Total students</label>`
   Explanation: Displays the description of a form field.
49. `                    <strong id="s-students">0</strong>`
   Explanation: Emphasizes important text.
50. `                    <small>Registered residents</small>`
   Explanation: Displays supporting text in a smaller style.
51. `                </article>`
   Explanation: Closes the current HTML element.
52. `                <article>`
   Explanation: Defines an HTML element or text node in the page structure.
53. `                    <label>Total rooms</label>`
   Explanation: Displays the description of a form field.
54. `                    <strong id="s-rooms">0</strong>`
   Explanation: Emphasizes important text.
55. `                    <small>Rooms in hostel</small>`
   Explanation: Displays supporting text in a smaller style.
56. `                </article>`
   Explanation: Closes the current HTML element.
57. `                <article>`
   Explanation: Defines an HTML element or text node in the page structure.
58. `                    <label>Occupied beds</label>`
   Explanation: Displays the description of a form field.
59. `                    <strong id="s-occupied">0</strong>`
   Explanation: Emphasizes important text.
60. `                    <small>Currently allocated</small>`
   Explanation: Displays supporting text in a smaller style.
61. `                </article>`
   Explanation: Closes the current HTML element.
62. `                <article>`
   Explanation: Defines an HTML element or text node in the page structure.
63. `                    <label>Available beds</label>`
   Explanation: Displays the description of a form field.
64. `                    <strong id="s-vacant">0</strong>`
   Explanation: Emphasizes important text.
65. `                    <small>Ready for allocation</small>`
   Explanation: Displays supporting text in a smaller style.
66. `                </article>`
   Explanation: Closes the current HTML element.
67. `            </div>`
   Explanation: Closes the current HTML element.
68. ``
   Explanation: Blank line separates code sections and improves readability.
69. `            <div class="columns">`
   Explanation: Creates a container used to group and position page elements.
70. `                <article class="panel">`
   Explanation: Defines an HTML element or text node in the page structure.
71. `                    <h3>Room occupancy</h3>`
   Explanation: Displays a heading at the corresponding HTML heading level.
72. `                    <p>Availability by room</p>`
   Explanation: Displays a paragraph of text.
73. `                    <div id="occupancy"></div>`
   Explanation: Creates a container used to group and position page elements.
74. `                </article>`
   Explanation: Closes the current HTML element.
75. `                <article class="panel">`
   Explanation: Defines an HTML element or text node in the page structure.
76. `                    <h3>Fee overview</h3>`
   Explanation: Displays a heading at the corresponding HTML heading level.
77. `                    <p>Students with pending payments</p>`
   Explanation: Displays a paragraph of text.
78. `                    <strong class="fee-number" id="pending">0</strong>`
   Explanation: Emphasizes important text.
79. `                    <small>Pending fee records</small>`
   Explanation: Displays supporting text in a smaller style.
80. `                </article>`
   Explanation: Closes the current HTML element.
81. `            </div>`
   Explanation: Closes the current HTML element.
82. ``
   Explanation: Blank line separates code sections and improves readability.
83. `            <article class="panel">`
   Explanation: Defines an HTML element or text node in the page structure.
84. `                <h3>Recently registered students</h3>`
   Explanation: Displays a heading at the corresponding HTML heading level.
85. `                <div class="table-wrap">`
   Explanation: Creates a container used to group and position page elements.
86. `                    <table>`
   Explanation: Starts a table for displaying structured records.
87. `                        <thead>`
   Explanation: Defines a table heading cell.
88. `                            <tr>`
   Explanation: Defines one table row.
89. `                                <th>STUDENT</th>`
   Explanation: Defines a table heading cell.
90. `                                <th>USN</th>`
   Explanation: Defines a table heading cell.
91. `                                <th>COURSE</th>`
   Explanation: Defines a table heading cell.
92. `                                <th>ROOM</th>`
   Explanation: Defines a table heading cell.
93. `                                <th>FEE</th>`
   Explanation: Defines a table heading cell.
94. `                            </tr>`
   Explanation: Closes the current HTML element.
95. `                        </thead>`
   Explanation: Closes the current HTML element.
96. `                        <tbody id="recent"></tbody>`
   Explanation: Defines an HTML element or text node in the page structure.
97. `                    </table>`
   Explanation: Closes the current HTML element.
98. `                </div>`
   Explanation: Closes the current HTML element.
99. `            </article>`
   Explanation: Closes the current HTML element.
100. `        </section>`
   Explanation: Closes the current HTML element.
101. ``
   Explanation: Blank line separates code sections and improves readability.
102. `        <!-- Student management page -->`
   Explanation: Defines an HTML element or text node in the page structure.
103. `        <section id="students" class="view hidden">`
   Explanation: Groups a related page section or dashboard view.
104. `            <div class="toolbar">`
   Explanation: Creates a container used to group and position page elements.
105. `                <div>`
   Explanation: Creates a container used to group and position page elements.
106. `                    <h2>Student directory</h2>`
   Explanation: Displays a heading at the corresponding HTML heading level.
107. `                    <p>Register and maintain student information.</p>`
   Explanation: Displays a paragraph of text.
108. `                </div>`
   Explanation: Closes the current HTML element.
109. `                <button class="primary" id="add-student">＋ Add student</button>`
   Explanation: Creates a button that the JavaScript can respond to.
110. `            </div>`
   Explanation: Closes the current HTML element.
111. ``
   Explanation: Blank line separates code sections and improves readability.
112. `            <article class="panel">`
   Explanation: Defines an HTML element or text node in the page structure.
113. `                <div class="filters">`
   Explanation: Creates a container used to group and position page elements.
114. `                    <input id="search" placeholder="Search name, USN or room...">`
   Explanation: Creates a form input for user-entered data or a search/filter value.
115. `                    <select id="fee-filter">`
   Explanation: Creates a drop-down selection control.
116. `                        <option value="">All fee statuses</option>`
   Explanation: Defines one choice inside a drop-down list.
117. `                        <option>Paid</option>`
   Explanation: Defines one choice inside a drop-down list.
118. `                        <option>Pending</option>`
   Explanation: Defines one choice inside a drop-down list.
119. `                    </select>`
   Explanation: Closes the current HTML element.
120. `                </div>`
   Explanation: Closes the current HTML element.
121. ``
   Explanation: Blank line separates code sections and improves readability.
122. `                <div class="table-wrap">`
   Explanation: Creates a container used to group and position page elements.
123. `                    <table>`
   Explanation: Starts a table for displaying structured records.
124. `                        <thead>`
   Explanation: Defines a table heading cell.
125. `                            <tr>`
   Explanation: Defines one table row.
126. `                                <th>STUDENT</th>`
   Explanation: Defines a table heading cell.
127. `                                <th>USN</th>`
   Explanation: Defines a table heading cell.
128. `                                <th>COURSE</th>`
   Explanation: Defines a table heading cell.
129. `                                <th>PHONE</th>`
   Explanation: Defines a table heading cell.
130. `                                <th>ROOM</th>`
   Explanation: Defines a table heading cell.
131. `                                <th>FEE</th>`
   Explanation: Defines a table heading cell.
132. `                                <th>ACTIONS</th>`
   Explanation: Defines a table heading cell.
133. `                            </tr>`
   Explanation: Closes the current HTML element.
134. `                        </thead>`
   Explanation: Closes the current HTML element.
135. `                        <tbody id="student-rows"></tbody>`
   Explanation: Defines an HTML element or text node in the page structure.
136. `                    </table>`
   Explanation: Closes the current HTML element.
137. `                </div>`
   Explanation: Closes the current HTML element.
138. `            </article>`
   Explanation: Closes the current HTML element.
139. `        </section>`
   Explanation: Closes the current HTML element.
140. ``
   Explanation: Blank line separates code sections and improves readability.
141. `        <!-- Room management page -->`
   Explanation: Defines an HTML element or text node in the page structure.
142. `        <section id="rooms" class="view hidden">`
   Explanation: Groups a related page section or dashboard view.
143. `            <div class="toolbar">`
   Explanation: Creates a container used to group and position page elements.
144. `                <div>`
   Explanation: Creates a container used to group and position page elements.
145. `                    <h2>Room inventory</h2>`
   Explanation: Displays a heading at the corresponding HTML heading level.
146. `                    <p>Track room capacity and available beds.</p>`
   Explanation: Displays a paragraph of text.
147. `                </div>`
   Explanation: Closes the current HTML element.
148. `                <button class="primary" id="add-room">＋ Add room</button>`
   Explanation: Creates a button that the JavaScript can respond to.
149. `            </div>`
   Explanation: Closes the current HTML element.
150. `            <div id="room-cards" class="room-grid"></div>`
   Explanation: Creates a container used to group and position page elements.
151. `        </section>`
   Explanation: Closes the current HTML element.
152. ``
   Explanation: Blank line separates code sections and improves readability.
153. `        <footer>HostelHub · Academic Mini Project · Core Java, HTML &amp; CSS</footer>`
   Explanation: Defines footer content.
154. `    </main>`
   Explanation: Closes the current HTML element.
155. ``
   Explanation: Blank line separates code sections and improves readability.
156. `    <!-- Popup form used for adding and editing records -->`
   Explanation: Defines an HTML element or text node in the page structure.
157. `    <div class="shade hidden" id="modal">`
   Explanation: Creates a container used to group and position page elements.
158. `        <form class="modal" id="form">`
   Explanation: Groups input controls that are submitted together.
159. `            <div class="modal-head">`
   Explanation: Creates a container used to group and position page elements.
160. `                <h2 id="modal-title">Add student</h2>`
   Explanation: Displays a heading at the corresponding HTML heading level.
161. `                <button type="button" id="close">×</button>`
   Explanation: Creates a button that the JavaScript can respond to.
162. `            </div>`
   Explanation: Closes the current HTML element.
163. ``
   Explanation: Blank line separates code sections and improves readability.
164. `            <div id="fields" class="fields"></div>`
   Explanation: Creates a container used to group and position page elements.
165. ``
   Explanation: Blank line separates code sections and improves readability.
166. `            <div class="modal-actions">`
   Explanation: Creates a container used to group and position page elements.
167. `                <button type="button" class="secondary" id="cancel">Cancel</button>`
   Explanation: Creates a button that the JavaScript can respond to.
168. `                <button class="primary">Save record</button>`
   Explanation: Creates a button that the JavaScript can respond to.
169. `            </div>`
   Explanation: Closes the current HTML element.
170. `        </form>`
   Explanation: Closes the current HTML element.
171. `    </div>`
   Explanation: Closes the current HTML element.
172. ``
   Explanation: Blank line separates code sections and improves readability.
173. `    <!-- Small message shown after an action -->`
   Explanation: Defines an HTML element or text node in the page structure.
174. `    <div id="toast" class="toast hidden"></div>`
   Explanation: Creates a container used to group and position page elements.
175. ``
   Explanation: Blank line separates code sections and improves readability.
176. `    <script src="js/app.js"></script>`
   Explanation: Loads the JavaScript file that adds browser behaviour.
177. `</body>`
   Explanation: Closes the current HTML element.
178. `</html>`
   Explanation: Closes the current HTML element.

## style.css

Source file: `web/css/style.css`

1. `@import url('https://fonts.googleapis.com/css2?family=DM+Sans:wght@400;500;600;700&family=Manrope:wght@600;700;800&display=swap');`
   Explanation: Sets the CSS @import url('https property for the current selector.
2. `:root {`
   Explanation: Starts the style rule for the selector shown on this line.
3. `    --ink:#24313d;`
   Explanation: Sets the CSS --ink property for the current selector.
4. `    --muted:#83909a;`
   Explanation: Sets the CSS --muted property for the current selector.
5. `    --line:#e8edf0;`
   Explanation: Sets the CSS --line property for the current selector.
6. `    --orange:#bd693b;`
   Explanation: Sets the CSS --orange property for the current selector.
7. `    --navy:#263b4b`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
8. `}`
   Explanation: Ends the current CSS style rule.
9. `* {`
   Explanation: CSS comment or comment continuation describing the styles below.
10. `    box-sizing:border-box`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
11. `}`
   Explanation: Ends the current CSS style rule.
12. `body {`
   Explanation: Starts the style rule for the selector shown on this line.
13. `    margin:0;`
   Explanation: Sets the CSS margin property for the current selector.
14. `    background:#f6f8f9;`
   Explanation: Sets the CSS background property for the current selector.
15. `    color:var(--ink);`
   Explanation: Sets the CSS color property for the current selector.
16. `    font:14px 'DM Sans',sans-serif`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
17. `}`
   Explanation: Ends the current CSS style rule.
18. `.sidebar {`
   Explanation: Starts the style rule for the selector shown on this line.
19. `    position:fixed;`
   Explanation: Sets the CSS position property for the current selector.
20. `    inset:0 auto 0 0;`
   Explanation: Sets the CSS inset property for the current selector.
21. `    width:230px;`
   Explanation: Sets the CSS width property for the current selector.
22. `    background:#fff;`
   Explanation: Sets the CSS background property for the current selector.
23. `    border-right:1px solid var(--line);`
   Explanation: Sets the CSS border-right property for the current selector.
24. `    padding:25px 17px;`
   Explanation: Sets the CSS padding property for the current selector.
25. `    display:flex;`
   Explanation: Sets the CSS display property for the current selector.
26. `    flex-direction:column`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
27. `}`
   Explanation: Ends the current CSS style rule.
28. `.brand {`
   Explanation: Starts the style rule for the selector shown on this line.
29. `    display:flex;`
   Explanation: Sets the CSS display property for the current selector.
30. `    align-items:center;`
   Explanation: Sets the CSS align-items property for the current selector.
31. `    gap:11px;`
   Explanation: Sets the CSS gap property for the current selector.
32. `    padding:0 8px 42px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
33. `}`
   Explanation: Ends the current CSS style rule.
34. `.brand b {`
   Explanation: Starts the style rule for the selector shown on this line.
35. `    background:var(--orange);`
   Explanation: Sets the CSS background property for the current selector.
36. `    color:#fff;`
   Explanation: Sets the CSS color property for the current selector.
37. `    border-radius:11px;`
   Explanation: Sets the CSS border-radius property for the current selector.
38. `    width:38px;`
   Explanation: Sets the CSS width property for the current selector.
39. `    height:38px;`
   Explanation: Sets the CSS height property for the current selector.
40. `    display:grid;`
   Explanation: Sets the CSS display property for the current selector.
41. `    place-items:center;`
   Explanation: Sets the CSS place-items property for the current selector.
42. `    font:800 22px Manrope`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
43. `}`
   Explanation: Ends the current CSS style rule.
44. `.brand strong,.brand small {`
   Explanation: Starts the style rule for the selector shown on this line.
45. `    display:block`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
46. `}`
   Explanation: Ends the current CSS style rule.
47. `.brand strong {`
   Explanation: Starts the style rule for the selector shown on this line.
48. `    font:800 18px Manrope`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
49. `}`
   Explanation: Ends the current CSS style rule.
50. `.brand small {`
   Explanation: Starts the style rule for the selector shown on this line.
51. `    font-size:9px;`
   Explanation: Sets the CSS font-size property for the current selector.
52. `    letter-spacing:1.3px;`
   Explanation: Sets the CSS letter-spacing property for the current selector.
53. `    color:#9ba5ac`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
54. `}`
   Explanation: Ends the current CSS style rule.
55. `.nav-label,header small {`
   Explanation: Starts the style rule for the selector shown on this line.
56. `    font-size:10px;`
   Explanation: Sets the CSS font-size property for the current selector.
57. `    letter-spacing:1.5px;`
   Explanation: Sets the CSS letter-spacing property for the current selector.
58. `    color:#9ba5ac;`
   Explanation: Sets the CSS color property for the current selector.
59. `    font-weight:700`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
60. `}`
   Explanation: Ends the current CSS style rule.
61. `.nav {`
   Explanation: Starts the style rule for the selector shown on this line.
62. `    border:0;`
   Explanation: Sets the CSS border property for the current selector.
63. `    background:none;`
   Explanation: Sets the CSS background property for the current selector.
64. `    text-align:left;`
   Explanation: Sets the CSS text-align property for the current selector.
65. `    padding:13px;`
   Explanation: Sets the CSS padding property for the current selector.
66. `    border-radius:8px;`
   Explanation: Sets the CSS border-radius property for the current selector.
67. `    color:#697782;`
   Explanation: Sets the CSS color property for the current selector.
68. `    font:600 13px 'DM Sans';`
   Explanation: Sets the CSS font property for the current selector.
69. `    cursor:pointer;`
   Explanation: Sets the CSS cursor property for the current selector.
70. `    margin:3px 0`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
71. `}`
   Explanation: Ends the current CSS style rule.
72. `.nav.active {`
   Explanation: Starts the style rule for the selector shown on this line.
73. `    background:#fbf1eb;`
   Explanation: Sets the CSS background property for the current selector.
74. `    color:#ad5d31`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
75. `}`
   Explanation: Ends the current CSS style rule.
76. `.admin {`
   Explanation: Starts the style rule for the selector shown on this line.
77. `    margin-top:auto;`
   Explanation: Sets the CSS margin-top property for the current selector.
78. `    border-top:1px solid var(--line);`
   Explanation: Sets the CSS border-top property for the current selector.
79. `    padding:18px 4px 0;`
   Explanation: Sets the CSS padding property for the current selector.
80. `    color:#667580;`
   Explanation: Sets the CSS color property for the current selector.
81. `    font-size:11px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
82. `}`
   Explanation: Ends the current CSS style rule.
83. `main {`
   Explanation: Starts the style rule for the selector shown on this line.
84. `    margin-left:230px;`
   Explanation: Sets the CSS margin-left property for the current selector.
85. `    padding:0 38px 25px;`
   Explanation: Sets the CSS padding property for the current selector.
86. `    max-width:1550px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
87. `}`
   Explanation: Ends the current CSS style rule.
88. `header {`
   Explanation: Starts the style rule for the selector shown on this line.
89. `    height:90px;`
   Explanation: Sets the CSS height property for the current selector.
90. `    display:flex;`
   Explanation: Sets the CSS display property for the current selector.
91. `    align-items:center;`
   Explanation: Sets the CSS align-items property for the current selector.
92. `    justify-content:space-between`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
93. `}`
   Explanation: Ends the current CSS style rule.
94. `header small {`
   Explanation: Starts the style rule for the selector shown on this line.
95. `    display:block;`
   Explanation: Sets the CSS display property for the current selector.
96. `    margin-bottom:5px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
97. `}`
   Explanation: Ends the current CSS style rule.
98. `h1 {`
   Explanation: Starts the style rule for the selector shown on this line.
99. `    font:800 24px Manrope;`
   Explanation: Sets the CSS font property for the current selector.
100. `    margin:0`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
101. `}`
   Explanation: Ends the current CSS style rule.
102. `.online {`
   Explanation: Starts the style rule for the selector shown on this line.
103. `    font-size:11px;`
   Explanation: Sets the CSS font-size property for the current selector.
104. `    color:#27836c`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
105. `}`
   Explanation: Ends the current CSS style rule.
106. `.hero {`
   Explanation: Starts the style rule for the selector shown on this line.
107. `    background:var(--navy);`
   Explanation: Sets the CSS background property for the current selector.
108. `    color:white;`
   Explanation: Sets the CSS color property for the current selector.
109. `    padding:27px 30px;`
   Explanation: Sets the CSS padding property for the current selector.
110. `    border-radius:12px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
111. `}`
   Explanation: Ends the current CSS style rule.
112. `.hero small {`
   Explanation: Starts the style rule for the selector shown on this line.
113. `    color:#d8a27f;`
   Explanation: Sets the CSS color property for the current selector.
114. `    letter-spacing:1.5px;`
   Explanation: Sets the CSS letter-spacing property for the current selector.
115. `    font-size:10px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
116. `}`
   Explanation: Ends the current CSS style rule.
117. `.hero h2 {`
   Explanation: Starts the style rule for the selector shown on this line.
118. `    font:700 23px Manrope;`
   Explanation: Sets the CSS font property for the current selector.
119. `    margin:8px 0`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
120. `}`
   Explanation: Ends the current CSS style rule.
121. `.hero p {`
   Explanation: Starts the style rule for the selector shown on this line.
122. `    color:#c4d0d8;`
   Explanation: Sets the CSS color property for the current selector.
123. `    font-size:12px;`
   Explanation: Sets the CSS font-size property for the current selector.
124. `    margin:0`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
125. `}`
   Explanation: Ends the current CSS style rule.
126. `.stats {`
   Explanation: Starts the style rule for the selector shown on this line.
127. `    display:grid;`
   Explanation: Sets the CSS display property for the current selector.
128. `    grid-template-columns:repeat(4,1fr);`
   Explanation: Sets the CSS grid-template-columns property for the current selector.
129. `    gap:14px;`
   Explanation: Sets the CSS gap property for the current selector.
130. `    margin:18px 0`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
131. `}`
   Explanation: Ends the current CSS style rule.
132. `.stats article,.panel {`
   Explanation: Starts the style rule for the selector shown on this line.
133. `    background:#fff;`
   Explanation: Sets the CSS background property for the current selector.
134. `    border:1px solid var(--line);`
   Explanation: Sets the CSS border property for the current selector.
135. `    border-radius:10px;`
   Explanation: Sets the CSS border-radius property for the current selector.
136. `    padding:18px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
137. `}`
   Explanation: Ends the current CSS style rule.
138. `.stats label,.stats small {`
   Explanation: Starts the style rule for the selector shown on this line.
139. `    display:block;`
   Explanation: Sets the CSS display property for the current selector.
140. `    color:#82909a;`
   Explanation: Sets the CSS color property for the current selector.
141. `    font-size:11px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
142. `}`
   Explanation: Ends the current CSS style rule.
143. `.stats strong {`
   Explanation: Starts the style rule for the selector shown on this line.
144. `    display:block;`
   Explanation: Sets the CSS display property for the current selector.
145. `    font:800 28px Manrope;`
   Explanation: Sets the CSS font property for the current selector.
146. `    margin:12px 0 3px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
147. `}`
   Explanation: Ends the current CSS style rule.
148. `.columns {`
   Explanation: Starts the style rule for the selector shown on this line.
149. `    display:grid;`
   Explanation: Sets the CSS display property for the current selector.
150. `    grid-template-columns:1.5fr 1fr;`
   Explanation: Sets the CSS grid-template-columns property for the current selector.
151. `    gap:15px;`
   Explanation: Sets the CSS gap property for the current selector.
152. `    margin-bottom:15px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
153. `}`
   Explanation: Ends the current CSS style rule.
154. `.panel h3 {`
   Explanation: Starts the style rule for the selector shown on this line.
155. `    font:700 14px Manrope;`
   Explanation: Sets the CSS font property for the current selector.
156. `    margin:0`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
157. `}`
   Explanation: Ends the current CSS style rule.
158. `.panel>p {`
   Explanation: Starts the style rule for the selector shown on this line.
159. `    font-size:11px;`
   Explanation: Sets the CSS font-size property for the current selector.
160. `    color:#99a3aa;`
   Explanation: Sets the CSS color property for the current selector.
161. `    margin:5px 0 17px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
162. `}`
   Explanation: Ends the current CSS style rule.
163. `.occupancy-row {`
   Explanation: Starts the style rule for the selector shown on this line.
164. `    display:grid;`
   Explanation: Sets the CSS display property for the current selector.
165. `    grid-template-columns:65px 1fr 55px;`
   Explanation: Sets the CSS grid-template-columns property for the current selector.
166. `    gap:10px;`
   Explanation: Sets the CSS gap property for the current selector.
167. `    align-items:center;`
   Explanation: Sets the CSS align-items property for the current selector.
168. `    margin:13px 0;`
   Explanation: Sets the CSS margin property for the current selector.
169. `    font-size:11px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
170. `}`
   Explanation: Ends the current CSS style rule.
171. `.bar {`
   Explanation: Starts the style rule for the selector shown on this line.
172. `    height:7px;`
   Explanation: Sets the CSS height property for the current selector.
173. `    border-radius:20px;`
   Explanation: Sets the CSS border-radius property for the current selector.
174. `    background:#edf0f2;`
   Explanation: Sets the CSS background property for the current selector.
175. `    overflow:hidden`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
176. `}`
   Explanation: Ends the current CSS style rule.
177. `.bar span {`
   Explanation: Starts the style rule for the selector shown on this line.
178. `    display:block;`
   Explanation: Sets the CSS display property for the current selector.
179. `    height:100%;`
   Explanation: Sets the CSS height property for the current selector.
180. `    background:#c77b4d`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
181. `}`
   Explanation: Ends the current CSS style rule.
182. `.occupancy-row em {`
   Explanation: Starts the style rule for the selector shown on this line.
183. `    text-align:right;`
   Explanation: Sets the CSS text-align property for the current selector.
184. `    font-style:normal;`
   Explanation: Sets the CSS font-style property for the current selector.
185. `    color:#83909a`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
186. `}`
   Explanation: Ends the current CSS style rule.
187. `.fee-number {`
   Explanation: Starts the style rule for the selector shown on this line.
188. `    display:block;`
   Explanation: Sets the CSS display property for the current selector.
189. `    font:800 34px Manrope;`
   Explanation: Sets the CSS font property for the current selector.
190. `    color:var(--orange);`
   Explanation: Sets the CSS color property for the current selector.
191. `    margin:22px 0 2px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
192. `}`
   Explanation: Ends the current CSS style rule.
193. `.panel>small {`
   Explanation: Starts the style rule for the selector shown on this line.
194. `    color:#83909a;`
   Explanation: Sets the CSS color property for the current selector.
195. `    font-size:11px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
196. `}`
   Explanation: Ends the current CSS style rule.
197. `.table-wrap {`
   Explanation: Starts the style rule for the selector shown on this line.
198. `    overflow-x:auto;`
   Explanation: Sets the CSS overflow-x property for the current selector.
199. `    margin-top:16px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
200. `}`
   Explanation: Ends the current CSS style rule.
201. `table {`
   Explanation: Starts the style rule for the selector shown on this line.
202. `    border-collapse:collapse;`
   Explanation: Sets the CSS border-collapse property for the current selector.
203. `    width:100%;`
   Explanation: Sets the CSS width property for the current selector.
204. `    white-space:nowrap`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
205. `}`
   Explanation: Ends the current CSS style rule.
206. `th {`
   Explanation: Starts the style rule for the selector shown on this line.
207. `    text-align:left;`
   Explanation: Sets the CSS text-align property for the current selector.
208. `    color:#9aa4ac;`
   Explanation: Sets the CSS color property for the current selector.
209. `    font-size:9px;`
   Explanation: Sets the CSS font-size property for the current selector.
210. `    letter-spacing:1px;`
   Explanation: Sets the CSS letter-spacing property for the current selector.
211. `    padding:11px;`
   Explanation: Sets the CSS padding property for the current selector.
212. `    border-bottom:1px solid var(--line)`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
213. `}`
   Explanation: Ends the current CSS style rule.
214. `td {`
   Explanation: Starts the style rule for the selector shown on this line.
215. `    padding:12px 11px;`
   Explanation: Sets the CSS padding property for the current selector.
216. `    border-bottom:1px solid #f0f2f3;`
   Explanation: Sets the CSS border-bottom property for the current selector.
217. `    color:#596772;`
   Explanation: Sets the CSS color property for the current selector.
218. `    font-size:11px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
219. `}`
   Explanation: Ends the current CSS style rule.
220. `tbody tr:last-child td {`
   Explanation: Starts the style rule for the selector shown on this line.
221. `    border:0`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
222. `}`
   Explanation: Ends the current CSS style rule.
223. `.toolbar {`
   Explanation: Starts the style rule for the selector shown on this line.
224. `    display:flex;`
   Explanation: Sets the CSS display property for the current selector.
225. `    justify-content:space-between;`
   Explanation: Sets the CSS justify-content property for the current selector.
226. `    align-items:center;`
   Explanation: Sets the CSS align-items property for the current selector.
227. `    margin:24px 0 17px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
228. `}`
   Explanation: Ends the current CSS style rule.
229. `.toolbar h2 {`
   Explanation: Starts the style rule for the selector shown on this line.
230. `    font:700 18px Manrope;`
   Explanation: Sets the CSS font property for the current selector.
231. `    margin:0`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
232. `}`
   Explanation: Ends the current CSS style rule.
233. `.toolbar p {`
   Explanation: Starts the style rule for the selector shown on this line.
234. `    font-size:11px;`
   Explanation: Sets the CSS font-size property for the current selector.
235. `    color:#99a3aa;`
   Explanation: Sets the CSS color property for the current selector.
236. `    margin:5px 0`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
237. `}`
   Explanation: Ends the current CSS style rule.
238. `.primary,.secondary {`
   Explanation: Starts the style rule for the selector shown on this line.
239. `    border-radius:7px;`
   Explanation: Sets the CSS border-radius property for the current selector.
240. `    padding:10px 14px;`
   Explanation: Sets the CSS padding property for the current selector.
241. `    font:600 11px 'DM Sans';`
   Explanation: Sets the CSS font property for the current selector.
242. `    cursor:pointer`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
243. `}`
   Explanation: Ends the current CSS style rule.
244. `.primary {`
   Explanation: Starts the style rule for the selector shown on this line.
245. `    background:var(--orange);`
   Explanation: Sets the CSS background property for the current selector.
246. `    border:1px solid var(--orange);`
   Explanation: Sets the CSS border property for the current selector.
247. `    color:white`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
248. `}`
   Explanation: Ends the current CSS style rule.
249. `.secondary {`
   Explanation: Starts the style rule for the selector shown on this line.
250. `    background:white;`
   Explanation: Sets the CSS background property for the current selector.
251. `    border:1px solid var(--line);`
   Explanation: Sets the CSS border property for the current selector.
252. `    color:#596772`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
253. `}`
   Explanation: Ends the current CSS style rule.
254. `.filters {`
   Explanation: Starts the style rule for the selector shown on this line.
255. `    display:flex;`
   Explanation: Sets the CSS display property for the current selector.
256. `    gap:10px;`
   Explanation: Sets the CSS gap property for the current selector.
257. `    margin-bottom:14px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
258. `}`
   Explanation: Ends the current CSS style rule.
259. `.filters input,.filters select,.fields input,.fields select {`
   Explanation: Starts the style rule for the selector shown on this line.
260. `    border:1px solid var(--line);`
   Explanation: Sets the CSS border property for the current selector.
261. `    border-radius:7px;`
   Explanation: Sets the CSS border-radius property for the current selector.
262. `    padding:10px;`
   Explanation: Sets the CSS padding property for the current selector.
263. `    font:12px 'DM Sans';`
   Explanation: Sets the CSS font property for the current selector.
264. `    background:white`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
265. `}`
   Explanation: Ends the current CSS style rule.
266. `.filters input {`
   Explanation: Starts the style rule for the selector shown on this line.
267. `    flex:1;`
   Explanation: Sets the CSS flex property for the current selector.
268. `    max-width:380px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
269. `}`
   Explanation: Ends the current CSS style rule.
270. `.fee {`
   Explanation: Starts the style rule for the selector shown on this line.
271. `    padding:5px 8px;`
   Explanation: Sets the CSS padding property for the current selector.
272. `    border-radius:20px;`
   Explanation: Sets the CSS border-radius property for the current selector.
273. `    font-size:10px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
274. `}`
   Explanation: Ends the current CSS style rule.
275. `.Paid {`
   Explanation: Starts the style rule for the selector shown on this line.
276. `    background:#eaf6f0;`
   Explanation: Sets the CSS background property for the current selector.
277. `    color:#27836c`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
278. `}`
   Explanation: Ends the current CSS style rule.
279. `.Pending {`
   Explanation: Starts the style rule for the selector shown on this line.
280. `    background:#fff3e6;`
   Explanation: Sets the CSS background property for the current selector.
281. `    color:#b87838`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
282. `}`
   Explanation: Ends the current CSS style rule.
283. `.action {`
   Explanation: Starts the style rule for the selector shown on this line.
284. `    border:0;`
   Explanation: Sets the CSS border property for the current selector.
285. `    background:none;`
   Explanation: Sets the CSS background property for the current selector.
286. `    color:var(--orange);`
   Explanation: Sets the CSS color property for the current selector.
287. `    cursor:pointer;`
   Explanation: Sets the CSS cursor property for the current selector.
288. `    font-size:11px;`
   Explanation: Sets the CSS font-size property for the current selector.
289. `    margin-right:7px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
290. `}`
   Explanation: Ends the current CSS style rule.
291. `.room-grid {`
   Explanation: Starts the style rule for the selector shown on this line.
292. `    display:grid;`
   Explanation: Sets the CSS display property for the current selector.
293. `    grid-template-columns:repeat(3,1fr);`
   Explanation: Sets the CSS grid-template-columns property for the current selector.
294. `    gap:14px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
295. `}`
   Explanation: Ends the current CSS style rule.
296. `.room-card {`
   Explanation: Starts the style rule for the selector shown on this line.
297. `    background:white;`
   Explanation: Sets the CSS background property for the current selector.
298. `    border:1px solid var(--line);`
   Explanation: Sets the CSS border property for the current selector.
299. `    border-radius:10px;`
   Explanation: Sets the CSS border-radius property for the current selector.
300. `    padding:19px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
301. `}`
   Explanation: Ends the current CSS style rule.
302. `.room-card h3 {`
   Explanation: Starts the style rule for the selector shown on this line.
303. `    font:700 16px Manrope;`
   Explanation: Sets the CSS font property for the current selector.
304. `    margin:0`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
305. `}`
   Explanation: Ends the current CSS style rule.
306. `.room-card p {`
   Explanation: Starts the style rule for the selector shown on this line.
307. `    color:#89959e;`
   Explanation: Sets the CSS color property for the current selector.
308. `    font-size:11px;`
   Explanation: Sets the CSS font-size property for the current selector.
309. `    margin:6px 0 18px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
310. `}`
   Explanation: Ends the current CSS style rule.
311. `.room-card .bar span {`
   Explanation: Starts the style rule for the selector shown on this line.
312. `    background:#2d9577`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
313. `}`
   Explanation: Ends the current CSS style rule.
314. `.room-meta {`
   Explanation: Starts the style rule for the selector shown on this line.
315. `    display:flex;`
   Explanation: Sets the CSS display property for the current selector.
316. `    justify-content:space-between;`
   Explanation: Sets the CSS justify-content property for the current selector.
317. `    font-size:11px;`
   Explanation: Sets the CSS font-size property for the current selector.
318. `    color:#7d8992;`
   Explanation: Sets the CSS color property for the current selector.
319. `    margin-top:12px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
320. `}`
   Explanation: Ends the current CSS style rule.
321. `.room-meta b {`
   Explanation: Starts the style rule for the selector shown on this line.
322. `    color:#35434e`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
323. `}`
   Explanation: Ends the current CSS style rule.
324. `.shade {`
   Explanation: Starts the style rule for the selector shown on this line.
325. `    position:fixed;`
   Explanation: Sets the CSS position property for the current selector.
326. `    inset:0;`
   Explanation: Sets the CSS inset property for the current selector.
327. `    background:#15243180;`
   Explanation: Sets the CSS background property for the current selector.
328. `    display:grid;`
   Explanation: Sets the CSS display property for the current selector.
329. `    place-items:center;`
   Explanation: Sets the CSS place-items property for the current selector.
330. `    padding:18px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
331. `}`
   Explanation: Ends the current CSS style rule.
332. `.modal {`
   Explanation: Starts the style rule for the selector shown on this line.
333. `    background:white;`
   Explanation: Sets the CSS background property for the current selector.
334. `    border-radius:12px;`
   Explanation: Sets the CSS border-radius property for the current selector.
335. `    padding:24px;`
   Explanation: Sets the CSS padding property for the current selector.
336. `    width:min(500px,100%)`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
337. `}`
   Explanation: Ends the current CSS style rule.
338. `.modal-head {`
   Explanation: Starts the style rule for the selector shown on this line.
339. `    display:flex;`
   Explanation: Sets the CSS display property for the current selector.
340. `    justify-content:space-between;`
   Explanation: Sets the CSS justify-content property for the current selector.
341. `    align-items:center;`
   Explanation: Sets the CSS align-items property for the current selector.
342. `    margin-bottom:18px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
343. `}`
   Explanation: Ends the current CSS style rule.
344. `.modal-head h2 {`
   Explanation: Starts the style rule for the selector shown on this line.
345. `    font:700 18px Manrope;`
   Explanation: Sets the CSS font property for the current selector.
346. `    margin:0`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
347. `}`
   Explanation: Ends the current CSS style rule.
348. `.modal-head button {`
   Explanation: Starts the style rule for the selector shown on this line.
349. `    border:0;`
   Explanation: Sets the CSS border property for the current selector.
350. `    border-radius:50%;`
   Explanation: Sets the CSS border-radius property for the current selector.
351. `    width:30px;`
   Explanation: Sets the CSS width property for the current selector.
352. `    height:30px;`
   Explanation: Sets the CSS height property for the current selector.
353. `    font-size:20px;`
   Explanation: Sets the CSS font-size property for the current selector.
354. `    cursor:pointer`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
355. `}`
   Explanation: Ends the current CSS style rule.
356. `.fields {`
   Explanation: Starts the style rule for the selector shown on this line.
357. `    display:grid;`
   Explanation: Sets the CSS display property for the current selector.
358. `    grid-template-columns:1fr 1fr;`
   Explanation: Sets the CSS grid-template-columns property for the current selector.
359. `    gap:12px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
360. `}`
   Explanation: Ends the current CSS style rule.
361. `.field {`
   Explanation: Starts the style rule for the selector shown on this line.
362. `    display:grid;`
   Explanation: Sets the CSS display property for the current selector.
363. `    gap:6px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
364. `}`
   Explanation: Ends the current CSS style rule.
365. `.field label {`
   Explanation: Starts the style rule for the selector shown on this line.
366. `    font-size:10px;`
   Explanation: Sets the CSS font-size property for the current selector.
367. `    color:#7d8992;`
   Explanation: Sets the CSS color property for the current selector.
368. `    font-weight:700`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
369. `}`
   Explanation: Ends the current CSS style rule.
370. `.field input,.field select {`
   Explanation: Starts the style rule for the selector shown on this line.
371. `    width:100%`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
372. `}`
   Explanation: Ends the current CSS style rule.
373. `.field.full {`
   Explanation: Starts the style rule for the selector shown on this line.
374. `    grid-column:1/-1`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
375. `}`
   Explanation: Ends the current CSS style rule.
376. `.modal-actions {`
   Explanation: Starts the style rule for the selector shown on this line.
377. `    display:flex;`
   Explanation: Sets the CSS display property for the current selector.
378. `    justify-content:flex-end;`
   Explanation: Sets the CSS justify-content property for the current selector.
379. `    gap:9px;`
   Explanation: Sets the CSS gap property for the current selector.
380. `    margin-top:20px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
381. `}`
   Explanation: Ends the current CSS style rule.
382. `.toast {`
   Explanation: Starts the style rule for the selector shown on this line.
383. `    position:fixed;`
   Explanation: Sets the CSS position property for the current selector.
384. `    right:22px;`
   Explanation: Sets the CSS right property for the current selector.
385. `    bottom:22px;`
   Explanation: Sets the CSS bottom property for the current selector.
386. `    background:#263b4b;`
   Explanation: Sets the CSS background property for the current selector.
387. `    color:white;`
   Explanation: Sets the CSS color property for the current selector.
388. `    padding:13px 17px;`
   Explanation: Sets the CSS padding property for the current selector.
389. `    border-radius:8px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
390. `}`
   Explanation: Ends the current CSS style rule.
391. `.hidden {`
   Explanation: Starts the style rule for the selector shown on this line.
392. `    display:none!important`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
393. `}`
   Explanation: Ends the current CSS style rule.
394. `footer {`
   Explanation: Starts the style rule for the selector shown on this line.
395. `    text-align:center;`
   Explanation: Sets the CSS text-align property for the current selector.
396. `    color:#a1aab0;`
   Explanation: Sets the CSS color property for the current selector.
397. `    font-size:10px;`
   Explanation: Sets the CSS font-size property for the current selector.
398. `    padding:24px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
399. `}`
   Explanation: Ends the current CSS style rule.
400. `@media(max-width:900px) {`
   Explanation: Starts a responsive CSS rule that applies only when the media condition matches.
401. `    main {`
   Explanation: Starts the style rule for the selector shown on this line.
402. `        padding:0 20px;`
   Explanation: Sets the CSS padding property for the current selector.
403. `        margin-left:200px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
404. `    }`
   Explanation: Ends the current CSS style rule.
405. `    .sidebar {`
   Explanation: Starts the style rule for the selector shown on this line.
406. `        width:200px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
407. `    }`
   Explanation: Ends the current CSS style rule.
408. `    .stats {`
   Explanation: Starts the style rule for the selector shown on this line.
409. `        grid-template-columns:repeat(2,1fr)`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
410. `    }`
   Explanation: Ends the current CSS style rule.
411. `    .room-grid {`
   Explanation: Starts the style rule for the selector shown on this line.
412. `        grid-template-columns:repeat(2,1fr)`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
413. `    }`
   Explanation: Ends the current CSS style rule.
414. `    }`
   Explanation: Ends the current CSS style rule.
415. `@media(max-width:650px) {`
   Explanation: Starts a responsive CSS rule that applies only when the media condition matches.
416. `    .sidebar {`
   Explanation: Starts the style rule for the selector shown on this line.
417. `        position:static;`
   Explanation: Sets the CSS position property for the current selector.
418. `        width:auto;`
   Explanation: Sets the CSS width property for the current selector.
419. `        display:block;`
   Explanation: Sets the CSS display property for the current selector.
420. `        padding:12px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
421. `    }`
   Explanation: Ends the current CSS style rule.
422. `    .brand {`
   Explanation: Starts the style rule for the selector shown on this line.
423. `        padding:0 5px 10px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
424. `    }`
   Explanation: Ends the current CSS style rule.
425. `    .nav-label,.admin {`
   Explanation: Starts the style rule for the selector shown on this line.
426. `        display:none`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
427. `    }`
   Explanation: Ends the current CSS style rule.
428. `    .nav {`
   Explanation: Starts the style rule for the selector shown on this line.
429. `        display:inline-block;`
   Explanation: Sets the CSS display property for the current selector.
430. `        padding:9px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
431. `    }`
   Explanation: Ends the current CSS style rule.
432. `    .nav:first-of-type {`
   Explanation: Starts the style rule for the selector shown on this line.
433. `        margin-left:0`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
434. `    }`
   Explanation: Ends the current CSS style rule.
435. `    main {`
   Explanation: Starts the style rule for the selector shown on this line.
436. `        margin:0;`
   Explanation: Sets the CSS margin property for the current selector.
437. `        padding:0 13px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
438. `    }`
   Explanation: Ends the current CSS style rule.
439. `    .columns {`
   Explanation: Starts the style rule for the selector shown on this line.
440. `        grid-template-columns:1fr`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
441. `    }`
   Explanation: Ends the current CSS style rule.
442. `    .room-grid {`
   Explanation: Starts the style rule for the selector shown on this line.
443. `        grid-template-columns:1fr`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
444. `    }`
   Explanation: Ends the current CSS style rule.
445. `    .hero {`
   Explanation: Starts the style rule for the selector shown on this line.
446. `        padding:20px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
447. `    }`
   Explanation: Ends the current CSS style rule.
448. `    .hero h2 {`
   Explanation: Starts the style rule for the selector shown on this line.
449. `        font-size:19px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
450. `    }`
   Explanation: Ends the current CSS style rule.
451. `    .fields {`
   Explanation: Starts the style rule for the selector shown on this line.
452. `        grid-template-columns:1fr`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
453. `    }`
   Explanation: Ends the current CSS style rule.
454. `    .field.full {`
   Explanation: Starts the style rule for the selector shown on this line.
455. `        grid-column:auto`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
456. `    }`
   Explanation: Ends the current CSS style rule.
457. `    .toolbar {`
   Explanation: Starts the style rule for the selector shown on this line.
458. `        gap:8px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
459. `    }`
   Explanation: Ends the current CSS style rule.
460. `    .stats {`
   Explanation: Starts the style rule for the selector shown on this line.
461. `        gap:8px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
462. `    }`
   Explanation: Ends the current CSS style rule.
463. `    .stats article {`
   Explanation: Starts the style rule for the selector shown on this line.
464. `        padding:13px`
   Explanation: Contributes to the CSS layout, visual appearance or responsive behaviour.
465. `    }`
   Explanation: Ends the current CSS style rule.
466. `    }`
   Explanation: Ends the current CSS style rule.

## app.js

Source file: `web/js/app.js`

1. `// Store the records received from the Java program.`
   Explanation: Comment explaining the JavaScript code that follows.
2. `let students = [];`
   Explanation: Declares a JavaScript variable or constant used by the browser interface.
3. `let rooms = [];`
   Explanation: Declares a JavaScript variable or constant used by the browser interface.
4. `let editingUsn = "";`
   Explanation: Declares a JavaScript variable or constant used by the browser interface.
5. ``
   Explanation: Blank line separates code sections and improves readability.
6. `function byId(id) {`
   Explanation: Declares a reusable JavaScript function; async allows it to wait for asynchronous operations.
7. `    return document.getElementById(id);`
   Explanation: Finds an HTML element so JavaScript can read or update it.
8. `}`
   Explanation: Closes the current JavaScript block.
9. ``
   Explanation: Blank line separates code sections and improves readability.
10. `// Send a request to Java and read the result.`
   Explanation: Comment explaining the JavaScript code that follows.
11. `async function api(path, method = "GET", values = {}) {`
   Explanation: Declares a reusable JavaScript function; async allows it to wait for asynchronous operations.
12. `    const options = { method: method };`
   Explanation: Declares a JavaScript variable or constant used by the browser interface.
13. `    if (method !== "GET" && method !== "DELETE") {`
   Explanation: Checks a condition and chooses whether the following block should run.
14. `        options.headers = { "Content-Type": "application/x-www-form-urlencoded" };`
   Explanation: Executes a JavaScript statement.
15. `        options.body = new URLSearchParams(values).toString();`
   Explanation: Executes a JavaScript statement.
16. `    }`
   Explanation: Closes the current JavaScript block.
17. ``
   Explanation: Blank line separates code sections and improves readability.
18. `    const response = await fetch("/api" + path, options);`
   Explanation: Declares a JavaScript variable or constant used by the browser interface.
19. `    const result = await response.json();`
   Explanation: Declares a JavaScript variable or constant used by the browser interface.
20. `    if (!response.ok) throw new Error(result.error);`
   Explanation: Checks a condition and chooses whether the following block should run.
21. `    return result;`
   Explanation: Returns a result to the code that called this function.
22. `}`
   Explanation: Closes the current JavaScript block.
23. ``
   Explanation: Blank line separates code sections and improves readability.
24. `function safe(value) {`
   Explanation: Declares a reusable JavaScript function; async allows it to wait for asynchronous operations.
25. `    return String(value || "").replace(/[&<>"']/g, function (character) {`
   Explanation: Returns a result to the code that called this function.
26. `        return { "&": "&amp;", "<": "&lt;", ">": "&gt;", "\"": "&quot;", "'": "&#39;" }[character];`
   Explanation: Returns a result to the code that called this function.
27. `    });`
   Explanation: Executes a JavaScript statement.
28. `}`
   Explanation: Closes the current JavaScript block.
29. ``
   Explanation: Blank line separates code sections and improves readability.
30. `function message(text) {`
   Explanation: Declares a reusable JavaScript function; async allows it to wait for asynchronous operations.
31. `    byId("toast").textContent = text;`
   Explanation: Updates or reads the plain text displayed by an HTML element.
32. `    byId("toast").classList.remove("hidden");`
   Explanation: Uses a browser document or page property to connect the code to the interface.
33. `    setTimeout(function () { byId("toast").classList.add("hidden"); }, 2500);`
   Explanation: Executes a JavaScript statement.
34. `}`
   Explanation: Closes the current JavaScript block.
35. ``
   Explanation: Blank line separates code sections and improves readability.
36. `function showView(name) {`
   Explanation: Declares a reusable JavaScript function; async allows it to wait for asynchronous operations.
37. `    document.querySelectorAll(".view").forEach(function (view) {`
   Explanation: Finds an HTML element so JavaScript can read or update it.
38. `        view.classList.add("hidden");`
   Explanation: Executes a JavaScript statement.
39. `    });`
   Explanation: Executes a JavaScript statement.
40. `    byId(name).classList.remove("hidden");`
   Explanation: Uses a browser document or page property to connect the code to the interface.
41. `    document.querySelectorAll(".nav").forEach(function (button) {`
   Explanation: Finds an HTML element so JavaScript can read or update it.
42. `        button.classList.toggle("active", button.dataset.view === name);`
   Explanation: Executes a JavaScript statement.
43. `    });`
   Explanation: Executes a JavaScript statement.
44. `    byId("title").textContent = name.charAt(0).toUpperCase() + name.slice(1);`
   Explanation: Updates or reads the plain text displayed by an HTML element.
45. `}`
   Explanation: Closes the current JavaScript block.
46. ``
   Explanation: Blank line separates code sections and improves readability.
47. `document.querySelectorAll(".nav").forEach(function (button) {`
   Explanation: Finds an HTML element so JavaScript can read or update it.
48. `    button.onclick = function () { showView(button.dataset.view); };`
   Explanation: Executes a JavaScript statement.
49. `});`
   Explanation: Executes a JavaScript statement.
50. ``
   Explanation: Blank line separates code sections and improves readability.
51. `function feeBadge(fee) {`
   Explanation: Declares a reusable JavaScript function; async allows it to wait for asynchronous operations.
52. `    return '<span class="fee ' + (fee === "Paid" ? "Paid" : "Pending") + '">' + safe(fee) + '</span>';`
   Explanation: Returns a result to the code that called this function.
53. `}`
   Explanation: Closes the current JavaScript block.
54. ``
   Explanation: Blank line separates code sections and improves readability.
55. `function studentRow(student, actions) {`
   Explanation: Declares a reusable JavaScript function; async allows it to wait for asynchronous operations.
56. `    let row = "<tr><td><b>" + safe(student.name) + "</b></td>"`
   Explanation: Declares a JavaScript variable or constant used by the browser interface.
57. `        + "<td>" + safe(student.usn) + "</td>"`
   Explanation: Supports the current browser interaction, data conversion or display operation.
58. `        + "<td>" + safe(student.course) + "</td>"`
   Explanation: Supports the current browser interaction, data conversion or display operation.
59. `        + "<td>" + safe(student.phone) + "</td>"`
   Explanation: Supports the current browser interaction, data conversion or display operation.
60. `        + "<td>" + safe(student.room || "Not allocated") + "</td>"`
   Explanation: Supports the current browser interaction, data conversion or display operation.
61. `        + "<td>" + feeBadge(student.fee) + "</td>";`
   Explanation: Executes a JavaScript statement.
62. ``
   Explanation: Blank line separates code sections and improves readability.
63. `    if (actions) {`
   Explanation: Checks a condition and chooses whether the following block should run.
64. `        row += '<td><button class="action" data-edit="' + safe(student.usn) + '">Edit</button>';`
   Explanation: Executes a JavaScript statement.
65. `        if (student.room) {`
   Explanation: Checks a condition and chooses whether the following block should run.
66. `            row += '<button class="action" data-vacate="' + safe(student.usn) + '">Vacate</button>';`
   Explanation: Executes a JavaScript statement.
67. `        } else {`
   Explanation: Opens a JavaScript block for a function, event handler, loop or condition.
68. `            row += '<button class="action" data-allocate="' + safe(student.usn) + '">Allocate</button>';`
   Explanation: Executes a JavaScript statement.
69. `        }`
   Explanation: Closes the current JavaScript block.
70. `        row += '<button class="action" data-delete="' + safe(student.usn) + '">Delete</button></td>';`
   Explanation: Executes a JavaScript statement.
71. `    }`
   Explanation: Closes the current JavaScript block.
72. `    return row + "</tr>";`
   Explanation: Returns a result to the code that called this function.
73. `}`
   Explanation: Closes the current JavaScript block.
74. ``
   Explanation: Blank line separates code sections and improves readability.
75. `function renderStudents() {`
   Explanation: Declares a reusable JavaScript function; async allows it to wait for asynchronous operations.
76. `    const term = byId("search").value.toLowerCase();`
   Explanation: Declares a JavaScript variable or constant used by the browser interface.
77. `    const fee = byId("fee-filter").value;`
   Explanation: Declares a JavaScript variable or constant used by the browser interface.
78. `    const filtered = students.filter(function (student) {`
   Explanation: Declares a JavaScript variable or constant used by the browser interface.
79. `        const details = [student.name, student.usn, student.course, student.room].join(" ").toLowerCase();`
   Explanation: Declares a JavaScript variable or constant used by the browser interface.
80. `        return details.includes(term) && (!fee || student.fee === fee);`
   Explanation: Returns a result to the code that called this function.
81. `    });`
   Explanation: Executes a JavaScript statement.
82. `    byId("student-rows").innerHTML = filtered.map(function (student) {`
   Explanation: Updates the HTML content displayed inside the selected element.
83. `        return studentRow(student, true);`
   Explanation: Returns a result to the code that called this function.
84. `    }).join("") || '<tr><td colspan="7">No matching students.</td></tr>';`
   Explanation: Executes a JavaScript statement.
85. `}`
   Explanation: Closes the current JavaScript block.
86. ``
   Explanation: Blank line separates code sections and improves readability.
87. `function renderRooms() {`
   Explanation: Declares a reusable JavaScript function; async allows it to wait for asynchronous operations.
88. `    byId("room-cards").innerHTML = rooms.map(function (room) {`
   Explanation: Updates the HTML content displayed inside the selected element.
89. `        const percent = room.capacity ? room.occupied / room.capacity * 100 : 0;`
   Explanation: Declares a JavaScript variable or constant used by the browser interface.
90. `        return '<article class="room-card"><h3>' + safe(room.roomNumber) + '</h3>'`
   Explanation: Returns a result to the code that called this function.
91. `            + '<p>' + safe(room.type) + '</p>'`
   Explanation: Supports the current browser interaction, data conversion or display operation.
92. `            + '<div class="bar"><span style="width:' + percent + '%"></span></div>'`
   Explanation: Supports the current browser interaction, data conversion or display operation.
93. `            + '<div class="room-meta"><span>Occupied beds</span><b>' + room.occupied + ' / ' + room.capacity + '</b></div>'`
   Explanation: Supports the current browser interaction, data conversion or display operation.
94. `            + '<div class="room-meta"><span>Available beds</span><b>' + room.available + '</b></div>'`
   Explanation: Supports the current browser interaction, data conversion or display operation.
95. `            + '<button class="action" data-room-delete="' + safe(room.roomNumber) + '">Remove room</button></article>';`
   Explanation: Executes a JavaScript statement.
96. `    }).join("") || '<article class="panel">No rooms added yet.</article>';`
   Explanation: Executes a JavaScript statement.
97. `}`
   Explanation: Closes the current JavaScript block.
98. ``
   Explanation: Blank line separates code sections and improves readability.
99. `async function refresh() {`
   Explanation: Declares a reusable JavaScript function; async allows it to wait for asynchronous operations.
100. `    const data = await Promise.all([api("/students"), api("/rooms"), api("/dashboard")]);`
   Explanation: Declares a JavaScript variable or constant used by the browser interface.
101. `    students = data[0];`
   Explanation: Executes a JavaScript statement.
102. `    rooms = data[1];`
   Explanation: Executes a JavaScript statement.
103. `    const totals = data[2];`
   Explanation: Declares a JavaScript variable or constant used by the browser interface.
104. ``
   Explanation: Blank line separates code sections and improves readability.
105. `    byId("s-students").textContent = totals.students;`
   Explanation: Updates or reads the plain text displayed by an HTML element.
106. `    byId("s-rooms").textContent = totals.rooms;`
   Explanation: Updates or reads the plain text displayed by an HTML element.
107. `    byId("s-occupied").textContent = totals.occupied;`
   Explanation: Updates or reads the plain text displayed by an HTML element.
108. `    byId("s-vacant").textContent = totals.vacant;`
   Explanation: Updates or reads the plain text displayed by an HTML element.
109. `    byId("pending").textContent = totals.pendingFees;`
   Explanation: Updates or reads the plain text displayed by an HTML element.
110. ``
   Explanation: Blank line separates code sections and improves readability.
111. `    byId("occupancy").innerHTML = rooms.map(function (room) {`
   Explanation: Updates the HTML content displayed inside the selected element.
112. `        const percent = room.capacity ? room.occupied / room.capacity * 100 : 0;`
   Explanation: Declares a JavaScript variable or constant used by the browser interface.
113. `        return '<div class="occupancy-row"><b>' + safe(room.roomNumber) + '</b>'`
   Explanation: Returns a result to the code that called this function.
114. `            + '<div class="bar"><span style="width:' + percent + '%"></span></div>'`
   Explanation: Supports the current browser interaction, data conversion or display operation.
115. `            + '<em>' + room.occupied + '/' + room.capacity + '</em></div>';`
   Explanation: Executes a JavaScript statement.
116. `    }).join("") || "No rooms added yet.";`
   Explanation: Executes a JavaScript statement.
117. ``
   Explanation: Blank line separates code sections and improves readability.
118. `    byId("recent").innerHTML = students.slice(-5).reverse().map(function (student) {`
   Explanation: Updates the HTML content displayed inside the selected element.
119. `        return '<tr><td><b>' + safe(student.name) + '</b></td><td>' + safe(student.usn)`
   Explanation: Returns a result to the code that called this function.
120. `            + '</td><td>' + safe(student.course) + '</td><td>'`
   Explanation: Supports the current browser interaction, data conversion or display operation.
121. `            + safe(student.room || "Not allocated") + '</td><td>' + feeBadge(student.fee) + '</td></tr>';`
   Explanation: Executes a JavaScript statement.
122. `    }).join("") || '<tr><td colspan="5">No students yet.</td></tr>';`
   Explanation: Executes a JavaScript statement.
123. ``
   Explanation: Blank line separates code sections and improves readability.
124. `    renderStudents();`
   Explanation: Executes a JavaScript statement.
125. `    renderRooms();`
   Explanation: Executes a JavaScript statement.
126. `}`
   Explanation: Closes the current JavaScript block.
127. ``
   Explanation: Blank line separates code sections and improves readability.
128. `function openForm(title, fields, values) {`
   Explanation: Declares a reusable JavaScript function; async allows it to wait for asynchronous operations.
129. `    byId("modal-title").textContent = title;`
   Explanation: Updates or reads the plain text displayed by an HTML element.
130. `    byId("fields").innerHTML = fields.map(function (field) {`
   Explanation: Updates the HTML content displayed inside the selected element.
131. `        let input;`
   Explanation: Declares a JavaScript variable or constant used by the browser interface.
132. `        if (field.options) {`
   Explanation: Checks a condition and chooses whether the following block should run.
133. `            input = '<select name="' + field.name + '">' + field.options.map(function (option) {`
   Explanation: Creates display output by processing each item in the array.
134. `                const selected = values && values[field.name] === option.value ? " selected" : "";`
   Explanation: Declares a JavaScript variable or constant used by the browser interface.
135. `                return '<option value="' + safe(option.value) + '"' + selected + '>' + safe(option.label) + '</option>';`
   Explanation: Returns a result to the code that called this function.
136. `            }).join("") + '</select>';`
   Explanation: Executes a JavaScript statement.
137. `        } else {`
   Explanation: Opens a JavaScript block for a function, event handler, loop or condition.
138. `            input = '<input name="' + field.name + '" placeholder="' + safe(field.placeholder || "")`
   Explanation: Supports the current browser interaction, data conversion or display operation.
139. `                + '" type="' + (field.type || "text") + '" value="'`
   Explanation: Supports the current browser interaction, data conversion or display operation.
140. `                + safe(values && values[field.name]) + '"' + (field.required ? " required" : "") + '>';`
   Explanation: Executes a JavaScript statement.
141. `        }`
   Explanation: Closes the current JavaScript block.
142. `        return '<div class="field ' + (field.full ? "full" : "") + '"><label>'`
   Explanation: Returns a result to the code that called this function.
143. `            + safe(field.label) + '</label>' + input + '</div>';`
   Explanation: Executes a JavaScript statement.
144. `    }).join("");`
   Explanation: Executes a JavaScript statement.
145. `    byId("modal").classList.remove("hidden");`
   Explanation: Uses a browser document or page property to connect the code to the interface.
146. `}`
   Explanation: Closes the current JavaScript block.
147. ``
   Explanation: Blank line separates code sections and improves readability.
148. `function closeForm() {`
   Explanation: Declares a reusable JavaScript function; async allows it to wait for asynchronous operations.
149. `    byId("modal").classList.add("hidden");`
   Explanation: Uses a browser document or page property to connect the code to the interface.
150. `}`
   Explanation: Closes the current JavaScript block.
151. `byId("close").onclick = closeForm;`
   Explanation: Uses a browser document or page property to connect the code to the interface.
152. `byId("cancel").onclick = closeForm;`
   Explanation: Uses a browser document or page property to connect the code to the interface.
153. `byId("search").oninput = renderStudents;`
   Explanation: Uses a browser document or page property to connect the code to the interface.
154. `byId("fee-filter").onchange = renderStudents;`
   Explanation: Uses a browser document or page property to connect the code to the interface.
155. ``
   Explanation: Blank line separates code sections and improves readability.
156. `byId("add-student").onclick = function () {`
   Explanation: Uses a browser document or page property to connect the code to the interface.
157. `    editingUsn = "";`
   Explanation: Executes a JavaScript statement.
158. `    const options = [{ value: "", label: "Not allocated" }];`
   Explanation: Declares a JavaScript variable or constant used by the browser interface.
159. `    rooms.forEach(function (room) {`
   Explanation: Runs the supplied operation once for each item in the array.
160. `        if (room.available > 0) options.push({ value: room.roomNumber, label: room.roomNumber + " - " + room.available + " beds free" });`
   Explanation: Checks a condition and chooses whether the following block should run.
161. `    });`
   Explanation: Executes a JavaScript statement.
162. `    openForm("Register student", [`
   Explanation: Supports the current browser interaction, data conversion or display operation.
163. `        { name: "usn", label: "USN", required: true },`
   Explanation: Supports the current browser interaction, data conversion or display operation.
164. `        { name: "name", label: "Full name", required: true },`
   Explanation: Supports the current browser interaction, data conversion or display operation.
165. `        { name: "course", label: "Course / Branch" },`
   Explanation: Supports the current browser interaction, data conversion or display operation.
166. `        { name: "phone", label: "Phone", type: "tel" },`
   Explanation: Supports the current browser interaction, data conversion or display operation.
167. `        { name: "room", label: "Room allocation", options: options },`
   Explanation: Supports the current browser interaction, data conversion or display operation.
168. `        { name: "fee", label: "Fee status", options: [{ value: "Pending", label: "Pending" }, { value: "Paid", label: "Paid" }] }`
   Explanation: Supports the current browser interaction, data conversion or display operation.
169. `    ]);`
   Explanation: Executes a JavaScript statement.
170. `};`
   Explanation: Closes the current JavaScript block.
171. ``
   Explanation: Blank line separates code sections and improves readability.
172. `byId("add-room").onclick = function () {`
   Explanation: Uses a browser document or page property to connect the code to the interface.
173. `    editingUsn = "";`
   Explanation: Executes a JavaScript statement.
174. `    openForm("Add room", [`
   Explanation: Supports the current browser interaction, data conversion or display operation.
175. `        { name: "roomNumber", label: "Room number", required: true },`
   Explanation: Supports the current browser interaction, data conversion or display operation.
176. `        { name: "type", label: "Room type", required: true, placeholder: "2 Sharing" },`
   Explanation: Supports the current browser interaction, data conversion or display operation.
177. `        { name: "capacity", label: "Bed capacity", required: true, type: "number" }`
   Explanation: Supports the current browser interaction, data conversion or display operation.
178. `    ]);`
   Explanation: Executes a JavaScript statement.
179. `};`
   Explanation: Closes the current JavaScript block.
180. ``
   Explanation: Blank line separates code sections and improves readability.
181. `byId("form").onsubmit = async function (event) {`
   Explanation: Uses a browser document or page property to connect the code to the interface.
182. `    event.preventDefault();`
   Explanation: Executes a JavaScript statement.
183. `    const values = Object.fromEntries(new FormData(event.target));`
   Explanation: Declares a JavaScript variable or constant used by the browser interface.
184. `    try {`
   Explanation: Starts a block whose errors can be handled by the following catch block.
185. `        if (values.roomNumber) {`
   Explanation: Checks a condition and chooses whether the following block should run.
186. `            await api("/rooms", "POST", values);`
   Explanation: Waits for the asynchronous request or operation to finish before continuing.
187. `            message("Room added");`
   Explanation: Executes a JavaScript statement.
188. `        } else if (editingUsn) {`
   Explanation: Checks a condition and chooses whether the following block should run.
189. `            delete values.usn;`
   Explanation: Executes a JavaScript statement.
190. `            await api("/students/" + encodeURIComponent(editingUsn), "PUT", values);`
   Explanation: Waits for the asynchronous request or operation to finish before continuing.
191. `            message("Student updated");`
   Explanation: Executes a JavaScript statement.
192. `        } else {`
   Explanation: Opens a JavaScript block for a function, event handler, loop or condition.
193. `            await api("/students", "POST", values);`
   Explanation: Waits for the asynchronous request or operation to finish before continuing.
194. `            message("Student registered");`
   Explanation: Executes a JavaScript statement.
195. `        }`
   Explanation: Closes the current JavaScript block.
196. `        closeForm();`
   Explanation: Executes a JavaScript statement.
197. `        await refresh();`
   Explanation: Waits for the asynchronous request or operation to finish before continuing.
198. `    } catch (error) {`
   Explanation: Opens a JavaScript block for a function, event handler, loop or condition.
199. `        message(error.message || "Could not save the record");`
   Explanation: Executes a JavaScript statement.
200. `    }`
   Explanation: Closes the current JavaScript block.
201. `};`
   Explanation: Closes the current JavaScript block.
202. ``
   Explanation: Blank line separates code sections and improves readability.
203. `document.addEventListener("click", async function (event) {`
   Explanation: Registers a handler so the browser can respond to the specified event.
204. `    const button = event.target;`
   Explanation: Declares a JavaScript variable or constant used by the browser interface.
205. `    try {`
   Explanation: Starts a block whose errors can be handled by the following catch block.
206. `        if (button.dataset.roomDelete && confirm("Remove room " + button.dataset.roomDelete + "? Only empty rooms can be removed.")) {`
   Explanation: Checks a condition and chooses whether the following block should run.
207. `            await api("/rooms/" + encodeURIComponent(button.dataset.roomDelete), "DELETE");`
   Explanation: Waits for the asynchronous request or operation to finish before continuing.
208. `            message("Room removed");`
   Explanation: Executes a JavaScript statement.
209. `            await refresh();`
   Explanation: Waits for the asynchronous request or operation to finish before continuing.
210. `        } else if (button.dataset.edit) {`
   Explanation: Checks a condition and chooses whether the following block should run.
211. `            const student = students.find(function (item) { return item.usn === button.dataset.edit; });`
   Explanation: Declares a JavaScript variable or constant used by the browser interface.
212. `            editingUsn = student.usn;`
   Explanation: Executes a JavaScript statement.
213. `            openForm("Update student", [`
   Explanation: Supports the current browser interaction, data conversion or display operation.
214. `                { name: "name", label: "Full name", required: true },`
   Explanation: Supports the current browser interaction, data conversion or display operation.
215. `                { name: "course", label: "Course" },`
   Explanation: Supports the current browser interaction, data conversion or display operation.
216. `                { name: "phone", label: "Phone" },`
   Explanation: Supports the current browser interaction, data conversion or display operation.
217. `                { name: "fee", label: "Fee status", options: [{ value: "Paid", label: "Paid" }, { value: "Pending", label: "Pending" }] }`
   Explanation: Supports the current browser interaction, data conversion or display operation.
218. `            ], student);`
   Explanation: Executes a JavaScript statement.
219. `        } else if (button.dataset.delete && confirm("Delete this student record?")) {`
   Explanation: Checks a condition and chooses whether the following block should run.
220. `            await api("/students/" + encodeURIComponent(button.dataset.delete), "DELETE");`
   Explanation: Waits for the asynchronous request or operation to finish before continuing.
221. `            message("Student deleted");`
   Explanation: Executes a JavaScript statement.
222. `            await refresh();`
   Explanation: Waits for the asynchronous request or operation to finish before continuing.
223. `        } else if (button.dataset.vacate && confirm("Vacate this room?")) {`
   Explanation: Checks a condition and chooses whether the following block should run.
224. `            await api("/students/" + encodeURIComponent(button.dataset.vacate) + "/vacate", "POST");`
   Explanation: Waits for the asynchronous request or operation to finish before continuing.
225. `            message("Room vacated");`
   Explanation: Executes a JavaScript statement.
226. `            await refresh();`
   Explanation: Waits for the asynchronous request or operation to finish before continuing.
227. `        } else if (button.dataset.allocate) {`
   Explanation: Checks a condition and chooses whether the following block should run.
228. `            const available = rooms.filter(function (room) { return room.available > 0; });`
   Explanation: Declares a JavaScript variable or constant used by the browser interface.
229. `            if (!available.length) { message("No rooms have free beds"); return; }`
   Explanation: Checks a condition and chooses whether the following block should run.
230. `            const choices = available.map(function (room) { return room.roomNumber; }).join(", ");`
   Explanation: Declares a JavaScript variable or constant used by the browser interface.
231. `            const room = prompt("Available rooms: " + choices);`
   Explanation: Declares a JavaScript variable or constant used by the browser interface.
232. `            if (room) {`
   Explanation: Checks a condition and chooses whether the following block should run.
233. `                await api("/students/" + encodeURIComponent(button.dataset.allocate) + "/allocate", "POST", { room: room.trim() });`
   Explanation: Waits for the asynchronous request or operation to finish before continuing.
234. `                message("Room allocated");`
   Explanation: Executes a JavaScript statement.
235. `                await refresh();`
   Explanation: Waits for the asynchronous request or operation to finish before continuing.
236. `            }`
   Explanation: Closes the current JavaScript block.
237. `        }`
   Explanation: Closes the current JavaScript block.
238. `    } catch (error) {`
   Explanation: Opens a JavaScript block for a function, event handler, loop or condition.
239. `        message(error.message || "Action could not be completed");`
   Explanation: Executes a JavaScript statement.
240. `    }`
   Explanation: Closes the current JavaScript block.
241. `});`
   Explanation: Executes a JavaScript statement.
242. ``
   Explanation: Blank line separates code sections and improves readability.
243. `if (location.hash === "#students" || location.hash === "#rooms") {`
   Explanation: Checks a condition and chooses whether the following block should run.
244. `    showView(location.hash.substring(1));`
   Explanation: Executes a JavaScript statement.
245. `}`
   Explanation: Closes the current JavaScript block.
246. ``
   Explanation: Blank line separates code sections and improves readability.
247. `refresh().catch(function () {`
   Explanation: Opens a JavaScript block for a function, event handler, loop or condition.
248. `    message("Cannot connect to Java. Start HostelServer and reload this page.");`
   Explanation: Executes a JavaScript statement.
249. `});`
   Explanation: Executes a JavaScript statement.
