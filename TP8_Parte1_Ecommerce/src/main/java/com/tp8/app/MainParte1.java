/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tp8.app;
import com.tp8.ecommerce.*;
import com.tp8.ecommerce.pagos.PayPal;
import com.tp8.ecommerce.pagos.TarjetaCredito;

public class MainParte1 {
    public static void main(String[] args) {

        Cliente cli = new Cliente("Ana", "ana@mail.com");
        Pedido pedido = new Pedido(cli);

        pedido.agregarProducto(new Producto("Teclado Mecánico", 25000));
        pedido.agregarProducto(new Producto("Mouse Inalámbrico", 15000));
        pedido.agregarProducto(new Producto("Pad XXL", 5000));


        double total = pedido.calcularTotal();
        System.out.printf("Total del pedido: $%.2f%n", total);


        TarjetaCredito tarjeta = new TarjetaCredito("****-****-****-1234", 0.05);
        double totalConDesc = tarjeta.aplicarDescuento(total);
        if (tarjeta.procesarPago(totalConDesc)) {
            pedido.cambiarEstado(EstadoPedido.PAGADO,
                    String.format("Tarjeta aprobada. Total con descuento: $%.2f", totalConDesc));
        }


        pedido.cambiarEstado(EstadoPedido.ENVIADO, "Pedido despachado por OCA.");
        pedido.cambiarEstado(EstadoPedido.COMPLETADO, "¡Gracias por tu compra!");


        PayPal pp = new PayPal("usuario@paypal.com");
        pp.procesarPago(1999.99);
    }
}