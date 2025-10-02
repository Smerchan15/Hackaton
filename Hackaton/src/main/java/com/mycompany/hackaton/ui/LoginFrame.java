/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hackaton.ui;

import javax.swing.*;

import com.mycompany.hackaton.controllers.LoginController;

public class LoginFrame extends JFrame {

    private JTextField txtUser;
    private JPasswordField txtPass;
    private JButton btnLogin;

    private LoginController controller;

    public LoginFrame() {
        controller = new LoginController(this);
        initUI();
    }

    private void initUI() {
        setTitle("Login - TaskManager");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        txtUser = new JTextField();
        txtUser.setBounds(100, 40, 120, 25);
        txtPass = new JPasswordField();
        txtPass.setBounds(100, 80, 120, 25);
        btnLogin = new JButton("Iniciar Sesión");
        btnLogin.setBounds(80, 120, 140, 30);

        add(new JLabel("Usuario:")).setBounds(30, 40, 80, 25);
        add(new JLabel("Contraseña:")).setBounds(30, 80, 80, 25);
        add(txtUser);
        add(txtPass);
        add(btnLogin);

        btnLogin.addActionListener(e -> controller.login(txtUser.getText(), new String(txtPass.getPassword())));
    }

    public void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }
}
