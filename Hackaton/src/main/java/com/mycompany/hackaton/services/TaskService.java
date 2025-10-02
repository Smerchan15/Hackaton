/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hackaton.services;

import com.google.gson.Gson;
import com.mycompany.hackaton.models.Task;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class TaskService {

    private final String API_URL = "http://localhost:8080/tasks";
    private Gson gson = new Gson();

    public List<Task> getAllTasks() {
        try {
            HttpURLConnection conn = (HttpURLConnection) new URL(API_URL).openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            Task[] arr = gson.fromJson(reader, Task[].class);
            return Arrays.asList(arr);
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public void createTask(String title, String status, String priority) {
        try {
            Task newTask = new Task(0, title, status, priority);
            String json = gson.toJson(newTask);

            HttpURLConnection conn = (HttpURLConnection) new URL(API_URL).openConnection();
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            conn.setRequestProperty("Content-Type", "application/json");

            try (OutputStream os = conn.getOutputStream()) {
                os.write(json.getBytes(StandardCharsets.UTF_8));
            }

            conn.getResponseCode(); // fuerza ejecución
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void deleteTask(int id) {
        try {
            HttpURLConnection conn = (HttpURLConnection) new URL("http://localhost:8080/delete?id=" + id).openConnection();
            conn.setRequestMethod("DELETE");
            conn.getResponseCode();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
