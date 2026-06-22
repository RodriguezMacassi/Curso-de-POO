/*Árbol binario ordenado con datos introducidos por teclado*/
 package Ejercicio10_2;

import java.util.Scanner;

class Nodo {
    int dato;
    Nodo izq, der;

    public Nodo(int d) {
        dato = d;
        izq = der = null;
    }
}

public class Ejercicio10_2 {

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
        Ejercicio10_2 arbol = new Ejercicio10_2();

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
        
        sc.close();
    }
}
/*
Enviar un mensaje a Copilot

Smart
✔ 2. El árbol se construye automáticamente como un BST
Cada número se coloca en su sitio correcto.

✔ 3. Se verifica recursivamente
Subárbol izquierdo < nodo

Subárbol derecho > nodo

Se comprueba todo el árbol con límites dinámicos

✔ 4. Resultado final
El programa indica si el árbol es válido o no.*/
