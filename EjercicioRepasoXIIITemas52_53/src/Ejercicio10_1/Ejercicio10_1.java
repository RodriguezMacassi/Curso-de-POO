/*Árbol binario ordenado con datos introducidos por teclado*/
package Ejercicio10_1;


import java.util.Scanner;

class Nodo {
    int dato;
    Nodo izq, der;

    public Nodo(int d) {
        dato = d;
        izq = der = null;
    }
}

public class Ejercicio10_1{

    Nodo raiz = null;

    // Insertar respetando las reglas de un BST
    public void insertar(int d) {
        raiz = insertarRec(raiz, d);
    }

    private Nodo insertarRec(Nodo n, int d) {
        if (n == null) return new Nodo(d);

        if (d < n.dato)
            n.izq = insertarRec(n.izq, d);
        else
            n.der = insertarRec(n.der, d);

        return n;
    }

    // Verificar si el árbol es un BST válido
    public boolean esBST() {
        return esBSTRec(raiz, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private boolean esBSTRec(Nodo n, int min, int max) {
        if (n == null) return true;

        if (n.dato <= min || n.dato >= max)
            return false;

        return esBSTRec(n.izq, min, n.dato) &&
               esBSTRec(n.der, n.dato, max);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Ejercicio10 arbol = new Ejercicio10();

        System.out.println("Introduce números para el árbol (0 para terminar):");

        while (true) {
            int num = sc.nextInt();
            if (num == 0) break;
            arbol.insertar(num);
        }

        if (arbol.esBST())
            System.out.println("El árbol ES un árbol binario ordenado (BST).");
        else
            System.out.println("El árbol NO es un BST válido.");
    }
}
/*Cómo funciona
✔ El usuario introduce valores
Ejemplo:

Código
50 30 70 20 40 60 80 0
✔ Se construye un árbol binario ordenado
Cada número se coloca en su posición correcta.

✔ Se verifica recursivamente
Subárbol izquierdo < nodo

Subárbol derecho > nodo

Se comprueba todo el árbol con límites dinámicos

✔ Resultado final
El programa indica si el árbol es válido o no.*/
