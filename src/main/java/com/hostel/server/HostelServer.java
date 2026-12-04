package com.hostel.server;

import com.hostel.model.*;
import com.hostel.service.HostelService;
import com.hostel.service.FeeMonitor;
import com.sun.net.httpserver.*;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class HostelServer {
    private static HostelService service;
    private static final Path WEB = Paths.get("web");

    public static void main(String[] args) throws Exception {
        service = new HostelService();
        ExecutorService requestPool = Executors.newFixedThreadPool(5);
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.setExecutor(requestPool);
        server.createContext("/api/", HostelServer::api);
        server.createContext("/", HostelServer::staticFile);

        Thread feeMonitor = new Thread(new FeeMonitor(service), "hostel-fee-monitor");
        feeMonitor.setDaemon(true);
        feeMonitor.start();

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("Stopping Hostel Room Management System...");
            feeMonitor.interrupt();
            server.stop(1);
            requestPool.shutdown();
        }, "hostel-shutdown"));

        server.start();
        System.out.println("HostelHub running at http://localhost:8080");
        System.out.println("Request thread pool: 5 worker threads");
        System.out.println("Fee monitor: checks pending fees once every 60 seconds");
    }

    private static String quote(String value) {
        if (value == null) value = "";
        return "\"" + value.replace("\\", "\\\\").replace("\"", "\\\"") + "\"";
    }
    private static String decode(String value) { return URLDecoder.decode(value, StandardCharsets.UTF_8); }
    private static Map<String,String> params(HttpExchange exchange) throws IOException {
        Map<String,String> result = new HashMap<>();
        String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        for (String pair : body.split("&")) {
            if (pair.isEmpty()) continue;
            String[] parts = pair.split("=", 2);
            result.put(decode(parts[0]), parts.length > 1 ? decode(parts[1]) : "");
        }
        return result;
    }
    private static void send(HttpExchange exchange, int status, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream out = exchange.getResponseBody()) { out.write(bytes); }
    }
    private static String studentJson(Student s) {
        return "{\"usn\":" + quote(s.getUsn()) + ",\"name\":" + quote(s.getName())
            + ",\"course\":" + quote(s.getCourse()) + ",\"phone\":" + quote(s.getPhone())
            + ",\"room\":" + quote(s.getRoom()) + ",\"fee\":" + quote(s.getFee()) + "}";
    }
    private static String roomJson(Room r) {
        return "{\"roomNumber\":" + quote(r.getNumber()) + ",\"type\":" + quote(r.getType())
            + ",\"capacity\":" + r.getCapacity() + ",\"occupied\":" + r.getOccupied()
            + ",\"available\":" + r.getAvailable() + "}";
    }
    private static void api(HttpExchange exchange) throws IOException {
        try {
            String path = exchange.getRequestURI().getPath();
            String method = exchange.getRequestMethod();
            Map<String,String> p = params(exchange);
            if (path.equals("/api/students") && method.equals("GET")) {
                List<String> rows = new ArrayList<>();
                for (Student s : service.students()) rows.add(studentJson(s));
                send(exchange, 200, "[" + String.join(",", rows) + "]");
            } else if (path.equals("/api/rooms") && method.equals("GET")) {
                List<String> rows = new ArrayList<>();
                for (Room r : service.rooms()) rows.add(roomJson(r));
                send(exchange, 200, "[" + String.join(",", rows) + "]");
            } else if (path.equals("/api/dashboard") && method.equals("GET")) {
                int occupied = service.rooms().stream().mapToInt(Room::getOccupied).sum();
                int capacity = service.rooms().stream().mapToInt(Room::getCapacity).sum();
                long pending = service.students().stream().filter(s -> s.getFee().equals("Pending")).count();
                send(exchange, 200, "{\"students\":" + service.students().size() + ",\"rooms\":" + service.rooms().size()
                    + ",\"occupied\":" + occupied + ",\"vacant\":" + (capacity - occupied) + ",\"pendingFees\":" + pending + "}");
            } else if (path.equals("/api/students") && method.equals("POST")) {
                service.addStudent(p.get("usn"), p.get("name"), p.get("course"), p.get("phone"), p.get("room"), p.get("fee"));
                send(exchange, 201, "{\"message\":\"Student added\"}");
            } else if (path.equals("/api/rooms") && method.equals("POST")) {
                service.addRoom(p.get("roomNumber"), p.get("type"), Integer.parseInt(p.getOrDefault("capacity", "1")));
                send(exchange, 201, "{\"message\":\"Room added\"}");
            } else if (path.startsWith("/api/students/") && path.endsWith("/allocate") && method.equals("POST")) {
                service.allocate(decode(path.substring(14, path.length() - 9)), p.get("room"));
                send(exchange, 200, "{\"message\":\"Room allocated\"}");
            } else if (path.startsWith("/api/students/") && path.endsWith("/vacate") && method.equals("POST")) {
                service.vacate(decode(path.substring(14, path.length() - 7)));
                send(exchange, 200, "{\"message\":\"Room vacated\"}");
            } else if (path.startsWith("/api/students/") && method.equals("PUT")) {
                service.update(decode(path.substring(14)), p.get("name"), p.get("course"), p.get("phone"), p.get("fee"));
                send(exchange, 200, "{\"message\":\"Student updated\"}");
            } else if (path.startsWith("/api/students/") && method.equals("DELETE")) {
                service.delete(decode(path.substring(14)));
                send(exchange, 200, "{\"message\":\"Student deleted\"}");
            } else send(exchange, 404, "{\"error\":\"Not found\"}");
        } catch (Exception error) {
            int status = error instanceof IllegalArgumentException || error instanceof NumberFormatException ? 400 : 500;
            send(exchange, status, "{\"error\":" + quote(error.getMessage()) + "}");
        }
    }
    private static void staticFile(HttpExchange exchange) throws IOException {
        String path = exchange.getRequestURI().getPath();
        if (path.equals("/")) path = "/index.html";
        Path file = WEB.resolve(path.substring(1)).normalize();
        if (!file.startsWith(WEB.normalize()) || !Files.exists(file) || Files.isDirectory(file)) {
            exchange.sendResponseHeaders(404, -1); return;
        }
        String type = file.toString().endsWith(".css") ? "text/css"
            : file.toString().endsWith(".js") ? "application/javascript" : "text/html";
        byte[] bytes = Files.readAllBytes(file);
        exchange.getResponseHeaders().set("Content-Type", type + "; charset=UTF-8");
        exchange.sendResponseHeaders(200, bytes.length);
        try (OutputStream out = exchange.getResponseBody()) { out.write(bytes); }
    }
}
