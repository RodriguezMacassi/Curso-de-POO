package ejercicio1;

class ListaReproduccion {
    NodoCancion actual;

    public ListaReproduccion() {
        actual = null;
    }

    // Insertar al principio
    public void insertarInicio(int codigo, int duracion) {
        NodoCancion nuevo = new NodoCancion(codigo, duracion);
        if (actual == null) {
            actual = nuevo;
            actual.siguiente = actual.anterior = actual;
        } else {
            NodoCancion ultimo = actual.anterior;
            nuevo.siguiente = actual;
            nuevo.anterior = ultimo;
            ultimo.siguiente = nuevo;
            actual.anterior = nuevo;
            actual = nuevo; // nuevo pasa a ser el primero
        }
    }

    // Insertar al final
    public void insertarFinal(int codigo, int duracion) {
        NodoCancion nuevo = new NodoCancion(codigo, duracion);
        if (actual == null) {
            actual = nuevo;
            actual.siguiente = actual.anterior = actual;
        } else {
            NodoCancion ultimo = actual.anterior;
            nuevo.siguiente = actual;
            nuevo.anterior = ultimo;
            ultimo.siguiente = nuevo;
            actual.anterior = nuevo;
        }
    }

    // Mostrar lista completa
    public void mostrarLista() {
        if (actual == null) {
            System.out.println("Lista vacía");
            return;
        }
        NodoCancion temp = actual;
        do {
            System.out.println("Código: " + temp.codigo + " | Duración: " + temp.duracion + " seg");
            temp = temp.siguiente;
        } while (temp != actual);
    }

    // Reproducir siguiente
    public void siguienteCancion() {
        if (actual != null) actual = actual.siguiente;
    }

    // Reproducir anterior
    public void anteriorCancion() {
        if (actual != null) actual = actual.anterior;
    }

    // Mostrar actual
    public void mostrarActual() {
        if (actual != null)
            System.out.println("Reproduciendo: " + actual.codigo + " (" + actual.duracion + " seg)");
        else
            System.out.println("No hay canciones en la lista");
    }
}
