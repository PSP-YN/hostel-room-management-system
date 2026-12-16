# Line-by-Line Java Source Code Explanation

This guide follows the current Java source files for the core data classes and the simple console version. The browser server is explained by method in `WEB-UI-AND-SERVER-EXPLANATION.md`.

## Student.java

Source file: `src/Student.java`

1. `public class Student {`
   Explanation: Declares a public class. The filename matches this class name.
2. `    private String usn;`
   Explanation: Declares a private field. It stores object data and supports encapsulation.
3. `    private String name;`
   Explanation: Declares a private field. It stores object data and supports encapsulation.
4. `    private String course;`
   Explanation: Declares a private field. It stores object data and supports encapsulation.
5. `    private String phone;`
   Explanation: Declares a private field. It stores object data and supports encapsulation.
6. `    private String roomNumber;`
   Explanation: Declares a private field. It stores object data and supports encapsulation.
7. `    private String fee;`
   Explanation: Declares a private field. It stores object data and supports encapsulation.
8. ``
   Explanation: Blank line separates code sections and improves readability.
9. `    public Student(String usn, String name, String course) {`
   Explanation: Constructor. It runs when a new object is created and sets its starting values.
10. `        this(usn, name, course, "", "Pending");`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
11. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
12. ``
   Explanation: Blank line separates code sections and improves readability.
13. `    public Student(String usn, String name, String course, String phone, String fee) {`
   Explanation: Constructor. It runs when a new object is created and sets its starting values.
14. `        this.usn = usn;`
   Explanation: Stores a supplied value in a field of the current object. `this` means this object.
15. `        this.name = name;`
   Explanation: Stores a supplied value in a field of the current object. `this` means this object.
16. `        this.course = course;`
   Explanation: Stores a supplied value in a field of the current object. `this` means this object.
17. `        this.phone = phone;`
   Explanation: Stores a supplied value in a field of the current object. `this` means this object.
18. `        this.fee = fee;`
   Explanation: Stores a supplied value in a field of the current object. `this` means this object.
19. `        this.roomNumber = "";`
   Explanation: Stores a supplied value in a field of the current object. `this` means this object.
20. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
21. ``
   Explanation: Blank line separates code sections and improves readability.
22. `    public String getUsn() { return usn; }`
   Explanation: This line is part of the operation in the current method.
23. `    public String getName() { return name; }`
   Explanation: This line is part of the operation in the current method.
24. `    public String getCourse() { return course; }`
   Explanation: This line is part of the operation in the current method.
25. `    public String getPhone() { return phone; }`
   Explanation: This line is part of the operation in the current method.
26. `    public String getRoomNumber() { return roomNumber; }`
   Explanation: This line is part of the operation in the current method.
27. `    public String getFee() { return fee; }`
   Explanation: This line is part of the operation in the current method.
28. ``
   Explanation: Blank line separates code sections and improves readability.
29. `    public void setName(String name) { this.name = name; }`
   Explanation: This line is part of the operation in the current method.
30. `    public void setCourse(String course) { this.course = course; }`
   Explanation: This line is part of the operation in the current method.
31. `    public void setPhone(String phone) { this.phone = phone; }`
   Explanation: This line is part of the operation in the current method.
32. `    public void setFee(String fee) { this.fee = fee; }`
   Explanation: This line is part of the operation in the current method.
33. `    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }`
   Explanation: This line is part of the operation in the current method.
34. ``
   Explanation: Blank line separates code sections and improves readability.
35. `    public void display() {`
   Explanation: Prints the object's details.
36. `        System.out.println(usn + "\t" + name + "\t" + course + "\t" + roomNumber);`
   Explanation: Displays a prompt or message in the console.
37. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
38. `}`
   Explanation: Closes the current method, class, loop or conditional block.

## Room.java

Source file: `src/Room.java`

1. `public class Room {`
   Explanation: Declares a public class. The filename matches this class name.
2. `    private String roomNumber;`
   Explanation: Declares a private field. It stores object data and supports encapsulation.
3. `    private String type;`
   Explanation: Declares a private field. It stores object data and supports encapsulation.
4. `    private int capacity;`
   Explanation: Declares a private field. It stores object data and supports encapsulation.
5. `    private int occupied;`
   Explanation: Declares a private field. It stores object data and supports encapsulation.
6. ``
   Explanation: Blank line separates code sections and improves readability.
7. `    public Room(String roomNumber, int capacity) {`
   Explanation: Constructor. It runs when a new object is created and sets its starting values.
