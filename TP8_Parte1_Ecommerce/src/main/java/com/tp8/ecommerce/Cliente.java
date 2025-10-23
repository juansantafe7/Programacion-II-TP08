/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tp8.ecommerce;

public class Cliente implements Notificable {
    private final String nombre;
    private final String email;

    public Cliente(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }

    public String getNombre() { return nombre; }
    public String getEmail() { return email; }

    @Override
    public void notificarCambioEstado(String nuevoEstado, String detalle) {
        System.out.printf("[NOTIFICACIÓN a %s <%s>] Estado: %s | %s%n",
                nombre, email, nuevoEstado, detalle == null ? "" : detalle);
    }
}