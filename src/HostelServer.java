import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class HostelServer {
    private static final ArrayList<Student> students = new ArrayList<Student>();
    private static final ArrayList<Room> rooms = new ArrayList<Room>();

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 8080), 0);
        server.createContext("/", HostelServer::handleRequest);
        server.start();
        System.out.println("Hostel Management System is running.");
        System.out.println("Open http://localhost:8080 in your browser.");
    }

    private static void handleRequest(HttpExchange exchange) throws IOException {
        String path = exchange.getRequestURI().getPath();
        String method = exchange.getRequestMethod();

        try {
            if (path.equals("/") || path.equals("/index.html")) {
                sendFile(exchange, "web/index.html", "text/html");
            } else if (path.equals("/css/style.css")) {
                sendFile(exchange, "web/css/style.css", "text/css");
            } else if (path.equals("/js/app.js")) {
                sendFile(exchange, "web/js/app.js", "application/javascript");
            } else if (path.equals("/api/students") && method.equals("GET")) {
                sendJson(exchange, studentsJson());
            } else if (path.equals("/api/rooms") && method.equals("GET")) {
                sendJson(exchange, roomsJson());
            } else if (path.equals("/api/dashboard") && method.equals("GET")) {
                sendJson(exchange, dashboardJson());
            } else if (path.equals("/api/students") && method.equals("POST")) {
                addStudent(exchange);
            } else if (path.equals("/api/rooms") && method.equals("POST")) {
                addRoom(exchange);
            } else if (path.startsWith("/api/rooms/") && method.equals("DELETE")) {
                deleteRoom(exchange, path.substring("/api/rooms/".length()));
            } else if (path.startsWith("/api/students/")) {
                studentAction(exchange, path.substring("/api/students/".length()), method);
            } else {
                sendError(exchange, 404, "Page not found");
            }
        } catch (Exception error) {
            sendError(exchange, 400, "Please check the entered details");
        }
    }

    private static void addStudent(HttpExchange exchange) throws IOException {
        Map<String, String> form = readForm(exchange);
        String usn = value(form, "usn");
        String name = value(form, "name");
        if (usn.isEmpty() || name.isEmpty() || findStudent(usn) != null) {
            sendError(exchange, 400, "Enter a name and a unique USN");
            return;
        }
        Student student = new Student(usn, name, value(form, "course"),
                value(form, "phone"), feeValue(value(form, "fee")));
        students.add(student);
        String room = value(form, "room");
        if (!room.isEmpty() && !allocate(student, room)) {
            students.remove(student);
            sendError(exchange, 400, "That room is not available");
            return;
        }
        sendJson(exchange, "{\"message\":\"Student registered\"}");
    }

    private static void addRoom(HttpExchange exchange) throws IOException {
        Map<String, String> form = readForm(exchange);
        String number = value(form, "roomNumber");
        int capacity = Integer.parseInt(value(form, "capacity"));
        if (number.isEmpty() || capacity < 1 || findRoom(number) != null) {
            sendError(exchange, 400, "Enter a unique room number and a capacity above zero");
            return;
        }
        rooms.add(new Room(number, value(form, "type"), capacity));
        sendJson(exchange, "{\"message\":\"Room added\"}");
    }

    private static void deleteRoom(HttpExchange exchange, String roomNumber) throws IOException {
        Room room = findRoom(decode(roomNumber));
        if (room == null) {
            sendError(exchange, 404, "Room not found");
            return;
        }
        if (room.getOccupied() > 0) {
            sendError(exchange, 400, "Vacate all students from this room before deleting it");
            return;
        }
        for (Student student : students) {
            if (student.getRoomNumber().equalsIgnoreCase(room.getRoomNumber())) {
                sendError(exchange, 400, "This room is still assigned to a student");
                return;
            }
        }
        rooms.remove(room);
        sendJson(exchange, "{\"message\":\"Room deleted\"}");
    }

    private static void studentAction(HttpExchange exchange, String action, String method)
            throws IOException {
        String[] parts = action.split("/");
        Student student = findStudent(decode(parts[0]));
        if (student == null) {
            sendError(exchange, 404, "Student not found");
            return;
        }

        if (parts.length == 1 && method.equals("PUT")) {
            Map<String, String> form = readForm(exchange);
            if (!value(form, "name").isEmpty()) student.setName(value(form, "name"));
            student.setCourse(value(form, "course"));
            student.setPhone(value(form, "phone"));
            student.setFee(feeValue(value(form, "fee")));
            sendJson(exchange, "{\"message\":\"Student updated\"}");
        } else if (parts.length == 1 && method.equals("DELETE")) {
            removeRoomSeat(student);
            students.remove(student);
            sendJson(exchange, "{\"message\":\"Student deleted\"}");
        } else if (parts.length == 2 && parts[1].equals("vacate")) {
            removeRoomSeat(student);
            sendJson(exchange, "{\"message\":\"Room vacated\"}");
        } else if (parts.length == 2 && parts[1].equals("allocate")) {
            Map<String, String> form = readForm(exchange);
            if (!allocate(student, value(form, "room"))) {
                sendError(exchange, 400, "Student or room is not available");
                return;
            }
            sendJson(exchange, "{\"message\":\"Room allocated\"}");
        } else {
            sendError(exchange, 404, "Action not found");
        }
    }

    private static boolean allocate(Student student, String roomNumber) {
        if (student == null || !student.getRoomNumber().isEmpty()) return false;
        Room room = findRoom(roomNumber);
        if (room == null || !room.isAvailable()) return false;
        room.allocateRoom();
        student.setRoomNumber(room.getRoomNumber());
        return true;
    }

    private static void removeRoomSeat(Student student) {
        if (student.getRoomNumber().isEmpty()) return;
        Room room = findRoom(student.getRoomNumber());
        if (room != null) room.vacateRoom();
        student.setRoomNumber("");
    }

    private static Student findStudent(String usn) {
        for (Student student : students) {
            if (student.getUsn().equalsIgnoreCase(usn)) return student;
        }
        return null;
    }

    private static Room findRoom(String number) {
        for (Room room : rooms) {
            if (room.getRoomNumber().equalsIgnoreCase(number)) return room;
        }
        return null;
    }

    private static String studentsJson() {
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            if (i > 0) json.append(',');
            json.append("{\"usn\":\"").append(escape(s.getUsn()))
                .append("\",\"name\":\"").append(escape(s.getName()))
                .append("\",\"course\":\"").append(escape(s.getCourse()))
                .append("\",\"phone\":\"").append(escape(s.getPhone()))
                .append("\",\"room\":\"").append(escape(s.getRoomNumber()))
                .append("\",\"fee\":\"").append(escape(s.getFee())).append("\"}");
        }
        return json.append(']').toString();
    }

    private static String roomsJson() {
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < rooms.size(); i++) {
            Room r = rooms.get(i);
            if (i > 0) json.append(',');
            json.append("{\"roomNumber\":\"").append(escape(r.getRoomNumber()))
                .append("\",\"type\":\"").append(escape(r.getType()))
                .append("\",\"capacity\":").append(r.getCapacity())
                .append(",\"occupied\":").append(r.getOccupied())
                .append(",\"available\":").append(r.getAvailable()).append('}');
        }
        return json.append(']').toString();
    }

    private static String dashboardJson() {
        int occupied = 0;
        int vacant = 0;
        int pending = 0;
        for (Room room : rooms) {
            occupied += room.getOccupied();
            vacant += room.getAvailable();
        }
        for (Student student : students) {
            if (student.getFee().equals("Pending")) pending++;
        }
        return "{\"students\":" + students.size() + ",\"rooms\":" + rooms.size()
                + ",\"occupied\":" + occupied + ",\"vacant\":" + vacant
                + ",\"pendingFees\":" + pending + "}";
    }

    private static Map<String, String> readForm(HttpExchange exchange) throws IOException {
        String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        Map<String, String> values = new HashMap<String, String>();
        for (String pair : body.split("&")) {
            String[] item = pair.split("=", 2);
            if (item.length == 2) values.put(decode(item[0]), decode(item[1]));
        }
        return values;
    }

    private static String value(Map<String, String> form, String key) {
        return form.getOrDefault(key, "").trim();
    }

    private static String feeValue(String fee) {
        return fee.equals("Paid") ? "Paid" : "Pending";
    }

    private static String decode(String value) {
        return URLDecoder.decode(value, StandardCharsets.UTF_8);
    }

    private static String escape(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"")
                .replace("\n", "\\n").replace("\r", "\\r");
    }

    private static void sendFile(HttpExchange exchange, String file, String type)
            throws IOException {
        byte[] data = Files.readAllBytes(Path.of(file));
        exchange.getResponseHeaders().set("Content-Type", type + "; charset=UTF-8");
        exchange.sendResponseHeaders(200, data.length);
        exchange.getResponseBody().write(data);
        exchange.close();
    }

    private static void sendJson(HttpExchange exchange, String json) throws IOException {
        byte[] data = json.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        exchange.sendResponseHeaders(200, data.length);
        exchange.getResponseBody().write(data);
        exchange.close();
    }

    private static void sendError(HttpExchange exchange, int status, String message)
            throws IOException {
        byte[] data = ("{\"error\":\"" + escape(message) + "\"}")
                .getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        exchange.sendResponseHeaders(status, data.length);
        exchange.getResponseBody().write(data);
        exchange.close();
    }
}
