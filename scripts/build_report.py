from reportlab.lib import colors
from reportlab.lib.enums import TA_CENTER, TA_JUSTIFY, TA_LEFT
from reportlab.lib.pagesizes import A4
from reportlab.lib.styles import getSampleStyleSheet, ParagraphStyle
from reportlab.lib.units import cm
from reportlab.platypus import (SimpleDocTemplate, Paragraph, Spacer, Table, TableStyle,
                                PageBreak, Image, KeepTogether, Flowable)
from reportlab.pdfbase import pdfmetrics
from reportlab.pdfbase.ttfonts import TTFont
from PIL import Image as PILImage
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
OUT = ROOT / 'output'
SCREEN = OUT / 'screenshots'
PDF = OUT / 'HOSTEL_ROOM_MANAGEMENT_SYSTEM_REPORT.pdf'
font_regular = '/usr/share/fonts/liberation-serif-fonts/LiberationSerif-Regular.ttf'
font_bold = '/usr/share/fonts/liberation-serif-fonts/LiberationSerif-Bold.ttf'
if not Path(font_regular).exists():
    font_regular = '/usr/share/fonts/truetype/liberation2/LiberationSerif-Regular.ttf'
    font_bold = '/usr/share/fonts/truetype/liberation2/LiberationSerif-Bold.ttf'
pdfmetrics.registerFont(TTFont('ReportSerif', font_regular))
pdfmetrics.registerFont(TTFont('ReportSerif-Bold', font_bold))

NAVY = colors.HexColor('#243447')
ORANGE = colors.HexColor('#B25916')
LIGHT = colors.HexColor('#F2F4F6')
GRID = colors.HexColor('#C9CED4')

styles = getSampleStyleSheet()
styles.add(ParagraphStyle(name='BodyCustom', fontName='ReportSerif', fontSize=11.5, leading=17,
                          alignment=TA_JUSTIFY, spaceAfter=8))
styles.add(ParagraphStyle(name='SmallCustom', fontName='ReportSerif', fontSize=9.5, leading=13,
                          alignment=TA_JUSTIFY, spaceAfter=5))
styles.add(ParagraphStyle(name='MainHead', fontName='ReportSerif-Bold', fontSize=16, leading=20,
                          textColor=NAVY, spaceBefore=2, spaceAfter=12))
styles.add(ParagraphStyle(name='SubHead', fontName='ReportSerif-Bold', fontSize=14, leading=18,
                          textColor=ORANGE, spaceBefore=8, spaceAfter=7))
styles.add(ParagraphStyle(name='CenterTitle', fontName='ReportSerif-Bold', fontSize=18, leading=24,
                          alignment=TA_CENTER, textColor=NAVY, spaceAfter=8))
styles.add(ParagraphStyle(name='CenterBody', fontName='ReportSerif', fontSize=12, leading=18,
                          alignment=TA_CENTER, spaceAfter=7))
styles.add(ParagraphStyle(name='CaptionCustom', fontName='ReportSerif', fontSize=9, leading=12,
                          alignment=TA_CENTER, textColor=colors.HexColor('#555555'), spaceAfter=7))
styles.add(ParagraphStyle(name='TableCustom', fontName='ReportSerif', fontSize=9.5, leading=12))
styles.add(ParagraphStyle(name='TableHeadCustom', fontName='ReportSerif-Bold', fontSize=9.5, leading=12,
                          textColor=colors.white))

