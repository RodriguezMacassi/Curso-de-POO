/*5. Desarrolla un programa que gestione una lista de cantidades de productos en almacén.


El programa deberá permitir:


a) Insertar una cantidad en una posición concreta.

b) Borrar una cantidad agotada indicando su posición.

c) Buscar si existe una cantidad determinada.

d) Mostrar cuántos productos hay registrados.

e) Mostrar la cantidad mayor almacenada.

f) Extraer una cantidad de una posición y mostrar el valor eliminado.
*/
package ejercicios;

import java.util.Scanner;

public class ListaAlmacen {
    private class Nodo {
        int cantidad;
        Nodo siguiente;

        Nodo(int cantidad) {
            this.cantidad = cantidad;
            this.siguiente = null;
        }
    }

    private Nodo cabeza;
    private int tamaño;

    public ListaAlmacen() {
        cabeza = null;
        tamaño = 0;
    }

    // a) Insertar una cantidad en una posición concreta
    public void insertar(int cantidad, int posicion) {
        if (posicion < 0 || posicion > tamaño) {
            System.out.println("Posición inválida.");
            return;
        }
        Nodo nuevo = new Nodo(cantidad);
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
        mostrar();
    }

    // b) Borrar una cantidad agotada indicando su posición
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
        System.out.println("Cantidad eliminada correctamente.");
        mostrar();
    }

    // c) Buscar si existe una cantidad determinada
    public boolean buscar(int cantidad) {
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.cantidad == cantidad) {
                System.out.println("La cantidad " + cantidad + " existe en la lista.");
                return true;
            }
            actual = actual.siguiente;
        }
        System.out.println("La cantidad " + cantidad + " no se encuentra en la lista.");
        return false;
    }

    // d) Mostrar cuántos productos hay registrados
    public int cantidadProductos() {
        System.out.println("Cantidad de productos registrados: " + tamaño);
        return tamaño;
    }

    // e) Mostrar la cantidad mayor almacenada
    public int cantidadMayor() {
        if (cabeza == null) {
            System.out.println("La lista está vacía.");
            return -1;
        }
        Nodo actual = cabeza;
        int mayor = actual.cantidad;
        while (actual != null) {
            if (actual.cantidad > mayor) {
                mayor = actual.cantidad;
            }
            actual = actual.siguiente;
        }
        System.out.println("La cantidad mayor almacenada es: " + mayor);
        return mayor;
    }

    // f) Extraer una cantidad de una posición y mostrar el valor eliminado
    public int extraer(int posicion) {
        if (posicion < 0 || posicion >= tamaño) {
            System.out.println("Posición inválida.");
            return -1;
        }
        int valor;
        if (posicion == 0) {
            valor = cabeza.cantidad;
            cabeza = cabeza.siguiente;
        } else {
            Nodo actual = cabeza;
            for (int i = 0; i < posicion - 1; i++) {
                actual = actual.siguiente;
            }
            valor = actual.siguiente.cantidad;
            actual.siguiente = actual.siguiente.siguiente;
        }
        tamaño--;
        System.out.println("Cantidad extraída: " + valor);
        mostrar();
        return valor;
    }

    // Mostrar lista completa
    public void mostrar() {
        if (cabeza == null) {
            System.out.println("La lista está vacía.");
            return;
        }
        Nodo actual = cabeza;
        System.out.print("Lista de cantidades: ");
        while (actual != null) {
            System.out.print(actual.cantidad + " ");
            actual = actual.siguiente;
        }
        System.out.println();
    }
}

