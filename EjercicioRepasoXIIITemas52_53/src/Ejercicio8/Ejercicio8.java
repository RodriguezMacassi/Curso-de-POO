/*Árbol NO binario: contar hojas e interiores*/
package Ejercicio8;

import java.util.ArrayList;
import java.util.List;

class NodoN {
    int dato;
    List<NodoN> hijos = new ArrayList<>();

    public NodoN(int d) {
        dato = d;
    }
}

public class Ejercicio8 {

    static int hojas = 0;
    static int interiores = 0;

    public static void main(String[] args) {

        NodoN raiz = new NodoN(1);
        NodoN a = new NodoN(2);
        NodoN b = new NodoN(3);
        NodoN c = new NodoN(4);

        raiz.hijos.add(a);
        raiz.hijos.add(b);
        b.hijos.add(c);

        recorrer(raiz);

        System.out.println("Hojas: " + hojas);
        System.out.println("Interiores: " + interiores);
    }

    public static void recorrer(NodoN n) {
        if (n.hijos.isEmpty()) {
            hojas++;
        } else {
            interiores++;
            for (NodoN h : n.hijos) recorrer(h);
        }
    }
}
