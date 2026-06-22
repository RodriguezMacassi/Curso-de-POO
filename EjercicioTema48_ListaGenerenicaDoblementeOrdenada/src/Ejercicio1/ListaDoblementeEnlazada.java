package Ejercicio1;

public class ListaDoblementeEnlazada<T extends Comparable<T>> {
    private Nodo<T> inicio;
    private Nodo<T> fin;

    public ListaDoblementeEnlazada() {
        inicio = null;
        fin = null;
    }

    // a) Insertar al principio
    public void insertarInicio(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (inicio == null) {
            inicio = fin = nuevo;
        } else {
            nuevo.sig = inicio;
            inicio.ant = nuevo;
            inicio = nuevo;
        }
    }

    // b) Insertar al final
    public void insertarFinal(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (fin == null) {
            inicio = fin = nuevo;
        } else {
            fin.sig = nuevo;
            nuevo.ant = fin;
            fin = nuevo;
        }
    }

    // c) Insertar en segunda posición
    public void insertarSegundo(T dato) {
        if (inicio == null || inicio.sig == null) return;
        Nodo<T> nuevo = new Nodo<>(dato);
        Nodo<T> segundo = inicio.sig;
        nuevo.sig = segundo;
        nuevo.ant = inicio;
        inicio.sig = nuevo;
        segundo.ant = nuevo;
    }

    // d) Insertar en anteúltima posición
    public void insertarAnteultimo(T dato) {
        if (fin == null || inicio == fin) return;
        Nodo<T> nuevo = new Nodo<>(dato);
        Nodo<T> anteultimo = fin.ant;
        nuevo.sig = fin;
        nuevo.ant = anteultimo;
        anteultimo.sig = nuevo;
        fin.ant = nuevo;
    }

    // e) Borrar primer nodo
    public void borrarPrimero() {
        if (inicio == null) return;
        if (inicio == fin) {
            inicio = fin = null;
        } else {
            inicio = inicio.sig;
            inicio.ant = null;
        }
    }

    // f) Borrar segundo nodo
    public void borrarSegundo() {
        if (inicio == null || inicio.sig == null) return;
        Nodo<T> segundo = inicio.sig;
        inicio.sig = segundo.sig;
        if (segundo.sig != null) {
            segundo.sig.ant = inicio;
        } else {
            fin = inicio;
        }
    }

    // g) Borrar último nodo
    public void borrarUltimo() {
        if (fin == null) return;
        if (inicio == fin) {
            inicio = fin = null;
        } else {
            fin = fin.ant;
            fin.sig = null;
        }
    }

    // h) Borrar nodo con información mayor
    public void borrarMayor() {
        if (inicio == null) return;
        Nodo<T> mayor = inicio;
        Nodo<T> actual = inicio;
        while (actual != null) {
            if (actual.info.compareTo(mayor.info) > 0) {
                mayor = actual;
            }
            actual = actual.sig;
        }
        if (mayor.ant != null) mayor.ant.sig = mayor.sig;
        else inicio = mayor.sig;
        if (mayor.sig != null) mayor.sig.ant = mayor.ant;
        else fin = mayor.ant;
    }

    // Métodos adicionales
    public boolean vacia() {
        return inicio == null;
    }

    public int cantidad() {
        int cont = 0;
        Nodo<T> actual = inicio;
        while (actual != null) {
            cont++;
            actual = actual.sig;
        }
        return cont;
    }

    public boolean buscar(T dato) {
        Nodo<T> actual = inicio;
        while (actual != null) {
            if (actual.info.equals(dato)) return true;
            actual = actual.sig;
        }
        return false;
    }

    public void mostrar() {
        Nodo<T> actual = inicio;
        System.out.print("Lista: ");
        while (actual != null) {
            System.out.print(actual.info + " ");
            actual = actual.sig;
        }
        System.out.println();
    }

	public String cantidad1() {
		// TODO Auto-generated method stub
		return null;
	}
}
