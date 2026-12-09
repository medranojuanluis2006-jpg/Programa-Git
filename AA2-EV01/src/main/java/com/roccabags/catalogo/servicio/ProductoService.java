package com.roccabags.catalogo.servicio;

import com.roccabags.catalogo.modelo.Producto;
import com.roccabags.catalogo.repositorio.ProductoDao;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/** Aplica las reglas del catálogo antes de delegar las operaciones al DAO. */
public class ProductoService {
    private static final Set<String> CATEGORIAS_VALIDAS = Set.of("Tote", "Bandolera", "Manos libres");
    private final ProductoDao productoDao;

    public ProductoService(ProductoDao productoDao) {
        this.productoDao = productoDao;
    }

    public List<Producto> listarProductos() throws SQLException {
        return productoDao.listarTodos();
    }

    public Optional<Producto> buscarProducto(long id) throws SQLException {
        validarId(id);
        return productoDao.buscarPorId(id);
    }

    public long crearProducto(Producto producto) throws SQLException {
        validarProducto(producto);
        return productoDao.insertar(producto);
    }

    public boolean actualizarProducto(Producto producto) throws SQLException {
        validarProducto(producto);
        if (producto.id() == null) {
            throw new IllegalArgumentException("El producto requiere un identificador para actualizarse.");
        }
        validarId(producto.id());
        return productoDao.actualizar(producto);
    }

    public boolean eliminarProducto(long id) throws SQLException {
        validarId(id);
        return productoDao.eliminarPorId(id);
    }

    private static void validarProducto(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("Los datos del producto son obligatorios.");
        }
        validarTexto(producto.nombre(), "nombre");
        validarTexto(producto.tipo(), "tipo");
        validarTexto(producto.categoria(), "categoría");
        validarTexto(producto.imagen(), "imagen");
        validarTexto(producto.color(), "color");
        if (!CATEGORIAS_VALIDAS.contains(producto.categoria())) {
            throw new IllegalArgumentException("La categoría debe ser Tote, Bandolera o Manos libres.");
        }
        if (producto.precio() == null || producto.precio().signum() <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero.");
        }
        if (producto.posicion() < 0) {
            throw new IllegalArgumentException("La posición no puede ser negativa.");
        }
    }

    private static void validarTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("El campo " + campo + " es obligatorio.");
        }
    }

    private static void validarId(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador debe ser un número positivo.");
        }
    }
}
