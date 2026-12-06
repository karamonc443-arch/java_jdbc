package org.karamon.java.jdbc;


import org.karamon.java.jdbc.feature.model.Producto;
import org.karamon.java.jdbc.feature.repositorio.ProductoRepositorioB;
import org.karamon.java.jdbc.feature.repositorio.Repositorio;
import org.karamon.java.jdbc.util.ConexionBaseDatos;

import java.sql.Connection;
import java.sql.SQLException;

public class EjemploJdbcUpdate {

    public static void main(String[] args) {
        try (Connection conn = ConexionBaseDatos.getInstance()) {
            Repositorio<Producto> repositorio = new ProductoRepositorioB();
            System.out.println("=============== LISTAR TODO ===============");
            repositorio.listar().forEach(System.out::println);
            System.out.println("=============== LISTAR POR ID ===============");
            System.out.println(repositorio.porId(2L));
            System.out.println("=============== ACTUALIZAR PRODUCTO ===============");
            Producto producto = new Producto();
            producto.setId(4L);
            producto.setNombre("Teclado Razer");
            producto.setPrecio(700);
            repositorio.guardar(producto);
            System.out.println("Producto actualizado con éxito");
            repositorio.listar().forEach(System.out::println);
            //  System.out.println("=============== ELIMINAR PRODUCTO ===============");
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
    }
}
