package Ejercicio6_2;
public class Biblioteca {
    private Nodo<Libro> inicio;
    private Nodo<Libro> fin;

    public Biblioteca() {
        inicio = fin = null;
    }

    // 1. Añadir libro
    public void agregarLibro(Libro libro) {
        Nodo<Libro> nuevo = new Nodo<>(libro);
        if (inicio == null) {
            inicio = fin = nuevo;
        } else {
            fin.sig = nuevo;
            nuevo.ant = fin;
            fin = nuevo;
        }
        System.out.println("Libro añadido: " + libro);
    }

    // 2. Eliminar libro por ISBN
    public void eliminarPorIsbn(String isbn) {
        Nodo<Libro> aux = inicio;
        while (aux != null) {
            if (aux.info.getIsbn().equalsIgnoreCase(isbn)) {
                if (aux.ant != null) aux.ant.sig = aux.sig;
                else inicio = aux.sig;
                if (aux.sig != null) aux.sig.ant = aux.ant;
                else fin = aux.ant;
                System.out.println("Libro eliminado: " + isbn);
                return;
            }
            aux = aux.sig;
        }
        System.out.println("No se encontró el libro con ISBN: " + isbn);
    }

    // 3. Buscar libro por título
    public void buscarPorTitulo(String titulo) {
        Nodo<Libro> aux = inicio;
        boolean encontrado = false;
        while (aux != null) {
            if (aux.info.getTitulo().equalsIgnoreCase(titulo)) {
                System.out.println("Encontrado: " + aux.info);
                encontrado = true;
            }
            aux = aux.sig;
        }
        if (!encontrado) System.out.println("No se encontró el libro con título: " + titulo);
    }

    // 4. Recorrer del primero al último
    public void mostrarAscendente() {
        Nodo<Libro> aux = inicio;
        System.out.println("\nRecorrido ascendente:");
        while (aux != null) {
            System.out.println(" - " + aux.info);
            aux = aux.sig;
        }
    }

    // 5. Recorrer del último al primero
    public void mostrarDescendente() {
        Nodo<Libro> aux = fin;
        System.out.println("\nRecorrido descendente:");
        while (aux != null) {
            System.out.println(" - " + aux.info);
            aux = aux.ant;
        }
    }

    // 6. Mostrar libros publicados a partir de un año
    public void mostrarDesdeAnio(int anio) {
        Nodo<Libro> aux = inicio;
        boolean encontrado = false;
        System.out.println("\nLibros publicados desde el año " + anio + ":");
        while (aux != null) {
            if (aux.info.getAnio() >= anio) {
                System.out.println(" - " + aux.info);
                encontrado = true;
            }
            aux = aux.sig;
        }
        if (!encontrado) System.out.println("No hay libros publicados desde ese año.");
    }

    // 7. Contar libros
    public void contarLibros() {
        int contador = 0;
        Nodo<Libro> aux = inicio;
        while (aux != null) {
            contador++;
            aux = aux.sig;
        }
        System.out.println("\nTotal de libros en la biblioteca: " + contador);
    }
}
