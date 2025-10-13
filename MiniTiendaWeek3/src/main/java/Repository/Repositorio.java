/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repository;

import java.util.List;

/**
 *
 * @author Coder
 */
public interface Repositorio<T> {
    void crear(T t);
    T buscarPorId(int id);
    List<T> buscarTodos();
    void actualizar(T t);
    void eliminar(int id);
}
