package com.hostel.server;

import com.hostel.model.Room;
import com.hostel.model.Student;
import com.hostel.service.HostelService;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// This class starts the web server and connects browser requests to HostelService.
public class HostelServer {

    private static HostelService service;
    private static final Path WEB_FOLDER = Paths.get("web");

    public static void main(String[] args) throws Exception {
        // Create the service first so saved data is loaded before requests arrive.
        service = new HostelService();

        // Create a server that listens on port 8080.
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // Send API requests to api() and website files to staticFile().
        server.createContext("/api/", HostelServer::api);
        server.createContext("/", HostelServer::staticFile);

        // Use four worker threads so multiple browser requests can be handled concurrently.
        ExecutorService requestExecutor = Executors.newFixedThreadPool(4);
        server.setExecutor(requestExecutor);

        // Stop the server and release worker threads when the application is terminated.
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            server.stop(0);
            requestExecutor.shutdown();
        }, "hostel-server-shutdown"));

        server.start();

        System.out.println("HostelHub is running.");
        System.out.println("Open http://localhost:8080 in your browser.");
        System.out.println("Press Ctrl+C to stop the server.");
    }

    // Add quotation marks and escape special characters for JSON text.
    private static String quote(String value) {
        if (value == null) {
            value = "";
        }

        value = value.replace("\\", "\\\\");
        value = value.replace("\"", "\\\"");

        return "\"" + value + "\"";
    }

    // Convert URL-encoded text such as 'Aarav+Kumar' into normal text.
    private static String decode(String value) {
        return URLDecoder.decode(value, StandardCharsets.UTF_8);
    }

    // Read form data sent by the browser and store it in a Map.
    private static Map<String, String> readParameters(HttpExchange exchange)
            throws IOException {

        Map<String, String> parameters = new HashMap<>();

        String body = new String(
                exchange.getRequestBody().readAllBytes(),
                StandardCharsets.UTF_8
        );

        String[] pairs = body.split("&");

        for (String pair : pairs) {
            if (pair.isEmpty()) {
                continue;
            }

            String[] parts = pair.split("=", 2);
            String key = decode(parts[0]);
            String value = "";

            if (parts.length == 2) {
                value = decode(parts[1]);
            }

            parameters.put(key, value);
        }

        return parameters;
    }

    // Send a JSON response from Java back to the browser.
    private static void sendJson(HttpExchange exchange, int status, String json)
            throws IOException {

        byte[] data = json.getBytes(StandardCharsets.UTF_8);

        exchange.getResponseHeaders().set(
                "Content-Type", "application/json; charset=UTF-8"
        );

        exchange.sendResponseHeaders(status, data.length);

        try (OutputStream output = exchange.getResponseBody()) {
            output.write(data);
        }
    }

    // Convert one Student object into JSON format.
    private static String studentToJson(Student student) {
        return "{"
                + "\"usn\":" + quote(student.getUsn()) + ","
                + "\"name\":" + quote(student.getName()) + ","
                + "\"course\":" + quote(student.getCourse()) + ","
                + "\"phone\":" + quote(student.getPhone()) + ","
                + "\"room\":" + quote(student.getRoom()) + ","
                + "\"fee\":" + quote(student.getFee())
                + "}";
    }

    // Convert one Room object into JSON format.
    private static String roomToJson(Room room) {
        return "{"
                + "\"roomNumber\":" + quote(room.getNumber()) + ","
                + "\"type\":" + quote(room.getType()) + ","
                + "\"capacity\":" + room.getCapacity() + ","
                + "\"occupied\":" + room.getOccupied() + ","
                + "\"available\":" + room.getAvailable()
                + "}";
    }

    // Handle every request whose URL begins with /api/.
    private static void api(HttpExchange exchange) throws IOException {
        System.out.println(
                "Handling " + exchange.getRequestMethod()
                        + " " + exchange.getRequestURI()
                        + " on " + Thread.currentThread().getName()
        );

        try {
            String path = exchange.getRequestURI().getPath();
            String method = exchange.getRequestMethod();
            Map<String, String> parameters = readParameters(exchange);

            // GET /api/students: return all students.
            if (path.equals("/api/students") && method.equals("GET")) {
                List<String> rows = new ArrayList<>();

                for (Student student : service.students()) {
                    rows.add(studentToJson(student));
                }

                sendJson(exchange, 200, "[" + String.join(",", rows) + "]");
            }

            // GET /api/rooms: return all rooms.
            else if (path.equals("/api/rooms") && method.equals("GET")) {
                List<String> rows = new ArrayList<>();

                for (Room room : service.rooms()) {
                    rows.add(roomToJson(room));
                }

                sendJson(exchange, 200, "[" + String.join(",", rows) + "]");
            }

            // GET /api/dashboard: return the numbers shown on the dashboard.
            else if (path.equals("/api/dashboard") && method.equals("GET")) {
                int occupied = 0;
                int capacity = 0;
                int pendingFees = 0;

                for (Room room : service.rooms()) {
                    occupied += room.getOccupied();
                    capacity += room.getCapacity();
                }

                for (Student student : service.students()) {
                    if (student.getFee().equals("Pending")) {
                        pendingFees++;
                    }
                }

                String json = "{"
                        + "\"students\":" + service.students().size() + ","
                        + "\"rooms\":" + service.rooms().size() + ","
                        + "\"occupied\":" + occupied + ","
                        + "\"vacant\":" + (capacity - occupied) + ","
                        + "\"pendingFees\":" + pendingFees
                        + "}";

                sendJson(exchange, 200, json);
            }

            // POST /api/students: register a student.
            else if (path.equals("/api/students") && method.equals("POST")) {
                service.addStudent(
                        parameters.get("usn"),
                        parameters.get("name"),
                        parameters.get("course"),
                        parameters.get("phone"),
                        parameters.get("room"),
                        parameters.get("fee")
                );

                sendJson(exchange, 201, "{\"message\":\"Student added\"}");
            }

            // POST /api/rooms: add a room.
            else if (path.equals("/api/rooms") && method.equals("POST")) {
                int capacity = Integer.parseInt(parameters.get("capacity"));

                service.addRoom(
                        parameters.get("roomNumber"),
                        parameters.get("type"),
                        capacity
                );

                sendJson(exchange, 201, "{\"message\":\"Room added\"}");
            }

            // POST /api/students/USN/allocate: assign a room to a student.
            else if (path.startsWith("/api/students/")
                    && path.endsWith("/allocate") && method.equals("POST")) {

                String prefix = "/api/students/";
                String suffix = "/allocate";
                String usn = decode(path.substring(
                        prefix.length(), path.length() - suffix.length()
                ));

                service.allocate(usn, parameters.get("room"));
                sendJson(exchange, 200, "{\"message\":\"Room allocated\"}");
            }

            // POST /api/students/USN/vacate: remove a student's room allocation.
            else if (path.startsWith("/api/students/")
                    && path.endsWith("/vacate") && method.equals("POST")) {

                String prefix = "/api/students/";
                String suffix = "/vacate";
                String usn = decode(path.substring(
                        prefix.length(), path.length() - suffix.length()
                ));

                service.vacate(usn);
                sendJson(exchange, 200, "{\"message\":\"Room vacated\"}");
            }

            // PUT /api/students/USN: update a student.
            else if (path.startsWith("/api/students/") && method.equals("PUT")) {
                String usn = decode(path.substring("/api/students/".length()));

                service.update(
                        usn,
                        parameters.get("name"),
                        parameters.get("course"),
                        parameters.get("phone"),
                        parameters.get("fee")
                );

                sendJson(exchange, 200, "{\"message\":\"Student updated\"}");
            }

            // DELETE /api/students/USN: delete a student.
            else if (path.startsWith("/api/students/") && method.equals("DELETE")) {
                String usn = decode(path.substring("/api/students/".length()));

                service.delete(usn);
                sendJson(exchange, 200, "{\"message\":\"Student deleted\"}");
            }

            // Return 404 when the requested API route does not exist.
            else {
                sendJson(exchange, 404, "{\"error\":\"Route not found\"}");
            }

        } catch (Exception error) {
            // Return an error message instead of stopping the complete server.
            sendJson(exchange, 400, "{\"error\":" + quote(error.getMessage()) + "}");
        }
    }

    // Send HTML, CSS and JavaScript files to the browser.
    private static void staticFile(HttpExchange exchange) throws IOException {
        String requestedPath = exchange.getRequestURI().getPath();

        // The home page is index.html.
        if (requestedPath.equals("/")) {
            requestedPath = "/index.html";
        }

        Path file = WEB_FOLDER.resolve(requestedPath.substring(1)).normalize();

        // Do not allow a URL to access files outside the web folder.
        if (!file.startsWith(WEB_FOLDER.normalize())
                || !Files.exists(file) || Files.isDirectory(file)) {
            exchange.sendResponseHeaders(404, -1);
            return;
        }

        // Tell the browser what kind of file is being sent.
        String contentType = "text/html; charset=UTF-8";

        if (file.toString().endsWith(".css")) {
            contentType = "text/css; charset=UTF-8";
        } else if (file.toString().endsWith(".js")) {
            contentType = "application/javascript; charset=UTF-8";
        }

        byte[] data = Files.readAllBytes(file);
        exchange.getResponseHeaders().set("Content-Type", contentType);
        exchange.sendResponseHeaders(200, data.length);

        try (OutputStream output = exchange.getResponseBody()) {
            output.write(data);
        }
    }
}
