package com.tienda.Repository;

import com.tienda.Model.Producto;
import java.util.List;
import java.util.Optional;

public interface ProductoRepository {
    void agregar(Producto producto) throws Exception;
    List<Producto> listar() throws Exception;
    void actualizarPrecio(int id, double nuevoPrecio) throws Exception;
    void actualizarStock(int id, int nuevoStock) throws Exception;
    void eliminar(int id) throws Exception;
    Optional<Producto> buscarPorNombre(String nombre) throws Exception;
}