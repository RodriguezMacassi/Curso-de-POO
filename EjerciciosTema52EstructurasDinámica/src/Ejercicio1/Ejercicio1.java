/*Lista simplemente enlazada con búsqueda recursiva
 * 1. Implementa una lista simplemente enlazada de números enteros y desarrolla un método recursivo que determine
 *  si un valor dado por el usuario se encuentra en la lista.

El programa deberá:

· Insertar varios números en la lista.

· Solicitar un valor al usuario.

· Indicar si dicho valor existe o no.

Ejemplo

Lista: 12 → 7 → 25 → 18 → 30

Búsqueda: 25

Salida: El valor se encuentra en la lista.

Pista: El caso base ocurre cuando reco == null*/
package Ejercicio1;
import java.util.Scanner;

public class Ejercicio1 {

    // Clase interna Nodo
    static class Nodo {
        int valor;
        Nodo siguiente;

        Nodo(int valor) {
            this.valor = valor;
            this.siguiente = null;
        }
    }

    // Clase Lista
    static class Lista {
        Nodo cabeza;

        // Insertar al final
        void insertar(int valor) {
            Nodo nuevo = new Nodo(valor);
            if (cabeza == null) {
                cabeza = nuevo;
            } else {
                Nodo actual = cabeza;
                while (actual.siguiente != null) {
                    actual = actual.siguiente;
                }
                actual.siguiente = nuevo;
            }
        }

        // Mostrar lista
        void mostrar() {
            Nodo actual = cabeza;
            System.out.print("Lista: ");
            while (actual != null) {
                System.out.print(actual.valor);
                if (actual.siguiente != null) System.out.print(" → ");
                actual = actual.siguiente;
            }
            System.out.println();
        }

        // Método recursivo para buscar un valor
        boolean buscarRecursivo(Nodo reco, int valorBuscado) {
            // Caso base: fin de lista
            if (reco == null) {
                return false;
            }
            // Caso encontrado
            if (reco.valor == valorBuscado) {
                return true;
            }
            // Llamada recursiva
            return buscarRecursivo(reco.siguiente, valorBuscado);
        }
    }

    // Método principal
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Lista lista = new Lista();

        // Insertar varios números
        lista.insertar(12);
        lista.insertar(7);
        lista.insertar(25);
        lista.insertar(18);
        lista.insertar(30);

        lista.mostrar();

        // Solicitar valor al usuario
        System.out.print("Ingrese el valor a buscar: ");
        int valor = sc.nextInt();

        // Buscar recursivamente
        boolean encontrado = lista.buscarRecursivo(lista.cabeza, valor);

        // Mostrar resultado
        if (encontrado) {
            System.out.println("✅ El valor se encuentra en la lista.");
        } else {
            System.out.println("❌ El valor no se encuentra en la lista.");
        }

        sc.close();
    }
}
/*
Explicación del funcionamiento
Se define una clase Nodo con un valor y un enlace al siguiente nodo.

La clase Lista gestiona la cabeza y los métodos:

insertar() para añadir elementos.

mostrar() para imprimir la lista.

buscarRecursivo() para recorrer la lista usando recursividad.

El caso base ocurre cuando reco == null (fin de lista).

Si el valor coincide, retorna true; si no, continúa con el siguiente nodo.

Ejemplo de salida
Código
Lista: 12 → 7 → 25 → 18 → 30
Ingrese el valor a buscar: 25
✅ El valor se encuentra en la lista.*/
