/*Mostrar todos los caminos desde la raíz hasta cada hoja (recursivo)
 * 5. Dado un árbol binario ya implementado, desarrolla un método recursivo que muestre todos los caminos desde la raíz hasta cada nodo hoja.

Ejemplo

Árbol:

  A 
 / \ 
B   C
/    \ 
D     E

Salida:

A → B → D
 A → B → E 
 A → C
*/

package Ejercicio5;

import java.util.ArrayList;
import java.util.List;

public class Ejercicio5 {

    // Clase Nodo del árbol binario
    static class Nodo {
        String valor;
        Nodo izquierda;
        Nodo derecha;

        Nodo(String valor) {
            this.valor = valor;
        }
    }

    // Clase Árbol
    static class ArbolBinario {
        Nodo raiz;

        // Método recursivo para mostrar todos los caminos
        void mostrarCaminos(Nodo nodo, List<String> camino) {
            if (nodo == null) return;

            // Añadir el nodo actual al camino
            camino.add(nodo.valor);

            // Si es hoja, mostrar el camino completo
            if (nodo.izquierda == null && nodo.derecha == null) {
                System.out.println(String.join(" → ", camino));
            } else {
                // Recorrer subárbol izquierdo y derecho
                mostrarCaminos(nodo.izquierda, new ArrayList<>(camino));
                mostrarCaminos(nodo.derecha, new ArrayList<>(camino));
            }
        }
    }

    public static void main(String[] args) {
        // Crear árbol de ejemplo
        ArbolBinario arbol = new ArbolBinario();
        arbol.raiz = new Nodo("A");
        arbol.raiz.izquierda = new Nodo("B");
        arbol.raiz.derecha = new Nodo("C");
        arbol.raiz.izquierda.izquierda = new Nodo("D");
        arbol.raiz.izquierda.derecha = new Nodo("E");

        System.out.println("🌳 Caminos desde la raíz hasta cada hoja:\n");
        arbol.mostrarCaminos(arbol.raiz, new ArrayList<>());
    }
}

/*Explicación del funcionamiento
Se define una clase Nodo con referencias a izquierda y derecha.

El método mostrarCaminos():

Recibe el nodo actual y una lista con el camino recorrido.

Añade el nodo actual al camino.

Si el nodo es hoja (sin hijos), imprime el camino completo.

Si no, llama recursivamente a los hijos izquierdo y derecho.

Se usa new ArrayList<>(camino) para copiar el camino y evitar que las ramas se mezclen.


Ejemplo de salida
Código

Caminos desde la raíz hasta cada hoja:

A → B → D
A → B → E
A → C

Conceptos clave
Recursividad: cada llamada explora una rama del árbol.

Caso base: cuando el nodo es hoja.

Estructura dinámica: el árbol se construye con nodos enlazados.

Listas temporales: se usan para almacenar el camino actual.
 */