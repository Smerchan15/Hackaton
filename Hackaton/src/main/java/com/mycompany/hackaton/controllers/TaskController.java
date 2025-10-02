/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hackaton.controllers;

import java.util.List;
import com.mycompany.hackaton.models.Task;
import com.mycompany.hackaton.services.TaskService;
import com.mycompany.hackaton.ui.MainWindow;

public class TaskController {

    private TaskService taskService;
    private MainWindow view;

    public TaskController(MainWindow view) {
        this.view = view;
        this.taskService = new TaskService();
    }

    public void addTask(String title, String status, String priority) {
        taskService.createTask(title, status, priority);
        view.refreshTable();
    }

    public void deleteTask(int id) {
        taskService.deleteTask(id);
        view.refreshTable();
    }

    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

}
