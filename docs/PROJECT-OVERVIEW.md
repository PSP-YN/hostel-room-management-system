# Project Overview

## Problem
Manual hostel room allocation can make it difficult to track student details, room capacity and vacant beds.

## Solution
A small browser-based application that stores student and room records. The Java program processes requests from the webpage and saves information in CSV files.

## Modules
1. Dashboard
2. Student management
3. Room management
4. Room allocation
5. Room vacating
6. Fee status

## Main Java concepts
- Classes and objects: Student and Room.
- Encapsulation: private data and public getter methods.
- Constructors: initialise Student and Room objects.
- Collections: LinkedHashMap stores records using a unique key.
- Conditions and loops: validate input and process records.
- Exception handling: report invalid operations.
- File handling: read and write CSV files.

## How it works
1. Start the Java server.
2. Open the website in a browser.
3. The webpage sends requests to Java.
4. Java calls HostelService to perform the requested operation.
5. HostelService updates the records and saves the CSV files.
6. Java sends a response to the webpage.

## Limitations
This is a local academic project. It does not have user login, online payment or a database server.
