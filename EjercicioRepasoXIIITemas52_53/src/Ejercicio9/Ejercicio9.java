/**/
/*Árbol binario: calcular altura máxima*/
package Ejercicio9;
 
	class NodoB {
	    int dato;
	    NodoB izq, der;

	    public NodoB(int d) {
	        dato = d;
	    }
	}

	public class Ejercicio9 {

	    public static void main(String[] args) {
	        NodoB raiz = new NodoB(10);
	        raiz.izq = new NodoB(5);
	        raiz.der = new NodoB(20);
	        raiz.izq.izq = new NodoB(3);
	        raiz.izq.der = new NodoB(7);
	        raiz.der.der = new NodoB(30);

	        System.out.println("Altura del árbol: " + altura(raiz));
	    }

	    public static int altura(NodoB n) {
	        if (n == null) return 0;
	        return 1 + Math.max(altura(n.izq), altura(n.der));
	    }
	}

