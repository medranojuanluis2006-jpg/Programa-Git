package com.roccabags.catalogo.modelo;

import java.math.BigDecimal;

/** Representa un producto del catálogo almacenado en public.products. */
public record Producto(
        Long id,
        String nombre,
        String tipo,
        String categoria,
        BigDecimal precio,
        String imagen,
        String imagenHover,
        String etiqueta,
        String color,
        boolean activo,
        int posicion) {
}