class FlowDiagram(Flowable):
    def __init__(self, width=16.5*cm, height=10.0*cm):
        Flowable.__init__(self); self.width=width; self.height=height
    def draw(self):
        c=self.canv; w=self.width; h=self.height
        boxes=[('START',0.86),('Open dashboard / select an action',0.70),('Submit student or room details',0.54),('Java validates the request',0.38),('Update Student / Room ArrayLists',0.22),('Refresh dashboard data',0.06)]
        bw=11.0*cm; bh=0.85*cm; x=(w-bw)/2
        for i,(label,yf) in enumerate(boxes):
            y=yf*h
            c.setFillColor(colors.HexColor('#F6F1EB') if i%2==0 else colors.HexColor('#EEF2F5'))
            c.setStrokeColor(ORANGE); c.roundRect(x,y,bw,bh,6,fill=1,stroke=1)
            c.setFont('ReportSerif-Bold' if i in (0,5) else 'ReportSerif',10)
            c.setFillColor(NAVY); c.drawCentredString(w/2,y+0.29*cm,label)
            if i < len(boxes)-1:
                c.setStrokeColor(NAVY); c.setLineWidth(1)
                c.line(w/2,y-0.08*cm,w/2,y-0.45*cm)
                c.line(w/2,y-0.45*cm,w/2-0.10*cm,y-0.32*cm)
                c.line(w/2,y-0.45*cm,w/2+0.10*cm,y-0.32*cm)
        c.setFont('ReportSerif',9); c.setFillColor(colors.HexColor('#555555'))
        c.drawCentredString(w/2,0.10*cm,'Room allocation additionally checks student, room and available bed capacity.')

def para(text, style='BodyCustom'):
    return Paragraph(text, styles[style])
def cell(text, head=False):
    return Paragraph(str(text), styles['TableHeadCustom' if head else 'TableCustom'])
def make_table(rows, widths, header=True):
    data=[]
    for ri,row in enumerate(rows): data.append([cell(v, header and ri==0) for v in row])
    t=Table(data,colWidths=widths,repeatRows=1 if header else 0,hAlign='LEFT')
    commands=[('GRID',(0,0),(-1,-1),0.5,GRID),('VALIGN',(0,0),(-1,-1),'MIDDLE'),
              ('LEFTPADDING',(0,0),(-1,-1),6),('RIGHTPADDING',(0,0),(-1,-1),6),
              ('TOPPADDING',(0,0),(-1,-1),6),('BOTTOMPADDING',(0,0),(-1,-1),6)]
    if header: commands.append(('BACKGROUND',(0,0),(-1,0),NAVY))
    for i in range(1 if header else 0,len(rows)):
        if i%2==0: commands.append(('BACKGROUND',(0,i),(-1,i),LIGHT))
    t.setStyle(TableStyle(commands)); return t

def footer(canvas, doc):
    canvas.saveState(); width,height=A4
    if doc.page>1:
        canvas.setStrokeColor(GRID); canvas.line(1.8*cm,1.35*cm,width-1.8*cm,1.35*cm)
        canvas.setFont('ReportSerif',9); canvas.setFillColor(colors.HexColor('#555555'))
        canvas.drawString(1.8*cm,0.9*cm,'Hostel Room Management System | VVCE, Mysuru')
        canvas.drawRightString(width-1.8*cm,0.9*cm,str(doc.page))
    canvas.restoreState()

def crop_screenshot(name, crop_name):
    source=SCREEN/name; target=SCREEN/crop_name
    im=PILImage.open(source).convert('RGB')
    # Keep the dashboard's top and central content while fitting two screenshots on one page.
    im.crop((0,0,im.width,min(im.height,650))).save(target,quality=92)
    return target

crop_screenshot('01-dashboard.png','report-dashboard.jpg')
crop_screenshot('02-students.png','report-students.jpg')
crop_screenshot('03-rooms.png','report-rooms.jpg')

doc=SimpleDocTemplate(str(PDF),pagesize=A4,rightMargin=1.8*cm,leftMargin=1.8*cm,
                      topMargin=1.65*cm,bottomMargin=1.75*cm,title='Hostel Room Management System',
                      author='Preethan H K')
