from pathlib import Path
from reportlab.lib import colors
from reportlab.lib.enums import TA_LEFT
from reportlab.lib.pagesizes import A4
from reportlab.lib.styles import getSampleStyleSheet, ParagraphStyle
from reportlab.lib.units import cm
from reportlab.platypus import SimpleDocTemplate, Paragraph, Spacer, Table, TableStyle, PageBreak
from reportlab.pdfbase import pdfmetrics
from reportlab.pdfbase.ttfonts import TTFont
ROOT=Path(__file__).resolve().parents[1]
font='/usr/share/fonts/liberation-serif-fonts/LiberationSerif-Regular.ttf'
bold='/usr/share/fonts/liberation-serif-fonts/LiberationSerif-Bold.ttf'
pdfmetrics.registerFont(TTFont('NoteSerif',font)); pdfmetrics.registerFont(TTFont('NoteBold',bold))
styles=getSampleStyleSheet()
styles.add(ParagraphStyle(name='NoteTitle',fontName='NoteBold',fontSize=18,leading=22,textColor=colors.HexColor('#243447'),spaceAfter=10))
styles.add(ParagraphStyle(name='NoteHead',fontName='NoteBold',fontSize=13,leading=16,textColor=colors.HexColor('#B25916'),spaceBefore=8,spaceAfter=5))
styles.add(ParagraphStyle(name='NoteBody',fontName='NoteSerif',fontSize=10.5,leading=14,spaceAfter=4))
styles.add(ParagraphStyle(name='NoteSmall',fontName='NoteSerif',fontSize=9,leading=12,spaceAfter=3))
def p(s,style='NoteBody'):return Paragraph(s,styles[style])
def footer(c,d):
 c.saveState(); c.setFont('NoteSerif',8); c.setFillColor(colors.grey); c.drawRightString(19*cm,0.8*cm,str(d.page)); c.restoreState()
story=[p('HOSTEL ROOM MANAGEMENT SYSTEM','NoteTitle'),p('Short Notes for Project Demonstration — Preethan H K | 25VVCECSE0048'),
p('1. Project Summary','NoteHead'),p('A Java application with the HostelHub browser dashboard. It registers students, adds rooms, allocates beds, allows empty rooms to be removed and displays occupancy.'),
p('2. Main Components','NoteHead'),p('<b>Student.java:</b> stores USN, name, course, phone, room number and fee status.<br/><b>Room.java:</b> stores room number, room type, capacity and occupied beds.<br/><b>HostelServer.java:</b> starts the local Java HTTP server and handles browser requests.<br/><b>HostelManagement.java:</b> contains a small console version of the basic allocation logic.'),
p('3. Technologies','NoteHead'),p('Java — application logic and objects. HTML — dashboard structure. CSS — visual design. JavaScript — form actions and display updates. HttpServer — local browser connection. ArrayList — temporary in-memory storage. Room deletion is blocked while a room is occupied.'),
p('4. How the Application Works','NoteHead'),p('1. Start HostelServer.<br/>2. Open http://localhost:8080 in a browser.<br/>3. HTML displays the dashboard and CSS styles it.<br/>4. JavaScript sends a request when the user clicks a button or submits a form.<br/>5. Java updates Student and Room objects in ArrayLists.<br/>6. Java returns JSON data and the dashboard refreshes.'),
p('5. Room Allocation Logic','NoteHead'),p('1. Find the student using the USN.<br/>2. Check that the student has no existing room.<br/>3. Find the selected room.<br/>4. Check that at least one bed is available.<br/>5. Increase occupied beds and store the room number in the student object.<br/>6. Return the updated records to the browser.<br/><b>Room removal:</b> Java finds the room and deletes it only when no beds are occupied and no student refers to it.'),
p('6. Important Java Concepts','NoteHead'),p('Class — blueprint for objects. Object — instance of a class. Constructor — initializes an object. Encapsulation — private fields accessed through methods. ArrayList — resizable collection. Method — named block of code. if-else — performs validation and selects actions.'),PageBreak(),
p('EXECUTION AND VIVA REVISION','NoteTitle'),
p('7. Run on Fedora / Linux','NoteHead'),p('<font name="Courier">cd /home/psp/projects/Hostel-Room-Management-System<br/>./run.sh</font>'),p('Wait for the server-running message, then open <b>http://localhost:8080</b> in Chrome or Firefox. Keep the terminal open. Press Ctrl+C to stop the server.'),
p('8. Run in Eclipse','NoteHead'),p('Import the project using File → Import → Existing Projects into Workspace. Open `src/HostelServer.java`, right-click and select Run As → Java Application. Keep the Eclipse Console running and open http://localhost:8080 in a browser.'),
p('9. Suggested Demo Data','NoteHead'),p('Student: Preethan H K<br/>USN: 25VVCECSE0048<br/>Course: CSE<br/>Room: A101<br/>Room type: 2 Sharing<br/>Capacity: 2<br/>After one allocation: occupied = 1, available = 1.'),
p('10. Important Web Terms','NoteHead'),p('HTTP server — receives browser requests. localhost — the same computer. Port 8080 — local connection port. GET — retrieve data. POST — submit data or perform an action. PUT — update data. DELETE — remove data. JSON — structured text data. fetch() — sends requests from JavaScript to Java.'),
p('11. Limitations','NoteHead'),p('Records are stored in the Java server’s ArrayLists in RAM. They are cleared when the server stops or restarts. There is no database, login system or real payment processing. Fee status is a simple Paid/Pending field.'),
p('12. Questions Faculty May Ask','NoteHead'),p('<b>Why use ArrayList?</b> It can grow as records are added.<br/><b>Why private fields?</b> To protect object data through encapsulation.<br/><b>How is over-allocation prevented?</b> Java checks whether occupied beds are below capacity before allocating.<br/><b>Why use a server?</b> It connects the browser interface to the Java logic.<br/><b>Can an occupied room be deleted?</b> No. Vacate all assigned students first.<br/><b>Does it save data permanently?</b> No. The current version uses in-memory ArrayLists.'),
p('Full preparation: read `docs/VIVA-QUESTIONS.md`, `docs/LINE-BY-LINE-EXPLANATION.md`, `docs/WEB-UI-AND-SERVER-EXPLANATION.md` and `docs/EXECUTION-AND-DEMO-GUIDE.md`.','NoteSmall')]
out=ROOT/'output/HOSTEL_ROOM_MANAGEMENT_SYSTEM_SHORT_NOTES.pdf'
SimpleDocTemplate(str(out),pagesize=A4,rightMargin=1.8*cm,leftMargin=1.8*cm,topMargin=1.5*cm,bottomMargin=1.5*cm,title='Hostel Room Management System — Short Notes',author='Preethan H K').build(story,onFirstPage=footer,onLaterPages=footer)
print('Created',out)
