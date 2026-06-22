/*Desarrolla un programa en Java que represente un árbol binario de forma manual y permita analizar algunos de los conceptos estudiados en la Unidad 52.
El programa deberá crear el siguiente árbol:
        A
       / \
      B   C
     / \   \
    D   E   F

El programa deberá mostrar por pantalla:
1.	La raíz del árbol. 
2.	Los nodos hoja. 
3.	Los nodos interiores. 
4.	El nivel máximo del árbol. 
5.	El grado de cada nodo. 
6.	El grado del árbol. 
7.	Si el árbol es binario. 
8.	Si el árbol está perfectamente equilibrado.
*/
package Ejercicios;

public class ConceptosArbol {

	    static class Nodo {
	        String info;
	        Nodo izquierdo;
	        Nodo derecho;

	        Nodo(String info) {
	            this.info = info;
	            izquierdo = null;
	            derecho = null;
	        }
	    }

	    private Nodo raiz;

	    public ConceptosArbol() {
	        raiz = null;
	    }

	    public void crearArbol() {
	        raiz = new Nodo("A");

	        raiz.izquierdo = new Nodo("B");
	        raiz.derecho = new Nodo("C");

	        raiz.izquierdo.izquierdo = new Nodo("D");
	        raiz.izquierdo.derecho = new Nodo("E");

	        raiz.derecho.derecho = new Nodo("F");
	    }

	    public void mostrarRaiz() {
	        System.out.println("Raíz del árbol: " + raiz.info);
	    }

	    public void mostrarHojas(Nodo reco) {
	        if (reco != null) {
	            if (reco.izquierdo == null && reco.derecho == null) {
	                System.out.print(reco.info + " ");
	            }
	            mostrarHojas(reco.izquierdo);
	            mostrarHojas(reco.derecho);
	        }
	    }

	    public void mostrarInteriores(Nodo reco) {
	        if (reco != null) {
	            if (reco.izquierdo != null || reco.derecho != null) {
	                System.out.print(reco.info + " ");
	            }
	            mostrarInteriores(reco.izquierdo);
	            mostrarInteriores(reco.derecho);
	        }
	    }

	    public int altura(Nodo reco) {
	        if (reco == null) {
	            return 0;
	        }

	        int alturaIzquierda = altura(reco.izquierdo);
	        int alturaDerecha = altura(reco.derecho);

	        return Math.max(alturaIzquierda, alturaDerecha) + 1;
	    }

	    public int gradoNodo(Nodo reco) {
	        int grado = 0;

	        if (reco.izquierdo != null) {
	            grado++;
	        }

	        if (reco.derecho != null) {
	            grado++;
	        }

	        return grado;
	    }

	    public int gradoArbol(Nodo reco) {
	        if (reco == null) {
	            return 0;
	        }

	        int gradoActual = gradoNodo(reco);
	        int gradoIzquierdo = gradoArbol(reco.izquierdo);
	        int gradoDerecho = gradoArbol(reco.derecho);

	        return Math.max(gradoActual, Math.max(gradoIzquierdo, gradoDerecho));
	    }

	    public boolean esBinario(Nodo reco) {
	        if (reco == null) {
	            return true;
	        }

	        return gradoNodo(reco) <= 2
	                && esBinario(reco.izquierdo)
	                && esBinario(reco.derecho);
	    }

	    public int contarNodos(Nodo reco) {
	        if (reco == null) {
	            return 0;
	        }

	        return 1 + contarNodos(reco.izquierdo) + contarNodos(reco.derecho);
	    }

	    public boolean perfectamenteEquilibrado(Nodo reco) {
	        if (reco == null) {
	            return true;
	        }

	        int nodosIzquierda = contarNodos(reco.izquierdo);
	        int nodosDerecha = contarNodos(reco.derecho);

	        int diferencia = Math.abs(nodosIzquierda - nodosDerecha);

	        return diferencia <= 1
	                && perfectamenteEquilibrado(reco.izquierdo)
	                && perfectamenteEquilibrado(reco.derecho);
	    }

	    public void mostrarGrados(Nodo reco) {
	        if (reco != null) {
	            System.out.println("Grado del nodo " + reco.info + ": " + gradoNodo(reco));
	            mostrarGrados(reco.izquierdo);
	            mostrarGrados(reco.derecho);
	        }
	    }

	    public static void main(String[] args) {
	        ConceptosArbol arbol = new ConceptosArbol();

	        arbol.crearArbol();

	        arbol.mostrarRaiz();

	        System.out.print("Nodos hoja: ");
	        arbol.mostrarHojas(arbol.raiz);
	        System.out.println();

	        System.out.print("Nodos interiores: ");
	        arbol.mostrarInteriores(arbol.raiz);
	        System.out.println();

	        System.out.println("Nivel máximo del árbol: " + arbol.altura(arbol.raiz));

	        arbol.mostrarGrados(arbol.raiz);

	        System.out.println("Grado del árbol: " + arbol.gradoArbol(arbol.raiz));

	        if (arbol.esBinario(arbol.raiz)) {
	            System.out.println("El árbol es binario.");
	        } else {
	            System.out.println("El árbol no es binario.");
	        }

	        if (arbol.perfectamenteEquilibrado(arbol.raiz)) {
	            System.out.println("El árbol está perfectamente equilibrado.");
	        } else {
	            System.out.println("El árbol no está perfectamente equilibrado.");
	        }
	    }
	}

 