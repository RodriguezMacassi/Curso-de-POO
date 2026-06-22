package Ejercicio2;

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

    // 🔹 Mostrar lista en orden normal
    public void mostrarNormal() {
        Nodo actual = cabeza;
        System.out.print("Lista almacenada: ");
        while (actual != null) {
            System.out.print(actual.dato);
            if (actual.siguiente != null)
                System.out.print(" → ");
            actual = actual.siguiente;
        }
        System.out.println();
    }

    // 🔹 Mostrar lista en orden inverso (recursivo)
    public void mostrarInverso() {
        System.out.print("Salida inversa: ");
        mostrarInversoRecursivo(cabeza);
        System.out.println();
    }

    private void mostrarInversoRecursivo(Nodo nodo) {
        if (nodo == null)
            return;
        mostrarInversoRecursivo(nodo.siguiente);
        System.out.print(nodo.dato);
        if (nodo != cabeza)
            System.out.print(" - ");
    }
}

