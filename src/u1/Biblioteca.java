
package u1;

import java.util.ArrayList;

public class Biblioteca {
 // Composición: la biblioteca contiene libros
 private ArrayList<Libro> libros = new ArrayList<>();
 
 //agregar libros//
 public void agregarLibro(Libro libro) {
 libros.add(libro);
 }
 
 //mostrar libros//
 
 public void listarLibros() {
 for (Libro l : libros) {
 l.mostrarInfo();
 System.out.println("----------------");
 }
 }
}

