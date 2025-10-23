/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tp8.ecommerce;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pedido implements Pagable {
    private final Cliente cliente;
    private final List<Producto> productos = new ArrayList<>();
    private EstadoPedido estado = EstadoPedido.CREADO;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
    }

    public void agregarProducto(Producto p) { productos.add(p); }
    public List<Producto> getProductos() { return Collections.unmodifiableList(productos); }
    public EstadoPedido getEstado() { return estado; }
    public Cliente getCliente() { return cliente; }

    @Override
    public double calcularTotal() {
        return productos.stream().mapToDouble(Producto::calcularTotal).sum();
    }

    public void cambiarEstado(EstadoPedido nuevo, String detalle) {
        this.estado = nuevo;

        cliente.notificarCambioEstado(nuevo.name(), detalle);
    }
}