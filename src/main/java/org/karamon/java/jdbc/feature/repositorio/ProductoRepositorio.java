package org.karamon.java.jdbc.feature.repositorio;

import org.karamon.java.jdbc.feature.model.Producto;
import org.karamon.java.jdbc.util.ConexionBaseDatos;

import java.sql.*;
import java.sql.Date;
import java.util.*;

public class ProductoRepositorio implements Repositorio<Producto> {
    private Connection getConnection() throws SQLException {
        return ConexionBaseDatos.getInstance();
    }

    @Override
    public List<Producto> listar() {
        final String SQL_SELECT = "SELECT * FROM productos";
        List<Producto> productos = new ArrayList<>();
        try (Statement statement = getConnection().createStatement();
             ResultSet resultSet = statement.executeQuery(SQL_SELECT)) {

            while (resultSet.next()) {
                Producto producto = crearProducto(resultSet);
                productos.add(producto);
            }

        } catch (SQLException sqlException) {
            System.err.println("Error al consultar la tabla de productos.\nPor favor, inténtalo más tarde.");
        }
        return productos;
    }

    @Override
    public Producto porId(Long id) {
        final String SQL_WHERE = "SELECT * FROM productos WHERE id=?";
        Producto producto = null;
        try (PreparedStatement preparedStatement = getConnection().prepareStatement(SQL_WHERE)) {
            preparedStatement.setLong(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery(SQL_WHERE)) {
                if (resultSet.next()) {
                    producto = crearProducto(resultSet);
                }
            }
        } catch (SQLException sqlException) {
            System.err.println("Error al consultar el producto con ID " + id
                    + " en la tabla de productos.\nPor favor, introduzca un ID correcto.");
        }
        return producto;
    }

    @Override
    public void guardar(Producto producto) {
        String sql;
        if (producto.getId() != null && producto.getId() > 0) {
            sql = "UPDATE productos SET nombre=?,precio=? WHERE id=?";
        } else {
            sql = "INSERT INTO productos(nombre,precio,fecha_registro) values(?,?,?)";
        }
        try (PreparedStatement preparedStatement = getConnection().prepareStatement(sql)) {
            preparedStatement.setString(1, producto.getNombre());
            preparedStatement.setInt(2, producto.getPrecio());
            if (producto.getId() != null && producto.getId() > 0) {
                preparedStatement.setLong(3, producto.getId());
                System.err.println("Error al actualizar el producto en la tabla de productos con ID " + producto.getId() + " .\nPor favor, inténtalo más tarde.");
            } else {
                preparedStatement.setDate(3, new Date(producto.getFechaRegistro().getTime()));
                System.err.println("Error al insertar el producto en la tabla de productos.\nPor favor, inténtalo más tarde.");
            }
            preparedStatement.executeUpdate();
        } catch (SQLException sqlException) {
            System.err.println("Error de acceso a la base de datos de para insertar/actualizar, por favor intentalo más tarde.");
        }
    }

    @Override
    public void eliminar(Long id) {
        final String SQL_DELETE = "DELETE FROM productos WHERE id=?";
        try (PreparedStatement preparedStatement = getConnection().prepareStatement(SQL_DELETE)) {
            preparedStatement.setLong(1, id);
            preparedStatement.executeUpdate();

        } catch (SQLException sqlException) {
            System.err.println("ERROR AL ELIMINAR EL PRODUCTO CON ID " + id + ", por favor comprueba que exista un producto con este id ");
        }

    }

    private static Producto crearProducto(ResultSet resultSet) throws SQLException {
        Producto producto = new Producto();
        producto.setId(resultSet.getLong("id"));
        producto.setNombre(resultSet.getString("nombre"));
        producto.setPrecio(resultSet.getInt("precio"));
        producto.setFechaRegistro(resultSet.getDate("fecha_registro"));
        return producto;
    }
}
