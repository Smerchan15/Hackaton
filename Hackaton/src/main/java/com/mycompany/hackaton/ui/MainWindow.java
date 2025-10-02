/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hackaton.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import com.mycompany.hackaton.controllers.TaskController;
import com.mycompany.hackaton.models.Task;

public class MainWindow extends JFrame {
    private JTable tblTasks;
    private DefaultTableModel model;
    private JButton btnAdd, btnEdit, btnDelete, btnRefresh;
    private JTextField txtTitle, txtSearch;
    private JComboBox<String> cbStatus, cbPriority;
    private TaskController controller;

    public MainWindow() {
        controller = new TaskController(this);
        initUI();
    }

    private void initUI() {
        setTitle("Gestor de Tareas Avanzado");
        setSize(800, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblTitle = new JLabel("Título:");
        JLabel lblStatus = new JLabel("Estado:");
        JLabel lblPriority = new JLabel("Prioridad:");

        txtTitle = new JTextField();
        cbStatus = new JComboBox<>(new String[]{"Pendiente", "En progreso", "Completada"});
        cbPriority = new JComboBox<>(new String[]{"Baja", "Media", "Alta"});
        txtSearch = new JTextField();

        btnAdd = new JButton("Agregar");
        btnEdit = new JButton("Editar");
        btnDelete = new JButton("Eliminar");
        btnRefresh = new JButton("Actualizar");
        
        lblTitle.setBounds(20, 20, 60, 25);
        txtTitle.setBounds(80, 20, 200, 25);
        lblStatus.setBounds(300, 20, 60, 25);
        cbStatus.setBounds(360, 20, 120, 25);
        lblPriority.setBounds(500, 20, 70, 25);
        cbPriority.setBounds(570, 20, 100, 25);

        btnAdd.setBounds(680, 20, 100, 25);
        btnEdit.setBounds(680, 60, 100, 25);
        btnDelete.setBounds(680, 100, 100, 25);
        btnRefresh.setBounds(680, 140, 100, 25);

        model = new DefaultTableModel(new String[]{"ID", "Título", "Estado", "Prioridad"}, 0);
        tblTasks = new JTable(model);
        JScrollPane scroll = new JScrollPane(tblTasks);
        scroll.setBounds(20, 80, 640, 350);

        add(lblTitle); add(txtTitle); add(lblStatus); add(cbStatus);
        add(lblPriority); add(cbPriority);
        add(btnAdd); add(btnEdit); add(btnDelete); add(btnRefresh);
        add(scroll);

        btnAdd.addActionListener(e ->
            controller.addTask(txtTitle.getText(),
                               cbStatus.getSelectedItem().toString(),
                               cbPriority.getSelectedItem().toString())
        );

        btnDelete.addActionListener(e -> controller.deleteTask(getSelectedTaskId()));
        btnRefresh.addActionListener(e -> refreshTable());

        refreshTable();
    }

    public void refreshTable() {
        model.setRowCount(0);
        for (Task t : controller.getAllTasks()) {
            model.addRow(new Object[]{t.getId(), t.getTitle(), t.getStatus(), t.getPriority()});
        }
    }

    public int getSelectedTaskId() {
        int row = tblTasks.getSelectedRow();
        return row != -1 ? (int) model.getValueAt(row, 0) : -1;
    }

    public void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }
}