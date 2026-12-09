package com.roccabags.catalogo;

import com.roccabags.catalogo.modelo.Producto;
import com.roccabags.catalogo.repositorio.JdbcProductoDao;
import com.roccabags.catalogo.servicio.ProductoService;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/** Aplicación de consola para demostrar las operaciones CRUD del catálogo. */
public class CatalogoApplication {
    private final Scanner entrada = new Scanner(System.in);
    private final ProductoService productoService = new ProductoService(new JdbcProductoDao());

    public static void main(String[] args) {
        new CatalogoApplication().iniciar();
    }

    private void iniciar() {
        System.out.println("Rocca Bags | Administración del catálogo JDBC");
        boolean continuar = true;
        while (continuar) {
            mostrarMenu();
            String opcion = entrada.nextLine().trim();
            try {
                continuar = ejecutarOpcion(opcion);
            } catch (IllegalArgumentException | IllegalStateException | SQLException error) {
                System.out.println("No se pudo completar la operación: " + error.getMessage());
            }
        }
        System.out.println("Sesión finalizada.");
    }

    private void mostrarMenu() {
        System.out.println("\n1. Listar productos");
        System.out.println("2. Consultar producto por ID");
        System.out.println("3. Crear producto");
        System.out.println("4. Actualizar producto");
        System.out.println("5. Eliminar producto");
        System.out.println("0. Salir");
        System.out.print("Selecciona una opción: ");
    }

    private boolean ejecutarOpcion(String opcion) throws SQLException {
        switch (opcion) {
            case "1" -> listarProductos();
            case "2" -> consultarProducto();
            case "3" -> crearProducto();
            case "4" -> actualizarProducto();
            case "5" -> eliminarProducto();
            case "0" -> {
                return false;
            }
            default -> System.out.println("Opción inválida. Intenta de nuevo.");
        }
        return true;
    }

    private void listarProductos() throws SQLException {
        List<Producto> productos = productoService.listarProductos();
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }
        productos.forEach(CatalogoApplication::imprimirProducto);
    }

    private void consultarProducto() throws SQLException {
        long id = leerId("ID del producto: ");
        Optional<Producto> producto = productoService.buscarProducto(id);
        producto.ifPresentOrElse(
                CatalogoApplication::imprimirProducto,
                () -> System.out.println("No existe un producto con ese ID."));
    }

    private void crearProducto() throws SQLException {
        Producto producto = leerDatosProducto(null);
        long id = productoService.crearProducto(producto);
        System.out.println("Producto creado con ID " + id + ".");
    }

    private void actualizarProducto() throws SQLException {
        long id = leerId("ID del producto que deseas actualizar: ");
        if (productoService.buscarProducto(id).isEmpty()) {
            System.out.println("No existe un producto con ese ID.");
            return;
        }
        boolean actualizado = productoService.actualizarProducto(leerDatosProducto(id));
        System.out.println(actualizado ? "Producto actualizado." : "No se encontró el producto.");
    }

    private void eliminarProducto() throws SQLException {
        long id = leerId("ID del producto que deseas eliminar: ");
        boolean eliminado = productoService.eliminarProducto(id);
        System.out.println(eliminado ? "Producto eliminado." : "No se encontró el producto.");
    }

    private Producto leerDatosProducto(Long id) {
        String nombre = leerTexto("Nombre: ");
        String tipo = leerTexto("Tipo o descripción: ");
        String categoria = leerTexto("Categoría (Tote, Bandolera, Manos libres): ");
        BigDecimal precio = leerPrecio("Precio en COP: ");
        String imagen = leerTexto("Ruta o URL de imagen: ");
        String imagenHover = leerOpcional("Ruta o URL de imagen alternativa (opcional): ");
        String etiqueta = leerOpcional("Etiqueta (opcional): ");
        String color = leerTexto("Color: ");
        boolean activo = leerBooleano("¿Activo? (s/n): ");
        int posicion = leerPosicion("Posición en el catálogo (0 o mayor): ");
        return new Producto(id, nombre, tipo, categoria, precio, imagen,
                imagenHover, etiqueta, color, activo, posicion);
    }

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return entrada.nextLine().trim();
    }

    private String leerOpcional(String mensaje) {
        String valor = leerTexto(mensaje);
        return valor.isBlank() ? null : valor;
    }

    private long leerId(String mensaje) {
        try {
            return Long.parseLong(leerTexto(mensaje));
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("Escribe un ID numérico válido.");
        }
    }

    private BigDecimal leerPrecio(String mensaje) {
        try {
            return new BigDecimal(leerTexto(mensaje).replace(',', '.'));
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("Escribe un precio numérico válido.");
        }
    }

    private boolean leerBooleano(String mensaje) {
        String valor = leerTexto(mensaje);
        if (valor.equalsIgnoreCase("s")) {
            return true;
        }
        if (valor.equalsIgnoreCase("n")) {
            return false;
        }
        throw new IllegalArgumentException("Responde s o n.");
    }

    private int leerPosicion(String mensaje) {
        try {
            return Integer.parseInt(leerTexto(mensaje));
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("Escribe una posición numérica válida.");
        }
    }

    private static void imprimirProducto(Producto producto) {
        System.out.printf("ID: %d | %s | %s | %s | $%s | %s%n",
                producto.id(), producto.nombre(), producto.categoria(), producto.color(),
                producto.precio().toPlainString(), producto.activo() ? "Activo" : "Inactivo");
    }
}
