
package u1;

public class Main {
 public static void main(String[] args) {
 Biblioteca biblioteca = new Biblioteca();
 
 //Agregar libros//
 Libro l1 = new Libro("El principito", "Antoine de Saint-Exupéry",Genero.INFANTIL);
 
 Libro l2 = new Libro("Breves respuestas a las grandes preguntas", "StephenHawking", Genero.CIENCIA);
 Libro l3 = new Libro("El titanic","Autor desconocido", Genero.ROMANCE);
 
 Libro l4 = new Libro("La bella y la bestia", "Grabielle-Suzanne Barbot de Villeneuve", Genero.ROMANCE);
 biblioteca.agregarLibro(l1);
 biblioteca.agregarLibro(l2);
 biblioteca.agregarLibro(l3);
 biblioteca.agregarLibro(l4);
 
 //listar libros//
 biblioteca.listarLibros();
 
 //mostrar
 System.out.println("Libros creados: " + Libro.getContadorLibros());
 }
}
