/*
6. Implementa una biblioteca utilizando una lista genérica doblemente encadenada.

Cada libro almacenará:

· ISBN.

· Título.

· Autor.

· Año de publicación.

El programa deberá permitir:

1. Añadir libros.

2. Eliminar libros por ISBN.

3. Buscar libros por título.

4. Recorrer los libros desde el primero al último.

5. Recorrer los libros desde el último al primero.

6. Mostrar los libros publicados a partir de un año indicado por el usuario.

7. Contar cuántos libros existen en la biblioteca.

Ejemplo
El Quijote La Regenta Cien años de soledad La sombra del viento
El recorrido deberá poder realizarse en ambos sentidos aprovechando las características de la lista doblemente encadenada.
 * */
package Ejercicio6;
 
public class Libro {
    private String isbn;
    private String titulo;
    private String autor;
    private int anio;

    public Libro(String isbn, String titulo, String autor, int anio) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
    }

    public String getIsbn() { return isbn; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAnio() { return anio; }

    @Override
    public String toString() {
        return "\"" + titulo + "\" - " + autor + " (" + anio + "), ISBN: " + isbn;
    }
}
