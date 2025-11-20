package co.edu.udistrital.TiendaPatronVisitor.app;

import co.edu.udistrital.TiendaPatronVisitor.productos.*;
import co.edu.udistrital.TiendaPatronVisitor.visitantes.*;

/**
 * Clase principal que demuestra el uso del patrón Visitor
 * con distintos productos y visitantes.
 */
public class Main {
    public static void main(String[] args) {

        Producto[] productos = {
                new Libro("El Quijote", 300),
                new Ropa("Playera Nike", 500),
                new Electronica("Audífonos Bluetooth", 1500)
        };

        Visitor descuento = new VisitorDescuento();
        Visitor etiqueta = new VisitorEtiqueta();

        System.out.println("=== PRECIOS CON DESCUENTO ===");
        for (Producto p : productos) {
            p.aceptar(descuento);
        }

        System.out.println("\n=== ETIQUETAS ===");
        for (Producto p : productos) {
            p.aceptar(etiqueta);
        }
    }
}