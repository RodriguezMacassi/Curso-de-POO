/*3. Implementa un método recursivo que calcule cuántos nodos tiene una lista simplemente enlazada.

El programa deberá:

· Insertar elementos en la lista.

· Mostrar la cantidad total de nodos usando recursividad.

Ejemplo:

Lista: 12 → 7 → 4 → 9 → 18

Resultado: La lista contiene 5 nodos.

Pista: cantidad(reco) = 1 + cantidad(reco.sig)

Caso base:

reco == null
*/
package Ejercicio3;

public class Nodo {
    int dato;
    Nodo siguiente;

    public Nodo(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}
