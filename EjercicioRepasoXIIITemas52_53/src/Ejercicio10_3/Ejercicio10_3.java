/*
 
Verificar si un árbol cualquiera es un BST
🔍 ¿Qué diferencia tiene respecto al 10_2?
En el 10_2 el árbol se construye como un BST, por lo que siempre será válido.

En el 10_3 el usuario puede crear un árbol incorrecto, por ejemplo:

Código
       10
      /  \
     5    20
    / \
   2  50   ← ERROR: 50 no puede estar en el subárbol izquierdo

*/
package Ejercicio10_3;
 

import java.util.Scanner;

class Nodo {
    int dato;
    Nodo izq, der;

    public Nodo(int d) {
        dato = d;
        izq = der = null;
    }
}

public class Ejercicio10_3 {

    // Construcción manual del árbol por el usuario
    public static Nodo crearArbol(Scanner sc) {
        System.out.print("Introduce un número (o -1 para nodo vacío): ");
        int valor = sc.nextInt();

        if (valor == -1) return null;

        Nodo n = new Nodo(valor);

        System.out.println("Introduce hijo izquierdo de " + valor);
        n.izq = crearArbol(sc);

        System.out.println("Introduce hijo derecho de " + valor);
        n.der = crearArbol(sc);

        return n;
    }

    // Verificar si el árbol es un BST válido
    public static boolean esBST(Nodo n, int min, int max) {
        if (n == null) return true;

        if (n.dato <= min || n.dato >= max)
            return false;

        return esBST(n.izq, min, n.dato) &&
               esBST(n.der, n.dato, max);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Construye el árbol manualmente.");
        System.out.println("Usa -1 para indicar que un nodo está vacío.\n");

        Nodo raiz = crearArbol(sc);

        if (esBST(raiz, Integer.MIN_VALUE, Integer.MAX_VALUE))
            System.out.println("\nEl árbol ES un árbol binario ordenado (BST).");
        else
            System.out.println("\nEl árbol NO es un BST válido.");
    }
}

