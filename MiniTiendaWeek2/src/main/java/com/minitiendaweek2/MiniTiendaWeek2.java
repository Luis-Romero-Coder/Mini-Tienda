/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.minitiendaweek2;

import javax.swing.JOptionPane;

/**
 *
 * @author Coder
 */
public class MiniTiendaWeek2 {

    public static void main(String[] args) {
        Inventario inventario = new Inventario();
        boolean salir = false;

        while (!salir) {
            String opcion = JOptionPane.showInputDialog(null,
                    "=== MENÚ PRINCIPAL ===\n"
                    + "1. Agregar producto\n"
                    + "2. Listar inventario\n"
                    + "3. Comprar producto\n"
                    + "4. Mostrar estadísticas\n"
                    + "5. Buscar producto\n"
                    + "6. Salir\n\n"
                    + "Elige una opción:",
                    "MiniTienda", JOptionPane.PLAIN_MESSAGE);

            if (opcion == null) break; // Cancelar = salir

            switch (opcion) {
                case "1":
                    inventario.agregarProducto();
                    break;
                case "2":
                    inventario.listarProductos();
                    break;
                case "3":
                    inventario.comprarProducto();
                    break;
                case "4":
                    inventario.mostrarEstadisticas();
                    break;
                case "5":
                    inventario.buscarProducto();
                    break;
                case "6":
                    salir = true;
                    JOptionPane.showMessageDialog(null, inventario.generarTicketFinal(),
                            "Ticket final", JOptionPane.INFORMATION_MESSAGE);
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida.");
            }
        }

        JOptionPane.showMessageDialog(null, "¡Gracias por usar MiniTienda!");
    }
}