8. `        this(roomNumber, "Standard", capacity);`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
9. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
10. ``
   Explanation: Blank line separates code sections and improves readability.
11. `    public Room(String roomNumber, String type, int capacity) {`
   Explanation: Constructor. It runs when a new object is created and sets its starting values.
12. `        this.roomNumber = roomNumber;`
   Explanation: Stores a supplied value in a field of the current object. `this` means this object.
13. `        this.type = type;`
   Explanation: Stores a supplied value in a field of the current object. `this` means this object.
14. `        this.capacity = capacity;`
   Explanation: Stores a supplied value in a field of the current object. `this` means this object.
15. `        this.occupied = 0;`
   Explanation: Stores a supplied value in a field of the current object. `this` means this object.
16. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
17. ``
   Explanation: Blank line separates code sections and improves readability.
18. `    public String getRoomNumber() { return roomNumber; }`
   Explanation: This line is part of the operation in the current method.
19. `    public String getType() { return type; }`
   Explanation: This line is part of the operation in the current method.
20. `    public int getCapacity() { return capacity; }`
   Explanation: This line is part of the operation in the current method.
21. `    public int getOccupied() { return occupied; }`
   Explanation: This line is part of the operation in the current method.
22. `    public int getAvailable() { return capacity - occupied; }`
   Explanation: This line is part of the operation in the current method.
23. `    public boolean isAvailable() { return occupied < capacity; }`
   Explanation: This line is part of the operation in the current method.
24. ``
   Explanation: Blank line separates code sections and improves readability.
25. `    public void allocateRoom() {`
   Explanation: Checks the student and room, then allocates a free bed.
26. `        if (isAvailable()) occupied++;`
   Explanation: Checks a condition and runs this block only when the condition is true.
27. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
28. ``
   Explanation: Blank line separates code sections and improves readability.
29. `    public void addStudent() { allocateRoom(); }`
   Explanation: This line is part of the operation in the current method.
30. ``
   Explanation: Blank line separates code sections and improves readability.
31. `    public void vacateRoom() {`
   Explanation: Reduces occupancy only when the room has an occupant.
32. `        if (occupied > 0) occupied--;`
   Explanation: Checks a condition and runs this block only when the condition is true.
33. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
34. ``
   Explanation: Blank line separates code sections and improves readability.
35. `    public void display() {`
   Explanation: Prints the object's details.
36. `        System.out.println(roomNumber + "\t" + capacity + "\t" + occupied`
   Explanation: Displays a prompt or message in the console.
37. `                + "\t" + getAvailable());`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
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
   Explanation: Declares a public class. The filename matches this class name.
5. ``
   Explanation: Blank line separates code sections and improves readability.
6. `    static ArrayList<Student> students = new ArrayList<Student>();`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
7. `    static ArrayList<Room> rooms = new ArrayList<Room>();`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
8. `    static Scanner sc = new Scanner(System.in);`
   Explanation: Creates a Scanner to read input typed by the user.
9. ``
   Explanation: Blank line separates code sections and improves readability.
10. `    public static void main(String[] args) {`
   Explanation: This is the starting method. Java begins running the program here.
11. `        int choice;`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
12. ``
   Explanation: Blank line separates code sections and improves readability.
13. `        do {`
   Explanation: Starts a do-while loop. Its body runs at least once.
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
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
24. ``
   Explanation: Blank line separates code sections and improves readability.
25. `            switch (choice) {`
   Explanation: Selects an operation based on the value of the expression.
26. `                case 1:`
   Explanation: Begins the matching switch option.
27. `                    addStudent();`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
28. `                    break;`
   Explanation: Exits the current switch case or loop.
29. `                case 2:`
   Explanation: Begins the matching switch option.
30. `                    addRoom();`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
31. `                    break;`
   Explanation: Exits the current switch case or loop.
32. `                case 3:`
   Explanation: Begins the matching switch option.
33. `                    allocateRoom();`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
34. `                    break;`
   Explanation: Exits the current switch case or loop.
35. `                case 4:`
   Explanation: Begins the matching switch option.
36. `                    displayStudents();`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
37. `                    break;`
   Explanation: Exits the current switch case or loop.
38. `                case 5:`
   Explanation: Begins the matching switch option.
39. `                    displayRooms();`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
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
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
48. ``
   Explanation: Blank line separates code sections and improves readability.
