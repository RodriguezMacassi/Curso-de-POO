package Ejercicio3;

public class ListaSimple {
    private Nodo cabeza;

    public ListaSimple() {
        cabeza = null;
    }

    // 🔹 Insertar al principio
    public void insertarInicio(int valor) {
        Nodo nuevo = new Nodo(valor);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
    }

    // 🔹 Mostrar lista
    public void mostrarLista() {
        Nodo actual = cabeza;
        System.out.print("Lista: ");
        while (actual != null) {
            System.out.print(actual.dato);
            if (actual.siguiente != null)
                System.out.print(" → ");
            actual = actual.siguiente;
        }
        System.out.println();
    }

    // 🔹 Contar nodos usando recursividad
    public int contarNodos() {
        return contarRecursivo(cabeza);
    }

    private int contarRecursivo(Nodo nodo) {
        if (nodo == null)
            return 0;
        return 1 + contarRecursivo(nodo.siguiente);
    }
}
