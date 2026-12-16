from pathlib import Path
ROOT=Path(__file__).resolve().parents[1]
files=['src/Student.java','src/Room.java','src/HostelManagement.java','src/HostelServer.java','web/index.html','web/css/style.css','web/js/app.js']
methods={
'main':'Starts the application or server. Java begins execution here.',
'handleRequest':'Checks the browser URL and HTTP method, then calls the matching operation.',
'addStudent':'Reads student form values, checks required fields and duplicate USN, then creates a Student object.',
'addRoom':'Reads room details, checks duplicate room number and positive capacity, then creates a Room object.',
'deleteRoom':'Finds a room and removes it only when it has no occupied beds and no student refers to it.',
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
 if filename.endswith('.html'):
  if s.startswith('<!DOCTYPE'):return 'Declares the HTML document type so the browser uses modern HTML standards.'
  if s.startswith('</'):return 'Closes the current HTML element.'
  if s.startswith('<html'):return 'Starts the root HTML element.'
  if s.startswith('<head'):return 'Starts the document metadata section.'
  if s.startswith('<meta'):return 'Provides browser or document metadata such as character encoding or viewport size.'
  if s.startswith('<title'):return 'Sets the title shown in the browser tab.'
  if s.startswith('<link'):return 'Loads an external resource such as the CSS stylesheet.'
  if s.startswith('<script'):return 'Loads the JavaScript file that adds browser behaviour.'
  if s.startswith('<body'):return 'Starts the visible page content.'
  if s.startswith('<button'):return 'Creates a button that the JavaScript can respond to.'
  if s.startswith('<input'):return 'Creates a form input for user-entered data or a search/filter value.'
  if s.startswith('<form'):return 'Groups input controls that are submitted together.'
  if s.startswith('<label'):return 'Displays the description of a form field.'
  if s.startswith('<select'):return 'Creates a drop-down selection control.'
  if s.startswith('<option'):return 'Defines one choice inside a drop-down list.'
  if s.startswith('<table'):return 'Starts a table for displaying structured records.'
  if s.startswith('<th'):return 'Defines a table heading cell.'
  if s.startswith('<td'):return 'Defines a table data cell.'
  if s.startswith('<tr'):return 'Defines one table row.'
  if s.startswith('<section'):return 'Groups a related page section or dashboard view.'
  if s.startswith('<div'):return 'Creates a container used to group and position page elements.'
  if s.startswith('<h1') or s.startswith('<h2') or s.startswith('<h3'):return 'Displays a heading at the corresponding HTML heading level.'
  if s.startswith('<p'):return 'Displays a paragraph of text.'
  if s.startswith('<span'):return 'Creates an inline element for styling or displaying a small value.'
  if s.startswith('<aside'):return 'Defines a supporting or side navigation region.'
  if s.startswith('<main'):return 'Marks the main content area of the page.'
  if s.startswith('<header'):return 'Defines the header area of the page or a section.'
  if s.startswith('<nav'):return 'Defines the navigation controls.'
  if s.startswith('<footer'):return 'Defines footer content.'
  if s.startswith('<small'):return 'Displays supporting text in a smaller style.'
  if s.startswith('<strong') or s.startswith('<b'):return 'Emphasizes important text.'
  return 'Defines an HTML element or text node in the page structure.'
 if filename.endswith('.css'):
  if s.startswith('/*') or s.startswith('*') or s.startswith('*/'):return 'CSS comment or comment continuation describing the styles below.'
  if s.startswith('@media'):return 'Starts a responsive CSS rule that applies only when the media condition matches.'
  if s.endswith('{'):return 'Starts the style rule for the selector shown on this line.'
  if s=='}':return 'Ends the current CSS style rule.'
  if ':' in s and s.endswith(';'):
   prop=s.split(':',1)[0].strip(); return 'Sets the CSS '+prop+' property for the current selector.'
  return 'Contributes to the CSS layout, visual appearance or responsive behaviour.'
 if filename.endswith('.js'):
  if s.startswith('//'):return 'Comment explaining the JavaScript code that follows.'
  if s.startswith(('let ','const ','var ')):return 'Declares a JavaScript variable or constant used by the browser interface.'
  if s.startswith(('async function ','function ')):return 'Declares a reusable JavaScript function; async allows it to wait for asynchronous operations.'
  if s.startswith('if ' ) or s.startswith('if(') or s.startswith('} else if'):return 'Checks a condition and chooses whether the following block should run.'
  if s.startswith('else'):return 'Runs when the previous condition was not satisfied.'
  if 'addEventListener' in s:return 'Registers a handler so the browser can respond to the specified event.'
  if 'querySelector' in s or 'getElementById' in s:return 'Finds an HTML element so JavaScript can read or update it.'
  if 'fetch(' in s:return 'Sends an HTTP request from the browser to the Java server.'
  if 'await ' in s:return 'Waits for the asynchronous request or operation to finish before continuing.'
  if 'innerHTML' in s:return 'Updates the HTML content displayed inside the selected element.'
  if 'textContent' in s:return 'Updates or reads the plain text displayed by an HTML element.'
  if '.map(' in s:return 'Creates display output by processing each item in the array.'
  if '.filter(' in s:return 'Creates a new array containing only the items that satisfy the condition.'
  if '.forEach(' in s:return 'Runs the supplied operation once for each item in the array.'
  if 'return ' in s:return 'Returns a result to the code that called this function.'
  if s.startswith('try'):return 'Starts a block whose errors can be handled by the following catch block.'
  if s.startswith('catch'):return 'Handles an error raised by the related try block.'
  if s.startswith('document.') or s.startswith('location.') or s.startswith('byId('):return 'Uses a browser document or page property to connect the code to the interface.'
  if s.endswith('{'):return 'Opens a JavaScript block for a function, event handler, loop or condition.'
  if s=='}' or s=='};':return 'Closes the current JavaScript block.'
  if s.endswith(';'):return 'Executes a JavaScript statement.'
  return 'Supports the current browser interaction, data conversion or display operation.'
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

out=['# Full Line-by-Line Code Explanation — Java and Web UI','',
'This guide explains every line in the four Java source files and the three browser files (HTML, CSS and JavaScript). The separate web explanation gives the overall architecture and request flow.','']
for filename in files:
 path=ROOT/filename
 out += [f'## {path.name}','',f'Source file: `{filename}`','']
 for number,line in enumerate(path.read_text().splitlines(),1):
  out += [f'{number}. `{line}`',f'   Explanation: {explain(line,filename)}']
 out.append('')
(ROOT/'docs/LINE-BY-LINE-EXPLANATION.md').write_text('\n'.join(out))
print('Explained source lines:',sum(len((ROOT/f).read_text().splitlines()) for f in files))