story=[]
# Page 1 — cover
story += [Spacer(1,0.55*cm),para('VIDYAVARDHAKA COLLEGE OF ENGINEERING','CenterTitle'),
          para('(Autonomous institute affiliated to VTU, Belagavi)','CenterBody'),Spacer(1,0.2*cm),
          para('DEPARTMENT OF COMPUTER SCIENCE AND ENGINEERING','CenterTitle'),Spacer(1,0.65*cm),
          para('A Mini-Project Report on','CenterBody'),Spacer(1,0.25*cm),
          para('HOSTEL ROOM MANAGEMENT SYSTEM','CenterTitle'),Spacer(1,0.25*cm),
          para('Submitted in partial fulfilment of the requirement for the completion of<br/>Object Oriented Programming with Java of the III semester of<br/><b>BACHELOR OF ENGINEERING</b>','CenterBody'),
          Spacer(1,0.35*cm),para('Submitted by','CenterBody'),para('<b>Preethan H K</b><br/>USN: 25VVCECSE0048','CenterBody'),
          Spacer(1,0.25*cm)]
meta=[['Course Name','Course Code','CO','PO','PSO','SDG'],
      ['Object Oriented Programming with Java','1BCSOO307','CO3','PO3, PO5, PO8, PO9, PO11','PSO1','SDG 4 — Quality Education']]
story += [make_table(meta,[3.0*cm,2.1*cm,1.2*cm,4.0*cm,1.3*cm,3.1*cm]),Spacer(1,0.4*cm),
          para('Under the guidance of','CenterBody'),para('<b>Prof. Anusha K S</b><br/>Assistant Professor,<br/>Dept. of CSE, VVCE, Mysuru.','CenterBody'),
          Spacer(1,0.25*cm),para('Signature of Guide ____________________     Signature of HoD ____________________','CenterBody'),
          Spacer(1,0.2*cm),para('Name of Examiners: 1. ____________________  2. ____________________<br/>Signature with Date: ____________________','CenterBody'),PageBreak()]
# Page 2 — CIE marks
story += [para('CIE Marks Distribution','MainHead'),
          make_table([['PO','Description'],['PO3','Design / Development of Solutions'],['PO5','Engineering Tool Usage'],['PO8','Individual and Collaborative Teamwork'],['PO9','Communication'],['PO11','LifeLong Learning']],[2.2*cm,13.0*cm]),
          Spacer(1,0.45*cm),para('OEE / Mini Project Evaluation Pattern','SubHead'),
          make_table([['Parameter','Maximum Marks'],['Implementation of OOP concepts using Java to solve a chosen problem','4'],['Selection and use of tools','4'],['Collaboration and Contribution','4'],['Project Presentation','4'],['Learning Engagement','4'],['Total','20']],[12.8*cm,2.4*cm]),
          Spacer(1,0.5*cm),para('<b>Student:</b> Preethan H K &nbsp;&nbsp; <b>USN:</b> 25VVCECSE0048','BodyCustom'),
          para('<b>Course Outcome:</b> CO3 — Design and implement a Java-based solution, exploring tools and techniques for a real-time application.','BodyCustom'),PageBreak()]
# Page 3 — contents
story += [para('Table of Contents','MainHead'),
          make_table([['No.','Contents','Page No.'],['1','Introduction','4'],['2','Problem Statement','5'],['3','System Design (Architecture, Flow Diagram)','6–7'],['4','Output Screenshots','8–9'],['5','References','10']],[1.5*cm,11.3*cm,2.0*cm]),
          Spacer(1,0.8*cm),para('Formatting follows the supplied VVCE mini-project template: Times New Roman style, 12-point body text, 16-point main headings, 14-point subheadings, justified paragraphs, and CIE marks distribution on page 2.','SmallCustom'),PageBreak()]
