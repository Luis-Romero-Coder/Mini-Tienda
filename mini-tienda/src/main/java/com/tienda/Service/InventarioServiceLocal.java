package com.tienda.Service;

import com.tienda.Model.Producto;
import java.util.List;

public interface InventarioServiceLocal {
    void agregarProducto(Producto producto) throws Exception;
    List<Producto> listarProductos() throws Exception;
    void actualizarPrecio(int id, double nuevoPrecio) throws Exception;
    void actualizarStock(int id, int nuevoStock) throws Exception;
    void eliminarProducto(int id) throws Exception;
    Producto buscarPorNombre(String nombre) throws Exception;
}