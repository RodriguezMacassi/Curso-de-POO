
/*Codogo Java(de una sola Clase)
 * 1. Desarrolla un programa que permita almacenar las calificaciones de un grupo de alumnos en un árbol binario ordenado.

El programa deberá:

· Insertar las notas en el árbol.

· Mostrar las notas mediante recorrido entreorden.

· Indicar la nota más baja y la más alta almacenadas.

Ejemplo

Notas introducidas: 7, 4, 9, 2, 6, 8, 10

Salida entreorden: 2 - 4 - 6 - 7 - 8 - 9 - 10
 * */
package Ejercicios_1;

public class Nodo {
    int nota;
    Nodo izquierda, derecha;

    // Constructor
    public Nodo(int nota) {
        this.nota = nota;
        izquierda = derecha = null;
    }

    // Insertar una nota en el árbol
    public Nodo insertar(Nodo raiz, int nota) {
        if (raiz == null) {
            raiz = new Nodo(nota);
        } else if (nota < raiz.nota) {
            raiz.izquierda = insertar(raiz.izquierda, nota);
        } else if (nota > raiz.nota) {
            raiz.derecha = insertar(raiz.derecha, nota);
        }
        return raiz;
    }

    // Recorrido entreorden (inorden)
    public void entreorden(Nodo raiz) {
        if (raiz != null) {
            entreorden(raiz.izquierda);
            System.out.print(raiz.nota + " ");
            entreorden(raiz.derecha);
        }
    }

    // Buscar nota mínima
    public int notaMinima(Nodo raiz) {
        while (raiz.izquierda != null) {
            raiz = raiz.izquierda;
        }
        return raiz.nota;
    }

    // Buscar nota máxima
    public int notaMaxima(Nodo raiz) {
        while (raiz.derecha != null) {
            raiz = raiz.derecha;
        }
        return raiz.nota;
    }

    // Método principal
    public static void main(String[] args) {
        Nodo arbol = new Nodo(0);
        Nodo raiz = null;

        int[] notas = {7, 4, 9, 2, 6, 8, 10};
        System.out.print("Notas introducidas: ");
        for (int n : notas) {
            System.out.print(n + " ");
            raiz = arbol.insertar(raiz, n);
        }
        System.out.println();

        System.out.print("Salida entreorden: ");
        arbol.entreorden(raiz);
        System.out.println();

        System.out.println("Nota más baja: " + arbol.notaMinima(raiz));
        System.out.println("Nota más alta: " + arbol.notaMaxima(raiz));
    }
}
/*
 * Objetivo:
 * Objetivo
Crear un programa en Java que:

Inserte las notas de los alumnos en un árbol binario ordenado.

Muestre las notas mediante recorrido entreorden (inorden).

Indique la nota más baja y la más alta almacenadas.

Salia Esperada
 * Notas introducidas: 7 4 9 2 6 8 10
Salida entreorden: 2 4 6 7 8 9 10
Nota más baja: 2
Nota más alta: 10

        7
       / \
      4   9
     / \   \
    2   6   10
           /
          8
Explicación paso a paso
7 → es la raíz.

4 → menor que 7 → va a la izquierda.

9 → mayor que 7 → va a la derecha.

2 → menor que 7 y menor que 4 → va a la izquierda de 4.

6 → menor que 7 pero mayor que 4 → va a la derecha de 4.

8 → mayor que 7 pero menor que 9 → va a la izquierda de 9.

10 → mayor que 7 y mayor que 9 → va a la derecha de 9.

Recorrido entreorden (inorden)
Si recorres el árbol en orden Izquierda → Nodo → Derecha, obtienes:
2 - 4 - 6 - 7 - 8 - 9 - 10
*/