# Page 4 — intro
story += [para('1. Introduction','MainHead'),
          para('The Hostel Room Management System is a Java application with a browser-based dashboard. It maintains student details, room details and room allocations. Users interact with the system through the HostelHub dashboard, while Java performs the data handling and room-allocation checks.'),
          para('1.1 Objectives','SubHead'),
          para('• Register students with USN, name, course and contact details.<br/>• Add hostel rooms with room type and bed capacity.<br/>• Allocate an available bed to a registered student.<br/>• Display student records, room occupancy and available beds.<br/>• Edit or delete student records and vacate an allocated room.<br/>• Add rooms and remove empty rooms; occupied rooms cannot be deleted.<br/>• Prevent duplicate registration and allocation beyond room capacity.'),
          para('1.2 Scope','SubHead'),
          para('The project is a local, single-user academic demonstration. The browser interface is built with HTML, CSS and JavaScript. A small Java HTTP server connects the browser to Java objects. Student and room records are stored in ArrayList collections while the server is running.'),
          para('1.3 Software Requirements','SubHead'),
          para('Programming language: Java. Required JDK: 11 or later. Development environment: Eclipse IDE or a terminal. Browser: any modern web browser. The application uses Java standard-library classes and does not require external Java libraries or a database.'),PageBreak()]
# Page 5 — problem
story += [para('2. Problem Statement','MainHead'),
          para('Hostel room allocation requires maintaining student identities, room identifiers, room types and available bed counts. Manual records can lead to duplicate student entries, duplicate room identifiers, incorrect occupancy counts or assigning more than one room to a student.'),
          para('The objective is to create a simple application that centralises these operations. The user enters information through the dashboard. Java checks the submitted details, updates the in-memory records and returns the result to the browser.'),
          para('2.1 Proposed Solution','SubHead'),
          para('The application stores Student objects in one ArrayList and Room objects in another. The Java server provides methods to register, search, update and delete student records, add rooms, remove empty rooms and allocate beds. The Room class checks its capacity before increasing its occupied-bed count.'),
          para('2.2 Functional Requirements','SubHead'),
          para('• Dashboard — shows total students, total rooms, occupied beds and available beds.<br/>• Student Management — register, search, edit and delete student records.<br/>• Room Management — add rooms, view capacity and occupancy, and remove empty rooms.<br/>• Allocation — assign a free bed, vacate a room and prevent over-allocation.<br/>• Fee Status — display a simple Paid or Pending value for each student.'),
          para('2.3 Validation Rules','SubHead'),
          para('A USN must be unique and cannot be blank. A room number must be unique. Room capacity must be positive. A student cannot receive a second room while already allocated. A room must exist and have an available bed before allocation. A room can be removed only when its occupied-bed count is zero and no student refers to it. Invalid requests return an error message without changing the records.'),PageBreak()]
# Page 6 — architecture
story += [para('3. System Design (Architecture, Flow Diagram)','MainHead'),
          para('3.1 System Architecture','SubHead'),
          make_table([['Component','Responsibility'],['HostelHub HTML','Defines the dashboard, forms, tables and navigation.'],['CSS stylesheet','Controls layout, colours, typography and responsive presentation.'],['JavaScript','Handles button actions, sends requests and refreshes the displayed records.'],['HostelServer','Receives browser requests, validates data and coordinates operations.'],['Student / Room','Represent student and room data as Java objects.'],['ArrayList collections','Store Student and Room objects while the server is running.']],[4.2*cm,11.0*cm]),
          para('3.2 Java Classes','SubHead'),
          para('<b>Student:</b> stores USN, name, course, phone, room number and fee status. Private fields are accessed through getters and setters.<br/><b>Room:</b> stores room number, room type, capacity and occupied count. It provides methods to check availability, allocate a bed and vacate a bed.<br/><b>HostelServer:</b> starts the local HTTP server, handles browser requests, searches records and performs registration, editing, deletion and allocation.<br/><b>HostelManagement:</b> retains a small console-based version of the core OOP allocation idea.'),
          para('3.3 Concepts Used','SubHead'),
          para('Classes, objects, constructors, encapsulation, private fields, getters, setters, ArrayList, methods, loops, if-else statements, HTTP request handling, HTML forms, CSS and JavaScript fetch requests.'),PageBreak()]
