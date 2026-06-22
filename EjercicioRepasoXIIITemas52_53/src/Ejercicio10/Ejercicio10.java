/*Comprobar si un árbol binario es ordenado (BST)*/
package Ejercicio10;

class NodoBST {
    int dato;
    NodoBST izq, der;

    public NodoBST(int d) {
        dato = d;
    }
}

public class Ejercicio10 {

    public static void main(String[] args) {
        NodoBST raiz = new NodoBST(10);
        raiz.izq = new NodoBST(5);
        raiz.der = new NodoBST(20);
        raiz.izq.izq = new NodoBST(2);
        raiz.izq.der = new NodoBST(7);
        raiz.der.izq = new NodoBST(15);

        if (esBST(raiz, Integer.MIN_VALUE, Integer.MAX_VALUE))
            System.out.println("El árbol es un BST válido.");
        else
            System.out.println("El árbol NO es un BST.");
    }

    public static boolean esBST(NodoBST n, int min, int max) {
        if (n == null) return true;

        if (n.dato <= min || n.dato >= max) return false;

        return esBST(n.izq, min, n.dato) &&
               esBST(n.der, n.dato, max);
    }
}
