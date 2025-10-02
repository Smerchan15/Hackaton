/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hackaton.api;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.*;
import com.google.gson.Gson;
import com.mycompany.hackaton.models.Task;

public class ApiServer {

    private static List<Task> tasks = new ArrayList<>();
    private static int nextId = 1;
    private static Gson gson = new Gson();

    public static void start() throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // GET /tasks -> devuelve lista de tareas
        server.createContext("/tasks", exchange -> {
            if ("GET".equals(exchange.getRequestMethod())) {
                String json = gson.toJson(tasks);
                sendResponse(exchange, json, 200);
            } else if ("POST".equals(exchange.getRequestMethod())) {
                String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
                Task t = gson.fromJson(body, Task.class);
                t.setId(nextId++);
                tasks.add(t);
                sendResponse(exchange, gson.toJson(t), 201);
            } else {
                sendResponse(exchange, "Método no permitido", 405);
            }
        });

        // DELETE /tasks/{id}
        server.createContext("/delete", exchange -> {
            if ("DELETE".equals(exchange.getRequestMethod())) {
                String query = exchange.getRequestURI().getQuery();
                int id = Integer.parseInt(query.split("=")[1]);
                tasks.removeIf(t -> t.getId() == id);
                sendResponse(exchange, "Eliminado", 200);
            }
        });

        server.start();
        System.out.println("🚀 Servidor API iniciado en http://localhost:8080/");
    }

    private static void sendResponse(HttpExchange exchange, String response, int code) throws IOException {
        exchange.getResponseHeaders().add("Content-Type", "application/json; charset=UTF-8");
        exchange.sendResponseHeaders(code, response.getBytes(StandardCharsets.UTF_8).length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(response.getBytes(StandardCharsets.UTF_8));
        }
    }
}
