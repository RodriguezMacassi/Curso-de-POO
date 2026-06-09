/*1. Desarrolla un programa en Java que implemente una lista enlazada genérica de números enteros.

El programa debe mostrar un menú con las siguientes opciones:

a) Insertar un número en una posición determinada.

b) Extraer el número de una posición.

c) Borrar un nodo de una posición.

d) Imprimir la lista completa.

e) Mostrar la cantidad de nodos.

f) Comprobar si la lista está vacía.

g) Salir.

El usuario debe indicar tanto el valor como la posición cuando corresponda.*/
package ejercicios;
import java.util.Scanner;

@SuppressWarnings("unused")
public class ListaEnlazada<T> {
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

    public ListaEnlazada() {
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

    public T extraer(int posicion) {
        if (posicion < 0 || posicion >= tamaño) {
            System.out.println("Posición inválida.");
            return null;
        }
        Nodo actual = cabeza;
        for (int i = 0; i < posicion; i++) {
            actual = actual.siguiente;
        }
        return actual.dato;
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

    public void imprimir() {
        if (estaVacia()) {
            System.out.println("La lista está vacía.");
            return;
        }
        Nodo actual = cabeza;
        System.out.print("Lista: ");
        while (actual != null) {
            System.out.print(actual.dato + " ");
            actual = actual.siguiente;
        }
        System.out.println();
    }
}

/*
 * 
| Función | Descripción |
| ---     | ---                                                                           |
| ``insertar()`` | Inserta un número en la posición indicada. Si es 0, lo pone al inicio. |
| ``extraer()``  | Devuelve el valor del nodo en la posición indicada sin eliminarlo.     |
| ``borrar()``   | Elimina el nodo de la posición indicada.                               |
| ``imprimir()`` | Muestra todos los elementos de la lista.                               |
| ``cantidad()`` | Devuelve el número total de nodos.                                     |
| ``estaVacia()``| Indica si la lista está vacía.                                        |
*/
