/*Contar pares e impares en una lista enlazada (recursivo)
 * 3. Implementa una lista enlazada de enteros y crea dos métodos recursivos:

· contarPares()

· contarImpares()

El programa deberá mostrar cuántos nodos contienen números pares e impares.

Ejemplo

Lista: 8 → 15 → 22 → 7 → 10

Salida:

Pares: 3 Impares: 2*/
package Ejercicio3;
public class Ejercicio3 {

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

        // Método recursivo para contar pares
        int contarPares(Nodo reco) {
            if (reco == null) return 0; // caso base
            int cuenta = (reco.valor % 2 == 0) ? 1 : 0;
            return cuenta + contarPares(reco.siguiente);
        }

        // Método recursivo para contar impares
        int contarImpares(Nodo reco) {
            if (reco == null) return 0; // caso base
            int cuenta = (reco.valor % 2 != 0) ? 1 : 0;
            return cuenta + contarImpares(reco.siguiente);
        }
    }

    // Método principal
    public static void main(String[] args) {
        Lista lista = new Lista();

        // Insertar varios números
        lista.insertar(8);
        lista.insertar(15);
        lista.insertar(22);
        lista.insertar(7);
        lista.insertar(10);

        lista.mostrar();

        // Contar pares e impares recursivamente
        int pares = lista.contarPares(lista.cabeza);
        int impares = lista.contarImpares(lista.cabeza);

        // Mostrar resultado
        System.out.println("Pares: " + pares + "  Impares: " + impares);
    }
}
/*Explicación del funcionamiento
Se define una clase Nodo con un valor y un enlace al siguiente nodo.

La clase Lista gestiona la cabeza y los métodos:

insertar() para añadir elementos.

mostrar() para imprimir la lista.

contarPares() y contarImpares() para recorrer la lista recursivamente.

El caso base ocurre cuando reco == null (fin de lista).

En cada llamada recursiva se suma 1 si el valor cumple la condición (par o impar).

💡 Ejemplo de salida
Código
Lista: 8 → 15 → 22 → 7 → 10
Pares: 3  Impares: 2*/
 