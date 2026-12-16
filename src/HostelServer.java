import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.io.*;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class HostelServer {
    static ArrayList<Student> students = new ArrayList<>();
    static ArrayList<Room> rooms = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        rooms.add(new Room("A101", 2));
        rooms.add(new Room("A102", 3));
        students.add(new Student("4VV23CS001", "Aarav Kumar", "CSE", "9876543210"));
        students.add(new Student("4VV23CS002", "Ananya Rao", "CSE", "9876543211"));
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/", HostelServer::handleRequest);
        server.start();
        System.out.println("Hostel Management System started.");
        System.out.println("Open http://localhost:8080");
    }

    static void handleRequest(HttpExchange exchange) throws IOException {
        String path = exchange.getRequestURI().getPath();
        if (path.equals("/") || path.equals("/index.html")) {
            byte[] page = Files.readAllBytes(Paths.get("web/index.html"));
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, page.length);
            exchange.getResponseBody().write(page);
            exchange.close();
        } else if (path.equals("/data")) {
            sendText(exchange, makeJson(), "application/json");
        } else if (path.equals("/addStudent")) {
            Map<String, String> form = readForm(exchange);
            boolean exists = false;
            for (Student student : students) {
                if (student.getUsn().equalsIgnoreCase(form.get("usn"))) exists = true;
            }
            if (exists || form.get("usn").isEmpty() || form.get("name").isEmpty()) {
                sendText(exchange, "Enter a name and a unique USN", "text/plain");
            } else {
                students.add(new Student(form.get("usn"), form.get("name"),
                        form.get("course"), form.get("phone")));
                sendText(exchange, "Student added", "text/plain");
            }
        } else if (path.equals("/addRoom")) {
            Map<String, String> form = readForm(exchange);
            boolean exists = false;
            for (Room room : rooms) {
                if (room.getRoomNumber().equalsIgnoreCase(form.get("roomNumber"))) exists = true;
            }
            int capacity = Integer.parseInt(form.get("capacity"));
            if (exists || form.get("roomNumber").isEmpty() || capacity < 1 || capacity > 10) {
                sendText(exchange, "Enter a unique room number and capacity from 1 to 10", "text/plain");
            } else {
                rooms.add(new Room(form.get("roomNumber"), capacity));
                sendText(exchange, "Room added", "text/plain");
            }
        } else if (path.equals("/allocate")) {
            Map<String, String> form = readForm(exchange);
            boolean allocated = allocateStudent(form.get("usn"), form.get("roomNumber"));
            sendText(exchange, allocated ? "Room allocated" : "Student or room unavailable", "text/plain");
        } else {
            sendText(exchange, "Page not found", "text/plain");
        }
    }

    static boolean allocateStudent(String usn, String roomNumber) {
        for (Student student : students) {
            if (student.getUsn().equals(usn)) {
                for (Room room : rooms) {
                    if (room.getRoomNumber().equals(roomNumber)
                            && room.getAvailable() > 0
                            && student.getRoomNumber().equals("Not Allocated")) {
                        room.addStudent();
                        student.setRoomNumber(roomNumber);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    static Map<String, String> readForm(HttpExchange exchange) throws IOException {
        String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        Map<String, String> values = new HashMap<>();
        for (String pair : body.split("&")) {
            String[] parts = pair.split("=", 2);
            if (parts.length == 2) {
                values.put(URLDecoder.decode(parts[0], "UTF-8"),
                        URLDecoder.decode(parts[1], "UTF-8"));
            }
        }
        return values;
    }

    static String makeJson() {
        String json = "{\"students\":[";
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            if (i > 0) json += ",";
            json += "{\"usn\":\"" + safe(s.getUsn()) + "\","
                    + "\"name\":\"" + safe(s.getName()) + "\","
                    + "\"course\":\"" + safe(s.getCourse()) + "\","
                    + "\"phone\":\"" + safe(s.getPhone()) + "\","
                    + "\"room\":\"" + safe(s.getRoomNumber()) + "\"}";
        }
        json += "],\"rooms\":[";
        for (int i = 0; i < rooms.size(); i++) {
            Room r = rooms.get(i);
            if (i > 0) json += ",";
            json += "{\"number\":\"" + safe(r.getRoomNumber()) + "\","
                    + "\"capacity\":" + r.getCapacity() + ","
                    + "\"occupied\":" + r.getOccupied() + ","
                    + "\"available\":" + r.getAvailable() + "}";
        }
        return json + "]}";
    }

    static String safe(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    static void sendText(HttpExchange exchange, String text, String type) throws IOException {
        byte[] data = text.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", type + "; charset=UTF-8");
        exchange.sendResponseHeaders(200, data.length);
        exchange.getResponseBody().write(data);
        exchange.close();
    }
}
