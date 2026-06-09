package ejercicios;
 
import java.util.Scanner;

public class ListaNumeros {
    private class Nodo {
        int dato;
        Nodo siguiente;

        Nodo(int dato) {
            this.dato = dato;
            this.siguiente = null;
        }
    }

    private Nodo cabeza;
    private int tamaño;

    public ListaNumeros() {
        cabeza = null;
        tamaño = 0;
    }

    public void insertarFinal(int dato) {
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        tamaño++;
    }

    public void mostrar() {
        if (cabeza == null) {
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

        int temp = nodo1.dato;
        nodo1.dato = nodo2.dato;
        nodo2.dato = temp;

        System.out.println("Intercambio realizado correctamente.");
    }

    public boolean estaOrdenada() {
        if (tamaño < 2) return true;
        Nodo actual = cabeza;
        while (actual.siguiente != null) {
            if (actual.dato > actual.siguiente.dato) {
                return false;
            }
            actual = actual.siguiente;
        }
        return true;
    }
}
