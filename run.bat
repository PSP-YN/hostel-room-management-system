@echo off
cd /d "%~dp0"
if not exist bin mkdir bin
javac -d bin src\Student.java src\Room.java src\HostelManagement.java
if errorlevel 1 exit /b 1
java -cp bin HostelManagement
