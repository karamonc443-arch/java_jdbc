
package org.karamon.java.jdbc.feature.repositorio;

import org.karamon.java.jdbc.feature.model.Producto;
import org.karamon.java.jdbc.util.ConexionBaseDatos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepositorioB implements Repositorio<Producto> {

    private Connection getConnection() throws SQLException {
        return ConexionBaseDatos.getInstance();
    }

    @Override
    public List<Producto> listar() {
        final String SQL_SELECT = "SELECT id, nombre, precio, fecha_registro FROM productos";

        List<Producto> productos = new ArrayList<>();

        try (Statement statement = getConnection().createStatement();
             ResultSet resultSet = statement.executeQuery(SQL_SELECT)) {

            while (resultSet.next()) {
                Producto producto = crearProducto(resultSet);
                productos.add(producto);
            }

        } catch (SQLException sqlException) {
            System.err.println("Error al consultar la tabla de productos.\n"
                    + "Por favor, inténtalo más tarde.");
            sqlException.printStackTrace();
        }

        return productos;
    }

    @Override
    public Producto porId(Long id) {
        final String SQL_WHERE = "SELECT * FROM productos WHERE id=?";

        Producto producto = null;

        try (PreparedStatement preparedStatement = getConnection().prepareStatement(SQL_WHERE)) {

            preparedStatement.setLong(1, id);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    producto = crearProducto(resultSet);
                }
            }

        } catch (SQLException sqlException) {
            System.err.println("Error al consultar el producto con ID " + id
                    + " en la tabla de productos.\n"
                    + "Por favor, inténtalo más tarde.");
            sqlException.printStackTrace();
        }

        return producto;
    }

    @Override
    public void guardar(Producto producto) {
        String sql;

        boolean actualizar = producto.getId() != null && producto.getId() > 0;

        if (actualizar) {
            sql = "UPDATE productos SET nombre=?, precio=? WHERE id=?";
        } else {
            sql = "INSERT INTO productos(nombre, precio, fecha_registro) VALUES(?,?,?)";
        }

        try (PreparedStatement preparedStatement = getConnection().prepareStatement(sql)) {

            preparedStatement.setString(1, producto.getNombre());
            preparedStatement.setInt(2, producto.getPrecio());

            if (actualizar) {
                preparedStatement.setLong(3, producto.getId());
            } else {
                preparedStatement.setDate(3, new Date(producto.getFechaRegistro().getTime()));
            }

            int registrosAfectados = preparedStatement.executeUpdate();

            if (registrosAfectados == 0) {
                System.err.println("No se pudo guardar el producto en la base de datos.");
            }

        } catch (SQLException sqlException) {

            if (actualizar) {
                System.err.println("Error al actualizar el producto con ID "
                        + producto.getId() + ".\n"
                        + "Por favor, inténtalo más tarde.");
            } else {
                System.err.println("Error al insertar el producto en la tabla de productos.\n"
                        + "Por favor, inténtalo más tarde.");
            }

            sqlException.printStackTrace();
        }
    }

    @Override
    public void eliminar(Long id) {
        final String SQL_DELETE = "DELETE FROM productos WHERE id=?";

        try (PreparedStatement preparedStatement = getConnection().prepareStatement(SQL_DELETE)) {

            preparedStatement.setLong(1, id);

            int registrosAfectados = preparedStatement.executeUpdate();

            if (registrosAfectados == 0) {
                System.err.println("No se encontró ningún producto con ID " + id + ".");
            }

        } catch (SQLException sqlException) {
            System.err.println("Error al eliminar el producto con ID " + id + ".\n"
                    + "Por favor, inténtalo más tarde.");
            sqlException.printStackTrace();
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
