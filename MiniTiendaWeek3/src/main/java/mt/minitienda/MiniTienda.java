/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mt.minitienda;

import javax.swing.*;
import Service.ServicioInventarioImp;
import Service.ServicioInventario;
import Model.Producto;
import java.util.List;

/**
 *
 * @author Coder
 */
public class MiniTienda {

    public static void main(String[] args) {
        ServicioInventario servicio = new ServicioInventarioImp();

        int altas = 0, bajas = 0, actualizaciones = 0;
        boolean continuar = true;

        while (continuar) {
            String opcion = JOptionPane.showInputDialog("""
                    === Mini-Tienda ===
                    1. Agregar producto
                    2. Listar inventario
                    3. Actualizar precio
                    4. Actualizar stock
                    5. Eliminar producto
                    6. Buscar producto por nombre
                    7. Salir
                    """);

            if (opcion == null) break;

            try {
                switch (opcion) {
                    case "1" -> {
                        String nombre = JOptionPane.showInputDialog("Nombre:");
                        double precio = Double.parseDouble(JOptionPane.showInputDialog("Precio:"));
                        int stock = Integer.parseInt(JOptionPane.showInputDialog("Stock:"));
                        servicio.agregarProducto(nombre, precio, stock);
                        JOptionPane.showMessageDialog(null, "Producto agregado.");
                        altas++;
                    }
                    case "2" -> {
                        List<Producto> lista = servicio.listarTodos();
                        JOptionPane.showMessageDialog(null,
                                lista.isEmpty() ? "Inventario vacío" :
                                        lista.stream().map(Producto::toString).reduce("", (a, b) -> a + "\n" + b));
                    }
                    case "3" -> {
                        int id = Integer.parseInt(JOptionPane.showInputDialog("ID del producto:"));
                        double nuevoPrecio = Double.parseDouble(JOptionPane.showInputDialog("Nuevo precio:"));
                        servicio.actualizarPrecio(id, nuevoPrecio);
                        JOptionPane.showMessageDialog(null, "Precio actualizado.");
                        actualizaciones++;
                    }
                    case "4" -> {
                        int id = Integer.parseInt(JOptionPane.showInputDialog("ID del producto:"));
                        int nuevoStock = Integer.parseInt(JOptionPane.showInputDialog("Nuevo stock:"));
                        servicio.actualizarStock(id, nuevoStock);
                        JOptionPane.showMessageDialog(null, "Stock actualizado.");
                        actualizaciones++;
                    }
                    case "5" -> {
                        int id = Integer.parseInt(JOptionPane.showInputDialog("ID del producto:"));
                        servicio.eliminarProducto(id);
                        JOptionPane.showMessageDialog(null, "Producto eliminado.");
                        bajas++;
                    }
                    case "6" -> {
                        String nombre = JOptionPane.showInputDialog("Nombre a buscar:");
                        List<Producto> resultados = servicio.buscarPorNombre(nombre);
                        JOptionPane.showMessageDialog(null,
                                resultados.isEmpty() ? "Sin resultados." :
                                        resultados.stream().map(Producto::toString).reduce("", (a, b) -> a + "\n" + b));
                    }
                    case "7" -> {
                        continuar = false;
                        JOptionPane.showMessageDialog(null,
                                "Resumen:\nAltas: " + altas + "\nBajas: " + bajas + "\nActualizaciones: " + actualizaciones);
                    }
                    default -> JOptionPane.showMessageDialog(null, "Opción no válida.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Ingresa números válidos.");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }
        }
    }
}
