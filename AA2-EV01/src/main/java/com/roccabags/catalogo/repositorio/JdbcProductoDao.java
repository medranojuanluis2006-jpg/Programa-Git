package com.roccabags.catalogo.repositorio;

import com.roccabags.catalogo.infraestructura.DatabaseConnection;
import com.roccabags.catalogo.modelo.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Implementa las consultas de productos con JDBC y parámetros preparados. */
public class JdbcProductoDao implements ProductoDao {
    private static final String COLUMNAS = "id, name, type, category, price, image, "
            + "hover_image, tag, color, is_active, position";

    private static final String SQL_LISTAR = "SELECT " + COLUMNAS
            + " FROM public.products ORDER BY position, id";
    private static final String SQL_BUSCAR = "SELECT " + COLUMNAS
            + " FROM public.products WHERE id = ?";
    private static final String SQL_INSERTAR = "INSERT INTO public.products "
            + "(name, type, category, price, image, hover_image, tag, color, is_active, position) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?) RETURNING id";
    private static final String SQL_ACTUALIZAR = "UPDATE public.products SET name = ?, type = ?, "
            + "category = ?, price = ?, image = ?, hover_image = ?, tag = ?, color = ?, "
            + "is_active = ?, position = ? WHERE id = ?";
    private static final String SQL_ELIMINAR = "DELETE FROM public.products WHERE id = ?";

    @Override
    public List<Producto> listarTodos() throws SQLException {
        List<Producto> productos = new ArrayList<>();
        try (Connection conexion = DatabaseConnection.obtenerConexion();
             PreparedStatement consulta = conexion.prepareStatement(SQL_LISTAR);
             ResultSet resultado = consulta.executeQuery()) {
            while (resultado.next()) {
                productos.add(mapearProducto(resultado));
            }
        }
        return productos;
    }

    @Override
    public Optional<Producto> buscarPorId(long id) throws SQLException {
        try (Connection conexion = DatabaseConnection.obtenerConexion();
             PreparedStatement consulta = conexion.prepareStatement(SQL_BUSCAR)) {
            consulta.setLong(1, id);
            try (ResultSet resultado = consulta.executeQuery()) {
                if (resultado.next()) {
                    return Optional.of(mapearProducto(resultado));
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public long insertar(Producto producto) throws SQLException {
        try (Connection conexion = DatabaseConnection.obtenerConexion();
             PreparedStatement consulta = conexion.prepareStatement(SQL_INSERTAR)) {
            asignarCampos(consulta, producto);
            try (ResultSet resultado = consulta.executeQuery()) {
                if (resultado.next()) {
                    return resultado.getLong("id");
                }
            }
        }
        throw new SQLException("La base de datos no devolvió el identificador del producto.");
    }

    @Override
    public boolean actualizar(Producto producto) throws SQLException {
        try (Connection conexion = DatabaseConnection.obtenerConexion();
             PreparedStatement consulta = conexion.prepareStatement(SQL_ACTUALIZAR)) {
            asignarCampos(consulta, producto);
            consulta.setLong(11, producto.id());
            return consulta.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminarPorId(long id) throws SQLException {
        try (Connection conexion = DatabaseConnection.obtenerConexion();
             PreparedStatement consulta = conexion.prepareStatement(SQL_ELIMINAR)) {
            consulta.setLong(1, id);
            return consulta.executeUpdate() > 0;
        }
    }

    private static void asignarCampos(PreparedStatement consulta, Producto producto) throws SQLException {
        consulta.setString(1, producto.nombre());
        consulta.setString(2, producto.tipo());
        consulta.setString(3, producto.categoria());
        consulta.setBigDecimal(4, producto.precio());
        consulta.setString(5, producto.imagen());
        if (producto.imagenHover() == null || producto.imagenHover().isBlank()) {
            consulta.setNull(6, Types.VARCHAR);
        } else {
            consulta.setString(6, producto.imagenHover());
        }
        consulta.setString(7, producto.etiqueta() == null ? "" : producto.etiqueta());
        consulta.setString(8, producto.color());
        consulta.setBoolean(9, producto.activo());
        consulta.setInt(10, producto.posicion());
    }

    private static Producto mapearProducto(ResultSet resultado) throws SQLException {
        return new Producto(
                resultado.getLong("id"),
                resultado.getString("name"),
                resultado.getString("type"),
                resultado.getString("category"),
                resultado.getBigDecimal("price"),
                resultado.getString("image"),
                resultado.getString("hover_image"),
                resultado.getString("tag"),
                resultado.getString("color"),
                resultado.getBoolean("is_active"),
                resultado.getInt("position"));
    }
}