# Page 7 — flow and algorithm
story += [para('3. System Design — Flow Diagram and Algorithm','MainHead'),
          para('3.4 Application Flow','SubHead'),FlowDiagram(),
          para('3.5 Room Allocation Algorithm','SubHead'),
          para('1. Read the student USN and selected room number.<br/>2. Search the student list and room list.<br/>3. Check that the student exists and has no current room.<br/>4. Check that the selected room exists and has a free bed.<br/>5. Increase the room occupied count by one.<br/>6. Store the allocated room number in the student object.<br/>7. Return the result and refresh the dashboard.'),
          para('3.6 Data Handling','SubHead'),
          para('The browser sends HTTP requests to the Java server. JavaScript uses GET to retrieve records, POST to create or perform an action, PUT to update a student and DELETE to remove a student. JSON text is used to return structured student, room and dashboard data.'),PageBreak()]
# Page 8 — dashboard and students screenshots
story += [para('4. Output Screenshots','MainHead'),
          para('Figure 4.1 — Overview dashboard showing summary cards, room occupancy and recent registrations.','CaptionCustom'),
          Image(str(SCREEN/'report-dashboard.jpg'),width=16.2*cm,height=7.3*cm),
          Spacer(1,0.15*cm),para('Figure 4.2 — Student directory with search, fee filter and record actions.','CaptionCustom'),
          Image(str(SCREEN/'report-students.jpg'),width=16.2*cm,height=7.3*cm),
          Spacer(1,0.1*cm),para('The screenshots were captured from the running local application using sample records.','SmallCustom'),PageBreak()]
# Page 9 — rooms and testing
story += [para('4. Output Screenshots — Testing and Results','MainHead'),
          para('Figure 4.3 — Room inventory showing room type, occupancy and available beds.','CaptionCustom'),
          Image(str(SCREEN/'report-rooms.jpg'),width=16.2*cm,height=7.3*cm),
          para('4.1 Test Cases','SubHead'),
          make_table([['Test','Input / Action','Expected Result'],['Student registration','Enter a new USN and details','Student is added'],['Duplicate student','Enter an existing USN','Request is rejected'],['Room registration','Enter a unique room and positive capacity','Room is added'],['Duplicate room','Enter an existing room number','Request is rejected'],['Room allocation','Select a student and room with free bed','Room is allocated'],['Full room','Allocate when occupied equals capacity','Request is rejected'],['Vacate room','Vacate an allocated student room','Occupied count decreases'],['Remove empty room','Delete a room with zero occupants','Room is removed'],['Remove occupied room','Delete a room with allocated students','Request is rejected']],[3.0*cm,7.0*cm,5.8*cm]),
          para('4.2 Result and Limitations','SubHead'),
          para('Java compilation and browser API checks completed successfully. Registration, editing, deletion, allocation, vacating, duplicate rejection and full-room rejection were exercised. Records are stored in the Java server’s in-memory ArrayList collections and are cleared when the server stops or restarts. Room deletion is allowed only for empty rooms. The application does not include a database, authentication or a payment gateway. Fee status is only a Paid/Pending field.'),PageBreak()]
# Page 10 — references
story += [para('5. References','MainHead'),
          para('[1] Oracle, Java Documentation, https://docs.oracle.com/en/java/.'),
          para('[2] Oracle, The Java Tutorials — Classes and Objects, https://docs.oracle.com/javase/tutorial/java/javaOO/.'),
          para('[3] Oracle, Java Collections Framework, https://docs.oracle.com/javase/tutorial/collections/.'),
          para('[4] Oracle, Java HTTP Server API, https://docs.oracle.com/en/java/javase/17/docs/api/jdk.httpserver/com/sun/net/httpserver/HttpServer.html.'),
          para('[5] Object Oriented Programming with Java course material, III Semester, Department of Computer Science and Engineering, VVCE.'),
          para('[6] Supplied VVCE Java Mini-Project Report Template.'),
          Spacer(1,1.0*cm),para('— End of Report —','CenterTitle')]

doc.build(story,onFirstPage=footer,onLaterPages=footer)
print('Created',PDF)
