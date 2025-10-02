/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hackaton.app;

import com.mycompany.hackaton.ui.LoginFrame;
import com.mycompany.hackaton.api.ApiServer;

/**
 *
 * @author salas
 */
public class main {

    public static void main(String[] args) {
        // 🚀 Iniciar servidor API
        try {
            ApiServer.start();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Abrir GUI (Login primero)
        javax.swing.SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }

}
