/*Encontrar el mayor valor en una lista simplemente enlazada (recursivo)
 * 2. Desarrolla un método recursivo que devuelva el mayor valor almacenado en una lista simplemente enlazada.

Ejemplo

Lista: 15 → 42 → 8 → 31 → 27

Resultado: El mayor elemento es 42*/
package Ejercicio2;

public class Ejercicio2 {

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

        // Método recursivo para encontrar el mayor valor
        int mayorRecursivo(Nodo reco) {
            // Caso base: si el nodo es el último
            if (reco.siguiente == null) {
                return reco.valor;
            }

            // Llamada recursiva
            int mayorResto = mayorRecursivo(reco.siguiente);

            // Comparar el valor actual con el mayor del resto
            return Math.max(reco.valor, mayorResto);
        }
    }

    // Método principal
    public static void main(String[] args) {
        Lista lista = new Lista();

        // Insertar varios números
        lista.insertar(15);
        lista.insertar(42);
        lista.insertar(8);
        lista.insertar(31);
        lista.insertar(27);

        lista.mostrar();

        // Calcular el mayor valor recursivamente
        int mayor = lista.mayorRecursivo(lista.cabeza);

        // Mostrar resultado
        System.out.println("✅ El mayor elemento es: " + mayor);
    }
}
/*Explicación del funcionamiento
Se define una clase Nodo con un valor y un enlace al siguiente nodo.

La clase Lista gestiona la cabeza y los métodos:

insertar() para añadir elementos.

mostrar() para imprimir la lista.

mayorRecursivo() para recorrer la lista y comparar valores.

El caso base ocurre cuando reco.siguiente == null (último nodo).

En cada llamada recursiva se compara el valor actual con el mayor del resto de la lista.

Ejemplo de salida
Código
Lista: 15 → 42 → 8 → 31 → 27
✅ El mayor elemento es: 42*/
