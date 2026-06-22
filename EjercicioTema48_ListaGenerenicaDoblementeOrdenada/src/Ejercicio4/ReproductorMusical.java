package Ejercicio4;

public class ReproductorMusical {
    private Nodo<Cancion> actual;
    private Nodo<Cancion> inicio;
    private Nodo<Cancion> fin;

    public ReproductorMusical() {
        inicio = fin = actual = null;
    }

    // 1. Añadir canción
    public void agregarCancion(Cancion c) {
        Nodo<Cancion> nuevo = new Nodo<>(c);
        if (inicio == null) {
            inicio = fin = actual = nuevo;
        } else {
            fin.sig = nuevo;
            nuevo.ant = fin;
            fin = nuevo;
        }
        System.out.println("Canción añadida: " + c);
    }

    // 2. Eliminar canción por título
    public void eliminarCancion(String titulo) {
        Nodo<Cancion> aux = inicio;
        while (aux != null) {
            if (aux.info.getTitulo().equalsIgnoreCase(titulo)) {
                if (aux.ant != null) aux.ant.sig = aux.sig;
                else inicio = aux.sig;
                if (aux.sig != null) aux.sig.ant = aux.ant;
                else fin = aux.ant;
                if (actual == aux) actual = aux.sig != null ? aux.sig : aux.ant;
                System.out.println("Canción eliminada: " + titulo);
                return;
            }
            aux = aux.sig;
        }
        System.out.println("No se encontró la canción: " + titulo);
    }

    // 3. Reproducir siguiente canción
    public void siguiente() {
        if (actual != null && actual.sig != null) {
            actual = actual.sig;
            System.out.println("Reproduciendo siguiente: " + actual.info);
        } else {
            System.out.println("No hay siguiente canción.");
        }
    }

    // 4. Reproducir canción anterior
    public void anterior() {
        if (actual != null && actual.ant != null) {
            actual = actual.ant;
            System.out.println("Reproduciendo anterior: " + actual.info);
        } else {
            System.out.println("No hay canción anterior.");
        }
    }

    // 5. Mostrar lista completa
    public void mostrarLista() {
        Nodo<Cancion> aux = inicio;
        if (aux == null) {
            System.out.println("Lista vacía.");
            return;
        }
        System.out.println("\nLista de reproducción:");
        while (aux != null) {
            System.out.println(" - " + aux.info);
            aux = aux.sig;
        }
    }

    // 6. Buscar canciones por artista
    public void buscarPorArtista(String artista) {
        Nodo<Cancion> aux = inicio;
        boolean encontrado = false;
        System.out.println("\nCanciones de " + artista + ":");
        while (aux != null) {
            if (aux.info.getArtista().equalsIgnoreCase(artista)) {
                System.out.println(" - " + aux.info);
                encontrado = true;
            }
            aux = aux.sig;
        }
        if (!encontrado) System.out.println("No se encontraron canciones de ese artista.");
    }

    // Mostrar canción actual
    public void mostrarActual() {
        if (actual != null)
            System.out.println("Reproduciendo: " + actual.info);
        else
            System.out.println("No hay canciones en la lista.");
    }
}
/*Canción añadida: "Imagine" - John Lennon (3.1 min)
Canción añadida: "Bohemian Rhapsody" - Queen (5.9 min)
Canción añadida: "Hotel California" - Eagles (6.3 min)
Reproduciendo: "Imagine" - John Lennon (3.1 min)
Reproduciendo siguiente: "Bohemian Rhapsody" - Queen (5.9 min)
Reproduciendo siguiente: "Hotel California" - Eagles (6.3 min)
Reproduciendo anterior: "Bohemian Rhapsody" - Queen (5.9 min)
Canciones de Queen:
 - "Bohemian Rhapsody" - Queen (5.9 min)
*/
