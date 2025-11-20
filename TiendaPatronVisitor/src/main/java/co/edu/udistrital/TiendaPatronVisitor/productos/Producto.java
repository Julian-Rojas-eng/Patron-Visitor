package co.edu.udistrital.TiendaPatronVisitor.productos;

import co.edu.udistrital.TiendaPatronVisitor.visitantes.Visitor;

/**
 * Interfaz base para todos los productos de la tienda.
 * Cada producto puede aceptar un Visitor para aplicar operaciones externas.
 */
public interface Producto {
    void aceptar(Visitor v);
    String getNombre();
    double getPrecio();
}
