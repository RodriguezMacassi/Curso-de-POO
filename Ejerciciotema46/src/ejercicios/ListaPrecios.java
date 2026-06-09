package ejercicios;

import java.util.*;

@SuppressWarnings("unused")
public class ListaPrecios<T extends Number> {
    private class Nodo {
        T dato;
        Nodo siguiente;

        Nodo(T dato) {
            this.dato = dato;
            this.siguiente = null;
        }
    }

    private Nodo cabeza;
    private int tamaño;

    public ListaPrecios() {
        cabeza = null;
        tamaño = 0;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int cantidad() {
        return tamaño;
    }

    public void insertar(T dato, int posicion) {
        if (posicion < 0 || posicion > tamaño) {
            System.out.println("Posición inválida.");
            return;
        }
        Nodo nuevo = new Nodo(dato);
        if (posicion == 0) {
            nuevo.siguiente = cabeza;
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            for (int i = 0; i < posicion - 1; i++) {
                actual = actual.siguiente;
            }
            nuevo.siguiente = actual.siguiente;
            actual.siguiente = nuevo;
        }
        tamaño++;
        mostrar(); // Mostrar lista después de cada operación
    }

    public void intercambiar(int pos1, int pos2) {
        if (pos1 < 0 || pos2 < 0 || pos1 >= tamaño || pos2 >= tamaño) {
            System.out.println("Posiciones inválidas.");
            return;
        }
        if (pos1 == pos2) {
            System.out.println("Las posiciones son iguales, no se realiza intercambio.");
            return;
        }

        Nodo nodo1 = cabeza, nodo2 = cabeza;
        for (int i = 0; i < pos1; i++) nodo1 = nodo1.siguiente;
        for (int i = 0; i < pos2; i++) nodo2 = nodo2.siguiente;

        T temp = nodo1.dato;
        nodo1.dato = nodo2.dato;
        nodo2.dato = temp;

        System.out.println("Precios intercambiados correctamente.");
        mostrar();
    }

    public boolean buscar(T precio) {
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.dato.equals(precio)) {
                System.out.println("El precio " + precio + " existe en la lista.");
                return true;
            }
            actual = actual.siguiente;
        }
        System.out.println("El precio " + precio + " no se encuentra en la lista.");
        return false;
    }

    public T precioMasAlto() {
        if (estaVacia()) return null;
        Nodo actual = cabeza;
        T mayor = actual.dato;
        while (actual != null) {
            if (actual.dato.doubleValue() > mayor.doubleValue()) {
                mayor = actual.dato;
            }
            actual = actual.siguiente;
        }
        System.out.println("El precio más alto es: " + mayor);
        return mayor;
    }

    public void mostrar() {
        if (estaVacia()) {
            System.out.println("La lista está vacía.");
            return;
        }
        Nodo actual = cabeza;
        System.out.print("Lista de precios: ");
        while (actual != null) {
            System.out.print(actual.dato + " ");
            actual = actual.siguiente;
        }
        System.out.println();
    }
}
