package com.roccabags.catalogo.repositorio;

import com.roccabags.catalogo.modelo.Producto;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/** Define las operaciones CRUD del catálogo. */
public interface ProductoDao {
    List<Producto> listarTodos() throws SQLException;

    Optional<Producto> buscarPorId(long id) throws SQLException;

    long insertar(Producto producto) throws SQLException;

    boolean actualizar(Producto producto) throws SQLException;

    boolean eliminarPorId(long id) throws SQLException;
}
