from pathlib import Path
ROOT=Path(__file__).resolve().parents[1]
files=['src/Student.java','src/Room.java','src/HostelManagement.java','src/HostelServer.java']
methods={
'main':'Starts the application or server. Java begins execution here.',
'handleRequest':'Checks the browser URL and HTTP method, then calls the matching operation.',
'addStudent':'Reads student form values, checks required fields and duplicate USN, then creates a Student object.',
'addRoom':'Reads room details, checks duplicate room number and positive capacity, then creates a Room object.',
'studentAction':'Finds the requested student and handles update, delete, vacate or allocation actions.',
'allocate':'Checks the student and room, then assigns one free bed.',
'removeRoomSeat':'Decreases room occupancy and clears the student room value.',
'findStudent':'Searches the students ArrayList and returns a matching Student object.',
'findRoom':'Searches the rooms ArrayList and returns a matching Room object.',
'studentsJson':'Builds JSON text containing the student records for the browser.',
'roomsJson':'Builds JSON text containing the room records for the browser.',
'dashboardJson':'Calculates dashboard totals and returns them as JSON.',
'readForm':'Reads submitted form data and stores its values in a Map.',
'value':'Returns a form value after removing surrounding spaces.',
'feeValue':'Returns the supported fee status value.',
'decode':'Converts URL-encoded form text into normal text.',
'escape':'Escapes special characters before adding text to JSON.',
'sendFile':'Reads a local web file and sends it to the browser.',
'sendJson':'Sends JSON data to the browser.',
'sendError':'Sends an error status and message to the browser.',
'getUsn':'Returns the student USN.', 'getName':'Returns the student name.',
'getCourse':'Returns the student course.', 'getPhone':'Returns the student phone number.',
'getRoomNumber':'Returns the allocated room number.', 'getFee':'Returns the fee status.',
'setName':'Updates the student name.', 'setCourse':'Updates the student course.',
'setPhone':'Updates the student phone number.', 'setFee':'Updates the fee status.',
'setRoomNumber':'Updates the room number stored in the student object.',
'getType':'Returns the room type.', 'getCapacity':'Returns the maximum number of beds.',
'getOccupied':'Returns the number of occupied beds.', 'getAvailable':'Calculates the number of free beds.',
'isAvailable':'Checks whether the room has at least one free bed.',
'allocateRoom':'Increases occupied beds only if the room has free capacity.',
'vacateRoom':'Reduces occupied beds only when at least one bed is occupied.',
'display':'Prints the object details in the console.'}

def explain(line, filename):
 s=line.strip()
 if not s:return 'Blank line separates code sections and improves readability.'
 if s.startswith('package '):return 'Declares the Java package for this source file.'
 if s.startswith('import '):return 'Imports a Java class used by this source file.'
 if s.startswith('public class '):return 'Declares a public Java class. The filename matches this class name.'
 if s.startswith('private static final '):return 'Declares a class-level constant that cannot be reassigned.'
 if s.startswith('private static ArrayList'):return 'Creates a shared ArrayList to store objects while the program runs.'
 if s.startswith('static ArrayList'):return 'Creates an ArrayList used to store the project objects.'
 if s.startswith('static Scanner'):return 'Creates a Scanner to read input from the console.'
 if s.startswith('private String') or s.startswith('private int'):return 'Declares a private field that stores data inside the object.'
 if s.startswith('private static final ArrayList'):return 'Declares a shared collection used by the server.'
 if s.startswith(('public Student(','public Room(')):return 'Constructor. It runs when an object is created and assigns its initial values.'
 if s.startswith('this.') and '=' in s:return 'Stores a value in a field of the current object. `this` refers to the current object.'
 if s.startswith(('public ','private ','static ')) and '(' in s and s.endswith('{'):
  name=s.split('(')[0].split()[-1]
  if filename.endswith('HostelManagement.java') and name == 'allocateRoom':
   return 'Coordinates room allocation: reads the student and room identifiers, checks both records and validates availability before updating them.'
  return methods.get(name,'Declares a method. Its name and parameters describe the operation it performs.')
 if s.startswith(('if ','if(','} else if','else if')):return 'Checks a condition. The block runs only when the condition is true.'
 if s=='else {' or s.startswith('} else {'):return 'Runs this block when the previous if condition was false.'
 if s.startswith('for '):return 'Repeats the block for each item in the collection or each loop step.'
 if s.startswith('while '):return 'Repeats the block while the condition remains true.'
 if s.startswith('do {'):return 'Starts a do-while loop. The block runs at least once.'
 if s.startswith('switch '):return 'Selects an operation based on the value being checked.'
 if s.startswith('case '):return 'Begins the matching switch option.'
 if s.startswith('default:'):return 'Runs when none of the switch cases match.'
 if s.startswith('return '):return 'Returns a value to the calling method and ends this method.'
 if s=='break;':return 'Exits the current switch case or loop.'
 if s.startswith('throw '):return 'Raises an exception to report that the operation cannot continue normally.'
 if s.startswith('catch '):return 'Handles an exception thrown inside the related try block.'
 if s.startswith('try {'):return 'Starts a block in which an operation may throw an exception.'
 if s.startswith('System.out.print'):return 'Displays a prompt or message in the console.'
 if 'students.add(' in s or 'rooms.add(' in s:return 'Adds the object to the corresponding ArrayList.'
 if 'new Student(' in s or 'new Room(' in s:return 'Creates a new object by calling its constructor.'
 if 'equalsIgnoreCase' in s:return 'Compares two strings without treating uppercase and lowercase as different.'
 if 'isEmpty()' in s:return 'Checks whether the string or collection contains no value or items.'
 if '++' in s:return 'Increases the numeric value by one.'
 if 'sendResponseHeaders' in s:return 'Sends the HTTP response status and content length to the browser.'
 if 'getResponseBody' in s:return 'Gets the output stream used to send the response body.'
 if 'getRequestBody' in s:return 'Gets the data submitted by the browser.'
 if s=='}':return 'Closes the current method, class, loop or conditional block.'
 if s.endswith('{'):return 'Opens a code block for a method or control statement.'
 if s.endswith(';'):return 'Executes this Java statement. The semicolon marks its end.'
 return 'This line contributes to the current operation in the method.'

out=['# Line-by-Line Java Source Code Explanation','',
'This guide explains every line in the Java source files. The browser interface files are explained separately in `WEB-UI-AND-SERVER-EXPLANATION.md`.','']
for filename in files:
 path=ROOT/filename
 out += [f'## {path.name}','',f'Source file: `{filename}`','']
 for number,line in enumerate(path.read_text().splitlines(),1):
  out += [f'{number}. `{line}`',f'   Explanation: {explain(line,filename)}']
 out.append('')
(ROOT/'docs/LINE-BY-LINE-EXPLANATION.md').write_text('\n'.join(out))
print('Explained source lines:',sum(len((ROOT/f).read_text().splitlines()) for f in files))
