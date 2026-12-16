#!/bin/sh
set -eu
cd "$(dirname "$0")"
mkdir -p bin
javac -d bin src/Student.java src/Room.java src/HostelManagement.java
java -cp bin HostelManagement
