package com.tienda.Service;

import com.tienda.Model.Producto;
import com.tienda.Repository.ProductoRepository;
import com.tienda.Repository.ProductoRepositoryImp;
import com.tienda.Exceptions.*;

import java.util.List;
import java.util.Optional;

public class InventarioServiceImp implements InventarioServiceLocal {
    private final ProductoRepository repo = new ProductoRepositoryImp();

    @Override
    public void agregarProducto(Producto producto) throws Exception {
        if (producto.getNombre() == null || producto.getNombre().isBlank())
            throw new DatoInvalidoException("El nombre no puede estar vacío.");
        if (producto.getPrecio() <= 0)
            throw new DatoInvalidoException("El precio debe ser mayor que cero.");
        if (producto.getStock() < 0)
            throw new DatoInvalidoException("El stock no puede ser negativo.");

        Optional<Producto> existente = repo.buscarPorNombre(producto.getNombre());
        if (existente.isPresent())
            throw new DuplicadoException("Ya existe un producto con ese nombre.");

        repo.agregar(producto);
    }

    @Override
    public List<Producto> listarProductos() throws Exception {
        return repo.listar();
    }

    @Override
    public void actualizarPrecio(int id, double nuevoPrecio) throws Exception {
        if (nuevoPrecio <= 0) throw new DatoInvalidoException("Precio inválido.");
        repo.actualizarPrecio(id, nuevoPrecio);
    }

    @Override
    public void actualizarStock(int id, int nuevoStock) throws Exception {
        if (nuevoStock < 0) throw new DatoInvalidoException("Stock inválido.");
        repo.actualizarStock(id, nuevoStock);
    }

    @Override
    public void eliminarProducto(int id) throws Exception {
        repo.eliminar(id);
    }

    @Override
    public Producto buscarPorNombre(String nombre) throws Exception {
        Optional<Producto> p = repo.buscarPorNombre(nombre);
        if (p.isEmpty()) throw new DatoInvalidoException("Producto no encontrado.");
        return p.get();
    }
}