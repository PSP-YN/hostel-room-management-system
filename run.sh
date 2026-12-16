#!/bin/sh
cd "$(dirname "$0")"
mkdir -p bin
javac -d bin src/*.java
java -cp bin HostelServer
