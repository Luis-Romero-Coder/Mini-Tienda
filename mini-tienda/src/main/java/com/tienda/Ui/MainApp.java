package com.tienda.Ui;

import com.tienda.Model.Producto;
import com.tienda.Service.InventarioServiceImp;
import javax.swing.*;
import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        InventarioServiceImp service = new InventarioServiceImp();
        int exitosas = 0;

        while (true) {
            String opcion = JOptionPane.showInputDialog(null,
                    "Mini-Tienda HU4\n\n" +
                            "1. Agregar producto\n" +
                            "2. Listar inventario\n" +
                            "3. Actualizar precio\n" +
                            "4. Actualizar stock\n" +
                            "5. Eliminar producto\n" +
                            "6. Buscar producto por nombre\n" +
                            "7. Salir",
                    "Menú Principal", JOptionPane.QUESTION_MESSAGE);

            if (opcion == null || opcion.equals("7")) {
                JOptionPane.showMessageDialog(null, "Operaciones exitosas: " + exitosas +
                        "\nGracias por usar Mini-Tienda.");
                break;
            }

            try {
                switch (opcion) {
                    case "1" -> {
                        String nombre = JOptionPane.showInputDialog("Nombre:");
                        double precio = Double.parseDouble(JOptionPane.showInputDialog("Precio:"));
                        int stock = Integer.parseInt(JOptionPane.showInputDialog("Stock:"));
                        service.agregarProducto(new Producto(null, nombre, precio, stock));
                        JOptionPane.showMessageDialog(null, "Producto agregado con éxito.");
                        exitosas++;
                    }
                    case "2" -> {
                        List<Producto> lista = service.listarProductos();
                        StringBuilder sb = new StringBuilder("Inventario:\n");
                        lista.forEach(p -> sb.append(p).append("\n"));
                        JOptionPane.showMessageDialog(null, sb.toString());
                    }
                    case "3" -> {
                        int id = Integer.parseInt(JOptionPane.showInputDialog("ID del producto:"));
                        double precio = Double.parseDouble(JOptionPane.showInputDialog("Nuevo precio:"));
                        service.actualizarPrecio(id, precio);
                        JOptionPane.showMessageDialog(null, "Precio actualizado.");
                        exitosas++;
                    }
                    case "4" -> {
                        int id = Integer.parseInt(JOptionPane.showInputDialog("ID del producto:"));
                        int stock = Integer.parseInt(JOptionPane.showInputDialog("Nuevo stock:"));
                        service.actualizarStock(id, stock);
                        JOptionPane.showMessageDialog(null, "Stock actualizado.");
                        exitosas++;
                    }
                    case "5" -> {
                        int id = Integer.parseInt(JOptionPane.showInputDialog("ID del producto a eliminar:"));
                        service.eliminarProducto(id);
                        JOptionPane.showMessageDialog(null, "Producto eliminado.");
                        exitosas++;
                    }
                    case "6" -> {
                        String nombre = JOptionPane.showInputDialog("Nombre del producto:");
                        Producto p = service.buscarPorNombre(nombre);
                        JOptionPane.showMessageDialog(null, "Encontrado: " + p);
                    }
                    default -> JOptionPane.showMessageDialog(null, "Opción inválida.");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}