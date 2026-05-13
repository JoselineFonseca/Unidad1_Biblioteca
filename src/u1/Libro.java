
package u1;


public class Libro {
 // Atributos privados (encapsulación)         
 private String titulo;
 private String autor;
 private Genero genero;
 private final int id;

 //Atributos estaticos
 private static int contadorLibros = 0;
 public static int getContadorLibros() {
 return contadorLibros;
}
 
 // Constructor
public Libro(String titulo, String autor, Genero genero) {
 this.id = contadorLibros + 1;
 this.titulo = titulo;
 this.autor = autor;
 this.genero = genero;
 contadorLibros++;
}


 // Métodos de acceso (getters y setters)
 public String getTitulo() {
 return titulo;
 }
 public void setTitulo(String titulo) {
 this.titulo = titulo;
 }
 public String getAutor() {
 return autor;
 }
 public void setAutor(String autor) {
 this.autor = autor;
 }
 public int getId() {
 return id;
 }
 public Genero getGenero() {
 return genero;
}
public void setGenero(Genero genero) {
 this.genero = genero;
}

 
 public void mostrarInfo() {
 System.out.println("ID: " + this.id);
 System.out.println("Título: " + this.titulo);
 System.out.println("Autor: " + this.autor);
 System.out.println("Género: " + this.genero);
}
}

