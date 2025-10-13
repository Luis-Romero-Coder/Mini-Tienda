package com.tienda.Repository;

import com.tienda.Model.Producto;
import com.tienda.Exceptions.PersistenciaException;
import java.sql.*;
import java.util.*;

public class ProductoRepositoryImp implements ProductoRepository {

    private static final String URL = "jdbc:sqlite:mini_tienda.db";

    public ProductoRepositoryImp() {
        try (Connection conn = DriverManager.getConnection(URL);
             Statement st = conn.createStatement()) {
            st.executeUpdate("CREATE TABLE IF NOT EXISTS productos (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "nombre TEXT UNIQUE NOT NULL," +
                    "precio REAL NOT NULL," +
                    "stock INTEGER NOT NULL)");
        } catch (SQLException e) {
            throw new RuntimeException("Error inicializando la base de datos", e);
        }
    }

    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    @Override
    public void agregar(Producto p) throws PersistenciaException {
        String sql = "INSERT INTO productos(nombre, precio, stock) VALUES(?,?,?)";
        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.setInt(3, p.getStock());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar producto", e);
        }
    }

    @Override
    public List<Producto> listar() throws PersistenciaException {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM productos";
        try (Connection conn = conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Producto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDouble("precio"),
                        rs.getInt("stock")));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar productos", e);
        }
        return lista;
    }

    @Override
    public void actualizarPrecio(int id, double nuevoPrecio) throws PersistenciaException {
        String sql = "UPDATE productos SET precio = ? WHERE id = ?";
        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, nuevoPrecio);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar precio", e);
        }
    }

    @Override
    public void actualizarStock(int id, int nuevoStock) throws PersistenciaException {
        String sql = "UPDATE productos SET stock = ? WHERE id = ?";
        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nuevoStock);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar stock", e);
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {
        String sql = "DELETE FROM productos WHERE id = ?";
        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar producto", e);
        }
    }

    @Override
    public Optional<Producto> buscarPorNombre(String nombre) throws PersistenciaException {
        String sql = "SELECT * FROM productos WHERE nombre = ?";
        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return Optional.of(new Producto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDouble("precio"),
                        rs.getInt("stock")));
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar producto", e);
        }
    }
}