49. `        sc.close();`
   Explanation: Closes the Scanner after input is no longer needed.
50. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
51. ``
   Explanation: Blank line separates code sections and improves readability.
52. `    static int readNumber() {`
   Explanation: Reads an integer from the keyboard and handles non-numeric input.
53. `        while (!sc.hasNextInt()) {`
   Explanation: Repeats the block while the condition remains true.
54. `            System.out.print("Enter a valid number: ");`
   Explanation: Displays a prompt or message in the console.
55. `            sc.next();`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
56. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
57. `        int number = sc.nextInt();`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
58. `        sc.nextLine();`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
59. `        return number;`
   Explanation: Returns a result to the calling method and ends this method.
60. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
61. ``
   Explanation: Blank line separates code sections and improves readability.
62. `    static void addStudent() {`
   Explanation: Calls the room allocation method to add one occupant.
63. `        System.out.print("Enter student USN: ");`
   Explanation: Displays a prompt or message in the console.
64. `        String usn = sc.nextLine().trim();`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
65. ``
   Explanation: Blank line separates code sections and improves readability.
66. `        if (usn.isEmpty() || findStudent(usn) != null) {`
   Explanation: Checks a condition and runs this block only when the condition is true.
67. `            System.out.println("Invalid or duplicate USN.");`
   Explanation: Displays a prompt or message in the console.
68. `            return;`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
69. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
70. ``
   Explanation: Blank line separates code sections and improves readability.
71. `        System.out.print("Enter student name: ");`
   Explanation: Displays a prompt or message in the console.
72. `        String name = sc.nextLine().trim();`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
73. ``
   Explanation: Blank line separates code sections and improves readability.
74. `        System.out.print("Enter course: ");`
   Explanation: Displays a prompt or message in the console.
75. `        String course = sc.nextLine().trim();`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
76. ``
   Explanation: Blank line separates code sections and improves readability.
77. `        if (name.isEmpty() || course.isEmpty()) {`
   Explanation: Checks a condition and runs this block only when the condition is true.
78. `            System.out.println("Name and course cannot be empty.");`
   Explanation: Displays a prompt or message in the console.
79. `            return;`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
80. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
81. ``
   Explanation: Blank line separates code sections and improves readability.
82. `        students.add(new Student(usn, name, course));`
   Explanation: Adds the new object to the corresponding ArrayList.
83. `        System.out.println("Student added successfully.");`
   Explanation: Displays a prompt or message in the console.
84. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
85. ``
   Explanation: Blank line separates code sections and improves readability.
86. `    static void addRoom() {`
   Explanation: Reads and validates room details, then adds a Room object to the list.
87. `        System.out.print("Enter room number: ");`
   Explanation: Displays a prompt or message in the console.
88. `        String roomNumber = sc.nextLine().trim();`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
89. ``
   Explanation: Blank line separates code sections and improves readability.
90. `        if (roomNumber.isEmpty() || findRoom(roomNumber) != null) {`
   Explanation: Checks a condition and runs this block only when the condition is true.
91. `            System.out.println("Invalid or duplicate room number.");`
   Explanation: Displays a prompt or message in the console.
92. `            return;`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
93. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
94. ``
   Explanation: Blank line separates code sections and improves readability.
95. `        System.out.print("Enter room capacity: ");`
   Explanation: Displays a prompt or message in the console.
96. `        int capacity = readNumber();`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
97. ``
   Explanation: Blank line separates code sections and improves readability.
98. `        if (capacity <= 0) {`
   Explanation: Checks a condition and runs this block only when the condition is true.
99. `            System.out.println("Capacity must be greater than zero.");`
   Explanation: Displays a prompt or message in the console.
100. `            return;`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
101. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
102. ``
   Explanation: Blank line separates code sections and improves readability.
103. `        rooms.add(new Room(roomNumber, capacity));`
   Explanation: Adds the new object to the corresponding ArrayList.
104. `        System.out.println("Room added successfully.");`
   Explanation: Displays a prompt or message in the console.
105. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
106. ``
   Explanation: Blank line separates code sections and improves readability.
107. `    static void allocateRoom() {`
   Explanation: Checks the student and room, then allocates a free bed.
108. `        System.out.print("Enter student USN: ");`
   Explanation: Displays a prompt or message in the console.
109. `        String usn = sc.nextLine().trim();`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
110. ``
   Explanation: Blank line separates code sections and improves readability.
111. `        System.out.print("Enter room number: ");`
   Explanation: Displays a prompt or message in the console.
