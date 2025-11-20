package co.edu.udistrital.TiendaPatronVisitor.visitantes;

import co.edu.udistrital.TiendaPatronVisitor.productos.*;

/**
 * Interfaz para definir operaciones que se pueden aplicar
 * a diferentes tipos de productos.
 */
public interface Visitor {
    void visit(Libro libro);
    void visit(Ropa ropa);
    void visit(Electronica electronica);
}
