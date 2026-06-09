/*Crea un programa que utilice una lista genérica para almacenar notas enteras de alumnos.
El programa deberá permitir:
a) Insertar una nota en cualquier posición.
b) Borrar una nota indicando su posición.
c) Mostrar todas las notas.
d) Calcular la nota mayor.
e) Mostrar la posición de la nota mayor.
f) Comprobar si las notas están ordenadas de menor a mayor.*/

package ejercicios;
import java.util.*;

public class ListaNotas<T extends Number> {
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

    public ListaNotas() {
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
    }

    public void borrar(int posicion) {
        if (posicion < 0 || posicion >= tamaño) {
            System.out.println("Posición inválida.");
            return;
        }
        if (posicion == 0) {
            cabeza = cabeza.siguiente;
        } else {
            Nodo actual = cabeza;
            for (int i = 0; i < posicion - 1; i++) {
                actual = actual.siguiente;
            }
            actual.siguiente = actual.siguiente.siguiente;
        }
        tamaño--;
    }

    public void mostrar() {
        if (estaVacia()) {
            System.out.println("No hay notas registradas.");
            return;
        }
        Nodo actual = cabeza;
        System.out.print("Notas: ");
        while (actual != null) {
            System.out.print(actual.dato + " ");
            actual = actual.siguiente;
        }
        System.out.println();
    }

    public T notaMayor() {
        if (estaVacia()) return null;
        Nodo actual = cabeza;
        T mayor = actual.dato;
        while (actual != null) {
            if (actual.dato.doubleValue() > mayor.doubleValue()) {
                mayor = actual.dato;
            }
            actual = actual.siguiente;
        }
        return mayor;
    }

    public int posicionNotaMayor() {
        if (estaVacia()) return -1;
        Nodo actual = cabeza;
        T mayor = actual.dato;
        int posMayor = 0, posActual = 0;
        while (actual != null) {
            if (actual.dato.doubleValue() > mayor.doubleValue()) {
                mayor = actual.dato;
                posMayor = posActual;
            }
            actual = actual.siguiente;
            posActual++;
        }
        return posMayor;
    }

    public boolean estaOrdenada() {
        if (tamaño < 2) return true;
        Nodo actual = cabeza;
        while (actual.siguiente != null) {
            if (actual.dato.doubleValue() > actual.siguiente.dato.doubleValue()) {
                return false;
            }
            actual = actual.siguiente;
        }
        return true;
    }
}