112. `        String roomNumber = sc.nextLine().trim();`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
113. ``
   Explanation: Blank line separates code sections and improves readability.
114. `        Student student = findStudent(usn);`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
115. `        Room room = findRoom(roomNumber);`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
116. ``
   Explanation: Blank line separates code sections and improves readability.
117. `        if (student == null) {`
   Explanation: Checks a condition and runs this block only when the condition is true.
118. `            System.out.println("Student not found.");`
   Explanation: Displays a prompt or message in the console.
119. `        } else if (room == null) {`
   Explanation: Checks a condition and runs this block only when the condition is true.
120. `            System.out.println("Room not found.");`
   Explanation: Displays a prompt or message in the console.
121. `        } else if (!student.getRoomNumber().equals("Not Allocated")) {`
   Explanation: Checks a condition and runs this block only when the condition is true.
122. `            System.out.println("This student already has a room.");`
   Explanation: Displays a prompt or message in the console.
123. `        } else if (!room.isAvailable()) {`
   Explanation: Checks a condition and runs this block only when the condition is true.
124. `            System.out.println("This room is full.");`
   Explanation: Displays a prompt or message in the console.
125. `        } else {`
   Explanation: Runs this block when the previous if condition was false.
126. `            room.allocateRoom();`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
127. `            student.setRoomNumber(room.getRoomNumber());`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
128. `            System.out.println("Room allocated successfully.");`
   Explanation: Displays a prompt or message in the console.
129. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
130. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
131. ``
   Explanation: Blank line separates code sections and improves readability.
132. `    static Student findStudent(String usn) {`
   Explanation: Searches the students list and returns the matching Student object.
133. `        for (Student student : students) {`
   Explanation: Repeats the block for each item or required loop step.
134. `            if (student.getUsn().equalsIgnoreCase(usn)) {`
   Explanation: Checks a condition and runs this block only when the condition is true.
135. `                return student;`
   Explanation: Returns a result to the calling method and ends this method.
136. `            }`
   Explanation: Closes the current method, class, loop or conditional block.
137. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
138. `        return null;`
   Explanation: Returns a result to the calling method and ends this method.
139. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
140. ``
   Explanation: Blank line separates code sections and improves readability.
141. `    static Room findRoom(String roomNumber) {`
   Explanation: Searches the rooms list and returns the matching Room object.
142. `        for (Room room : rooms) {`
   Explanation: Repeats the block for each item or required loop step.
143. `            if (room.getRoomNumber().equalsIgnoreCase(roomNumber)) {`
   Explanation: Checks a condition and runs this block only when the condition is true.
144. `                return room;`
   Explanation: Returns a result to the calling method and ends this method.
145. `            }`
   Explanation: Closes the current method, class, loop or conditional block.
146. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
147. `        return null;`
   Explanation: Returns a result to the calling method and ends this method.
148. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
149. ``
   Explanation: Blank line separates code sections and improves readability.
150. `    static void displayStudents() {`
   Explanation: Prints all student records.
151. `        System.out.println("\nUSN\tName\tCourse\tRoom Number");`
   Explanation: Displays a prompt or message in the console.
152. `        for (Student student : students) {`
   Explanation: Repeats the block for each item or required loop step.
153. `            student.display();`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
154. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
155. `        if (students.isEmpty()) {`
   Explanation: Checks a condition and runs this block only when the condition is true.
156. `            System.out.println("No students added.");`
   Explanation: Displays a prompt or message in the console.
157. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
158. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
159. ``
   Explanation: Blank line separates code sections and improves readability.
160. `    static void displayRooms() {`
   Explanation: Prints all room records and occupancy.
161. `        System.out.println("\nRoom\tCapacity\tOccupied\tAvailable");`
   Explanation: Displays a prompt or message in the console.
162. `        for (Room room : rooms) {`
   Explanation: Repeats the block for each item or required loop step.
163. `            room.display();`
   Explanation: Executes this statement. The semicolon marks the end of a Java statement.
164. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
165. `        if (rooms.isEmpty()) {`
   Explanation: Checks a condition and runs this block only when the condition is true.
166. `            System.out.println("No rooms added.");`
   Explanation: Displays a prompt or message in the console.
167. `        }`
   Explanation: Closes the current method, class, loop or conditional block.
168. `    }`
   Explanation: Closes the current method, class, loop or conditional block.
169. `}`
   Explanation: Closes the current method, class, loop or conditional block.
