/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.minitiendaweek1;

import javax.swing.*;
import java.util.*;

/**
 *
 * @author Coder
 */
public class MiniTiendaWeek1 {
    private static ArrayList<String> nombres = new ArrayList<>();
    private static double[] precios = new double[0];
    private static HashMap<String, Integer> stock = new HashMap<>();

    private static double totalCompras = 0;

    public static void main(String[] args) {
        String opcion;
        do {
            opcion = JOptionPane.showInputDialog("""
                    --- MENÚ PRINCIPAL ---
                    1. Agregar producto
                    2. Listar inventario
                    3. Comprar producto
                    4. Mostrar estadísticas
                    5. Buscar producto
                    6. Salir (mostrar ticket)
                    """);

            if (opcion == null) break; // salir si cancela

            switch (opcion) {
                case "1" -> agregarProducto();
                case "2" -> listarInventario();
                case "3" -> comprarProducto();
                case "4" -> mostrarEstadisticas();
                case "5" -> buscarProducto();
                case "6" -> salir();
                default -> JOptionPane.showMessageDialog(null, "Opción no válida.");
            }
        } while (!"6".equals(opcion));
    }

    // ========== Métodos utilitarios ==========
    private static void agregarProducto() {
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del producto:");
        if (nombre == null || nombre.isBlank()) {
            JOptionPane.showMessageDialog(null, "Nombre inválido.");
            return;
        }
        if (nombres.contains(nombre)) {
            JOptionPane.showMessageDialog(null, "El producto ya existe.");
            return;
        }

        double precio;
        try {
            precio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el precio del producto:"));
            if (precio <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Precio inválido.");
            return;
        }

        int cantidad;
        try {
            cantidad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el stock inicial:"));
            if (cantidad < 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Cantidad inválida.");
            return;
        }

        // Guardar datos
        nombres.add(nombre);
        precios = expandPrecios(precios, precio);
        stock.put(nombre, cantidad);
        JOptionPane.showMessageDialog(null, "Producto agregado exitosamente.");
    }

    private static void listarInventario() {
        if (nombres.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay productos en inventario.");
            return;
        }

        StringBuilder sb = new StringBuilder("--- INVENTARIO ---\n");
        for (int i = 0; i < nombres.size(); i++) {
            sb.append(String.format("%d. %s - $%.2f - Stock: %d\n",
                    i + 1, nombres.get(i), precios[i], stock.get(nombres.get(i))));
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }

    private static void comprarProducto() {
        if (nombres.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay productos disponibles.");
            return;
        }

        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del producto a comprar:");
        if (nombre == null) return;

        int index = indexOfNombre(nombre);
        if (index == -1) {
            JOptionPane.showMessageDialog(null, "Producto no encontrado.");
            return;
        }

        String nombreReal = nombres.get(index);
        int disponible = stock.get(nombreReal);

        if (disponible <= 0) {
            JOptionPane.showMessageDialog(null, "No hay stock disponible.");
            return;
        }

        int cantidad;
        try {
            cantidad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad a comprar:"));
            if (cantidad <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Cantidad inválida.");
            return;
        }

        if (cantidad > disponible) {
            JOptionPane.showMessageDialog(null, "Stock insuficiente. Disponible: " + disponible);
            return;
        }

        double subtotal = precios[index] * cantidad;
        int nuevoStock = disponible - cantidad;
        stock.put(nombreReal, nuevoStock);
        totalCompras += subtotal;

        JOptionPane.showMessageDialog(null, String.format("""
                Compra exitosa.
                Producto: %s
                Cantidad: %d
                Total: $%.2f
                """, nombreReal, cantidad, subtotal));
    }

    private static void mostrarEstadisticas() {
        if (nombres.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay productos para analizar.");
            return;
        }

        double min = precios[0], max = precios[0];
        String prodMin = nombres.get(0), prodMax = nombres.get(0);

        for (int i = 1; i < precios.length; i++) {
            if (precios[i] < min) {
                min = precios[i];
                prodMin = nombres.get(i);
            }
            if (precios[i] > max) {
                max = precios[i];
                prodMax = nombres.get(i);
            }
        }

        JOptionPane.showMessageDialog(null, String.format("""
                --- ESTADÍSTICAS ---
                Más barato: %s - $%.2f
                Más caro: %s - $%.2f
                """, prodMin, min, prodMax, max));
    }

    private static void buscarProducto() {
        if (nombres.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay productos en inventario.");
            return;
        }

        String termino = JOptionPane.showInputDialog("Ingrese parte o todo el nombre a buscar:");
        if (termino == null || termino.isBlank()) return;

        StringBuilder sb = new StringBuilder("Resultados:\n");
        boolean encontrado = false;

        for (int i = 0; i < nombres.size(); i++) {
            if (nombres.get(i).toLowerCase().contains(termino.toLowerCase())) {
                sb.append(String.format("%s - $%.2f - Stock: %d\n",
                        nombres.get(i), precios[i], stock.get(nombres.get(i))));
                encontrado = true;
            }
        }

        if (encontrado)
            JOptionPane.showMessageDialog(null, sb.toString());
        else
            JOptionPane.showMessageDialog(null, "No se encontraron coincidencias.");
    }

    private static void salir() {
        JOptionPane.showMessageDialog(null, String.format("""
                --- TICKET FINAL ---
                Total de compras: $%.2f
                ¡Gracias por su visita!
                """, totalCompras));
        System.exit(0);
    }

    // ========== Métodos de apoyo ==========
    private static double[] expandPrecios(double[] original, double nuevoPrecio) {
        double[] nuevo = Arrays.copyOf(original, original.length + 1);
        nuevo[nuevo.length - 1] = nuevoPrecio;
        return nuevo;
    }

    private static int indexOfNombre(String nombre) {
        for (int i = 0; i < nombres.size(); i++) {
            if (nombres.get(i).equalsIgnoreCase(nombre)) {
                return i;
            }
        }
        return -1;
    }
}
