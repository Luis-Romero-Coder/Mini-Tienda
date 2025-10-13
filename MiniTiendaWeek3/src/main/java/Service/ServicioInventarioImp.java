/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Model.Producto;
import Repository.ProductoRepositorioImp;
import Repository.Repositorio;
import java.util.List;
import java.util.stream.Collectors;

/**
 *
 * @author Coder
 */
public class ServicioInventarioImp implements ServicioInventario {
    private final Repositorio<Producto> repo = new ProductoRepositorioImp();

    @Override
    public void agregarProducto(String nombre, double precio, int stock) {
        repo.crear(new Producto(nombre, precio, stock));
    }

    @Override
    public void actualizarPrecio(int id, double nuevoPrecio) {
        Producto p = repo.buscarPorId(id);
        if (p != null) {
            p.setPrecio(nuevoPrecio);
            repo.actualizar(p);
        }
    }

    @Override
    public void actualizarStock(int id, int nuevoStock) {
        Producto p = repo.buscarPorId(id);
        if (p != null) {
            p.setStock(nuevoStock);
            repo.actualizar(p);
        }
    }

    @Override
    public void eliminarProducto(int id) {
        repo.eliminar(id);
    }

    @Override
    public List<Producto> buscarPorNombre(String nombre) {
        return repo.buscarTodos().stream()
                .filter(p -> p.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Producto> listarTodos() {
        return repo.buscarTodos();
    }
}
