package co.edu.udistrital.TiendaPatronVisitor.productos;

import co.edu.udistrital.TiendaPatronVisitor.visitantes.Visitor;

/**
 * Representa un producto electrónico de la tienda.
 */
public class Electronica implements Producto {

    private String nombre;
    private double precio;

    public Electronica(String nombre, double precio) {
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
