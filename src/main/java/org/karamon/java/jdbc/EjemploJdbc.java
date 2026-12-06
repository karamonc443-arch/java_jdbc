
package org.karamon.java.jdbc;

import org.karamon.java.jdbc.feature.model.Producto;
import org.karamon.java.jdbc.feature.repositorio.ProductoRepositorioB;
import org.karamon.java.jdbc.feature.repositorio.Repositorio;
import org.karamon.java.jdbc.util.ConexionBaseDatos;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Date;

public class EjemploJdbc {

    public static void main(String[] args) {

        try (Connection conn = ConexionBaseDatos.getInstance()) {

            Repositorio<Producto> repositorio = new ProductoRepositorioB();

            // listarProductos(repositorio);

            consultarProductoPorId(repositorio);

            // insertarProducto(repositorio);

            //actualizarProducto(repositorio);

            //eliminarProducto(repositorio);

            // listarProductos(repositorio);

        } catch (SQLException sqlException) {
            System.err.println("Error al conectar con la base de datos.");
            sqlException.printStackTrace();
        }
    }

    // READ: Listar todos los productos
    private static void listarProductos(Repositorio<Producto> repositorio) {

        System.out.println("\n=============== LISTAR PRODUCTOS ===============");

        repositorio.listar().forEach(System.out::println);
    }

    // READ: Consultar producto por ID
    private static void consultarProductoPorId(Repositorio<Producto> repositorio) {

        System.out.println("\n=============== CONSULTAR PRODUCTO POR ID ===============");

        System.out.println(repositorio.porId(4L));
    }

    // CREATE: Insertar un producto
    private static void insertarProducto(Repositorio<Producto> repositorio) {

        System.out.println("\n=============== INSERTAR PRODUCTO ===============");

        Producto producto = new Producto();

        producto.setNombre("Teclado mecánico");
        producto.setPrecio(500);
        producto.setFechaRegistro(new Date());

        repositorio.guardar(producto);

        System.out.println("Producto guardado correctamente.");
    }

    // UPDATE: Actualizar un producto
    private static void actualizarProducto(Repositorio<Producto> repositorio) {

        System.out.println("\n=============== ACTUALIZAR PRODUCTO ===============");

        Producto producto = new Producto();

        producto.setId(4L);
        producto.setNombre("Teclado Razer");
        producto.setPrecio(700);

        repositorio.guardar(producto);

        System.out.println("Producto actualizado correctamente.");
    }

    // DELETE: Eliminar un producto
    private static void eliminarProducto(Repositorio<Producto> repositorio) {

        System.out.println("\n=============== ELIMINAR PRODUCTO ===============");

        repositorio.eliminar(3L);

        System.out.println("Operación de eliminación finalizada.");
    }
}
