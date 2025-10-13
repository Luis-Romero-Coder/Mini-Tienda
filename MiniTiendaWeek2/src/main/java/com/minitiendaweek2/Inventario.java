/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minitiendaweek2;

import java.util.*;
import javax.swing.JOptionPane;

/**
 *
 * @author Coder
 */
public class Inventario {
     private ArrayList<Producto> productos = new ArrayList<>();
    private HashMap<String, Integer> stock = new HashMap<>();
    private double totalCompras = 0.0;


    // AGREGAR PRODUCTO

    public void agregarProducto() {
        try {
            String tipo = JOptionPane.showInputDialog(
                    "Tipo de producto:\n1. Alimento\n2. Electrodoméstico");

            if (tipo == null) return;

            String nombre = JOptionPane.showInputDialog("Nombre del producto:");
            if (nombre == null || nombre.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Nombre inválido.");
                return;
            }

            // Validar duplicado
            for (Producto p : productos) {
                if (p.getNombre().equalsIgnoreCase(nombre)) {
                    JOptionPane.showMessageDialog(null, "El producto ya existe.");
                    return;
                }
            }

            double precio = Double.parseDouble(JOptionPane.showInputDialog("Precio del producto:"));
            if (precio < 0) {
                JOptionPane.showMessageDialog(null, "El precio no puede ser negativo.");
                return;
            }

            int cantidad = Integer.parseInt(JOptionPane.showInputDialog("Stock inicial:"));
            if (cantidad < 0) {
                JOptionPane.showMessageDialog(null, "El stock no puede ser negativo.");
                return;
            }

            Producto nuevo = null;
            if (tipo.equals("1")) {
                nuevo = new Alimento(nombre, precio);
            } else if (tipo.equals("2")) {
                nuevo = new Electrodomestico(nombre, precio);
            } else {
                JOptionPane.showMessageDialog(null, "Tipo no válido.");
                return;
            }

            productos.add(nuevo);
            stock.put(nombre, cantidad);
            JOptionPane.showMessageDialog(null, "Producto agregado correctamente.");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Valor numérico inválido.");
        }
    }


    // LISTAR INVENTARIO

    public void listarProductos() {
        if (productos.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay productos registrados.");
            return;
        }

        StringBuilder sb = new StringBuilder("=== INVENTARIO ===\n");
        for (Producto p : productos) {
            sb.append(String.format("%s | $%.2f | Stock: %d | %s\n",
                    p.getNombre(), p.getPrecio(), stock.get(p.getNombre()), p.getDescripcion()));
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }


    // COMPRAR PRODUCTO

    public void comprarProducto() {
        if (productos.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay productos para comprar.");
            return;
        }

        String nombre = JOptionPane.showInputDialog("Nombre del producto a comprar:");
        if (nombre == null) return;

        Producto encontrado = null;
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                encontrado = p;
                break;
            }
        }

        if (encontrado == null) {
            JOptionPane.showMessageDialog(null, "Producto no encontrado.");
            return;
        }

        int disponible = stock.get(encontrado.getNombre());
        int cantidad = 0;

        try {
            cantidad = Integer.parseInt(JOptionPane.showInputDialog(
                    "Cantidad a comprar (disponible: " + disponible + "):"));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Cantidad inválida.");
            return;
        }

        if (cantidad <= 0) {
            JOptionPane.showMessageDialog(null, "La cantidad debe ser mayor a 0.");
            return;
        }

        if (cantidad > disponible) {
            JOptionPane.showMessageDialog(null, "Stock insuficiente.");
            return;
        }

        // Actualizar stock y total
        stock.put(encontrado.getNombre(), disponible - cantidad);
        double subtotal = encontrado.getPrecio() * cantidad;
        totalCompras += subtotal;

        JOptionPane.showMessageDialog(null,
                String.format("Compra realizada:\n%s x%d = $%.2f", 
                        encontrado.getNombre(), cantidad, subtotal));
    }


    // MOSTRAR ESTADÍSTICAS

    public void mostrarEstadisticas() {
        if (productos.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay productos registrados.");
            return;
        }

        Producto masCaro = productos.get(0);
        Producto masBarato = productos.get(0);

        for (Producto p : productos) {
            if (p.getPrecio() > masCaro.getPrecio()) masCaro = p;
            if (p.getPrecio() < masBarato.getPrecio()) masBarato = p;
        }

        String msg = String.format(
                "Producto más caro: %s ($%.2f)\nProducto más barato: %s ($%.2f)",
                masCaro.getNombre(), masCaro.getPrecio(),
                masBarato.getNombre(), masBarato.getPrecio());

        JOptionPane.showMessageDialog(null, msg);
    }


    // BUSCAR PRODUCTO

    public void buscarProducto() {
        if (productos.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay productos registrados.");
            return;
        }

        String filtro = JOptionPane.showInputDialog("Buscar por nombre:");
        if (filtro == null || filtro.trim().isEmpty()) return;

        StringBuilder sb = new StringBuilder("=== RESULTADOS ===\n");
        boolean encontrado = false;

        for (Producto p : productos) {
            if (p.getNombre().toLowerCase().contains(filtro.toLowerCase())) {
                sb.append(String.format("%s | $%.2f | Stock: %d | %s\n",
                        p.getNombre(), p.getPrecio(), stock.get(p.getNombre()), p.getDescripcion()));
                encontrado = true;
            }
        }

        if (!encontrado) {
            JOptionPane.showMessageDialog(null, "No se encontraron coincidencias.");
        } else {
            JOptionPane.showMessageDialog(null, sb.toString());
        }
    }

    // TICKET FINAL
    public String generarTicketFinal() {
        return String.format("Total de compras realizadas: $%.2f", totalCompras);
    }
}
