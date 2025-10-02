/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hackaton.threads;

public class TaskSyncThread extends Thread {
    public void run() {
        while (true) {
            System.out.println("Sincronizando tareas...");
            try {
                Thread.sleep(10000); // cada 10 segundos
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}
