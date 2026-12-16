#!/bin/sh
set -eu
cd "$(dirname "$0")"
mkdir -p bin
javac -d bin src/Student.java src/Room.java src/HostelManagement.java src/HostelServer.java
java -cp bin HostelServer
