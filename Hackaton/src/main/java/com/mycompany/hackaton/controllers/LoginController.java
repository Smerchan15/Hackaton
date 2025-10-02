/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hackaton.controllers;

import com.mycompany.hackaton.services.AuthService;
import com.mycompany.hackaton.ui.LoginFrame;
import com.mycompany.hackaton.ui.MainWindow;
import com.mycompany.hackaton.exceptions.AuthException;

public class LoginController {
    private AuthService authService;
    private LoginFrame view;

    public LoginController(LoginFrame view) {
        this.view = view;
        this.authService = new AuthService();
    }

    public void login(String user, String pass) {
        try {
            if (authService.authenticate(user, pass)) {
                view.dispose();
                new MainWindow().setVisible(true);
            } else {
                view.showMessage("Credenciales inválidas");
            }
        } catch (AuthException e) {
            view.showMessage("Error al iniciar sesión: " + e.getMessage());
        }
    }
}