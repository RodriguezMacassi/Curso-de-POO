/*Sumar los elementos de una lista enlazada (recursivo)*/

package Ejercicio3_2;
public class Ejercicio3_2 {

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

        // Método recursivo para sumar los elementos
        int sumarRecursivo(Nodo reco) {
            if (reco == null) return 0; // caso base
            return reco.valor + sumarRecursivo(reco.siguiente);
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

        // Calcular la suma recursivamente
        int suma = lista.sumarRecursivo(lista.cabeza);

        // Mostrar resultado
        System.out.println("✅ La suma total de los elementos es: " + suma);
    }
}

/*Explicación del funcionamiento
Se define una clase Nodo con un valor y un enlace al siguiente nodo.

La clase Lista gestiona la cabeza y los métodos:

insertar() para añadir elementos.

mostrar() para imprimir la lista.

sumarRecursivo() para recorrer la lista acumulando los valores.

El caso base ocurre cuando reco == null (fin de lista).

En cada llamada recursiva se suma el valor actual con el resultado del resto de la lista.

💡 Ejemplo de salida
Código
Lista: 8 → 15 → 22 → 7 → 10
✅ La suma total de los elementos es: 62*/