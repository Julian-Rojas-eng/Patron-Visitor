package co.edu.udistrital.TiendaPatronVisitor.productos;

import co.edu.udistrital.TiendaPatronVisitor.visitantes.Visitor;

/**
 * Representa un libro dentro de la tienda.
 */
public class Libro implements Producto {

    private String nombre;
    private double precio;

    public Libro(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    @Override
    public void aceptar(Visitor v) {
        // Delegamos la operación al Visitor
        v.visit(this);
    }

    @Override
    public String getNombre() { return nombre; }

    @Override
    public double getPrecio() { return precio; }
}
