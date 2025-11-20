package co.edu.udistrital.TiendaPatronVisitor.productos;

import co.edu.udistrital.TiendaPatronVisitor.visitantes.Visitor;

/**
 * Representa un artículo de ropa en la tienda.
 */
public class Ropa implements Producto {

    private String nombre;
    private double precio;

    public Ropa(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    @Override
    public void aceptar(Visitor v) {
        v.visit(this);
    }

    @Override
    public String getNombre() { return nombre; }

    @Override
    public double getPrecio() { return precio; }
}
