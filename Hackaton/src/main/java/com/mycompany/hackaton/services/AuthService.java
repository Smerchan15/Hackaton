/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hackaton.services;

import com.mycompany.hackaton.exceptions.AuthException;

public class AuthService {

    public boolean authenticate(String user, String pass) throws AuthException {
        // Simulación simple (puedes conectar API aquí)
        if (user.equals("admin") && pass.equals("1234")) {
            return true;
        } else if (user.isEmpty() || pass.isEmpty()) {
            throw new AuthException("Campos vacíos");
        }
        return false;
    }
}