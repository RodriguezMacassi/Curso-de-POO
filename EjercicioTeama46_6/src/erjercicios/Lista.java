package erjercicios;
 
public class Lista<T extends Comparable<T>> {

    private class Nodo {
        T dato;
        Nodo sig;

        Nodo(T dato) {
            this.dato = dato;
            this.sig = null;
        }
    }

    private Nodo inicio;

    public Lista() {
        inicio = null;
    }

    // a) Insertar al principio
    public void insertarPrincipio(T dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.sig = inicio;
        inicio = nuevo;
    }

    // b) Insertar al final
    public void insertarFinal(T dato) {
        Nodo nuevo = new Nodo(dato);
        if (inicio == null) {
            inicio = nuevo;
            return;
        }
        Nodo aux = inicio;
        while (aux.sig != null) {
            aux = aux.sig;
        }
        aux.sig = nuevo;
    }

    // c) Insertar en segunda posición (si existe)
    public void insertarSegundaPosicion(T dato) {
        if (inicio == null || inicio.sig == null) {
            return; // No se inserta
        }
        Nodo nuevo = new Nodo(dato);
        nuevo.sig = inicio.sig;
        inicio.sig = nuevo;
    }

    // d) Insertar en anteúltima posición
    public void insertarAnteultima(T dato) {
        if (inicio == null || inicio.sig == null) {
            return; // No se puede insertar anteúltima
        }

        Nodo nuevo = new Nodo(dato);

        Nodo aux = inicio;
        while (aux.sig.sig != null) { 
            aux = aux.sig;
        }

        nuevo.sig = aux.sig;
        aux.sig = nuevo;
    }

    // e) Borrar primer nodo
    public void borrarPrimero() {
        if (inicio != null) {
            inicio = inicio.sig;
        }
    }

    // f) Borrar segundo nodo
    public void borrarSegundo() {
        if (inicio == null || inicio.sig == null) {
            return;
        }
        inicio.sig = inicio.sig.sig;
    }

    // g) Borrar último nodo
    public void borrarUltimo() {
        if (inicio == null) return;

        if (inicio.sig == null) {
            inicio = null;
            return;
        }

        Nodo aux = inicio;
        while (aux.sig.sig != null) {
            aux = aux.sig;
        }
        aux.sig = null;
    }

    // h) Borrar nodo con información mayor
    public void borrarMayor() {
        if (inicio == null) return;

        Nodo mayor = inicio;
        Nodo aux = inicio;

        while (aux != null) {
            if (aux.dato.compareTo(mayor.dato) > 0) {
                mayor = aux;
            }
            aux = aux.sig;
        }

        // Si el mayor es el primero
        if (mayor == inicio) {
            inicio = inicio.sig;
            return;
        }

        // Buscar el nodo anterior al mayor
        aux = inicio;
        while (aux.sig != mayor) {
            aux = aux.sig;
        }

        aux.sig = mayor.sig;
    }

    // Método auxiliar para mostrar la lista
    public void mostrar() {
        Nodo aux = inicio;
        while (aux != null) {
            System.out.print(aux.dato + " -> ");
            aux = aux.sig;
        }
        System.out.println("null");
    }
}
