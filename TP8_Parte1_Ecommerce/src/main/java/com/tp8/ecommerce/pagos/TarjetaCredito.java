/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tp8.ecommerce.pagos;

import com.tp8.ecommerce.PagoConDescuento;

public class TarjetaCredito implements PagoConDescuento {
    private final String numeroEnmascarado;
    private final double porcentajeDescuento;

    public TarjetaCredito(String numeroEnmascarado, double porcentajeDescuento) {
        this.numeroEnmascarado = numeroEnmascarado;
        this.porcentajeDescuento = porcentajeDescuento < 0 ? 0 : porcentajeDescuento;
    }

    @Override
    public double aplicarDescuento(double monto) {
        return monto * (1.0 - porcentajeDescuento);
    }

    @Override
    public boolean procesarPago(double monto) {
        System.out.printf("[Tarjeta %s] Pago procesado por $%.2f%n", numeroEnmascarado, monto);
        return true;
    }
}