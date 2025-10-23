/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tp8.ecommerce.pagos;

import com.tp8.ecommerce.Pago;

public class PayPal implements Pago {
    private final String emailCuenta;

    public PayPal(String emailCuenta) {
        this.emailCuenta = emailCuenta;
    }

    @Override
    public boolean procesarPago(double monto) {
        System.out.printf("[PayPal %s] Pago procesado por $%.2f%n", emailCuenta, monto);
        return true;
    }
}
