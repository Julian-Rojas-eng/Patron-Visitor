package co.edu.udistrital.TiendaPatronVisitor.visitantes;

import co.edu.udistrital.TiendaPatronVisitor.productos.*;

/**
 * Visitor que calcula y muestra el precio con descuento
 * dependiendo del tipo de producto.
 */
public class VisitorDescuento implements Visitor {

    @Override
    public void visit(Libro libro) {
        double precioFinal = libro.getPrecio() * 0.90; // 10% descuento
        System.out.println("Libro: " + libro.getNombre() +
                " | Precio con descuento: $" + precioFinal);
    }

    @Override
    public void visit(Ropa ropa) {
        double precioFinal = ropa.getPrecio() * 0.80; // 20% descuento
        System.out.println("Ropa: " + ropa.getNombre() +
                " | Precio con descuento: $" + precioFinal);
    }

    @Override
    public void visit(Electronica electronica) {
        double precioFinal = electronica.getPrecio() * 0.95; // 5% descuento
        System.out.println("Electrónica: " + electronica.getNombre() +
                " | Precio con descuento: $" + precioFinal);
    }
}
