/*Ejercicio 2. Crear una lista enlazada simple
Elabora un programa en Java que:
· Cree tres nodos manualmente
· Guarde los valores 5, 10 y 20
· Enlace los nodos entre sí
· Recorra la lista mostrando todos los valores almacenados
Salida esperada:

5 10 20
 * */

package ejercicios;

public class Nodo2 {
    int info;       // información del nodo
    Nodo2 sig;       // referencia al siguiente nodo

    // Constructor
    public Nodo2(int i) {
        info = i;
        sig = null;
    }

    public static void main(String[] args) {
        // Crear tres nodos manualmente
        Nodo2 nodo1 = new Nodo2(5);
        Nodo2 nodo2 = new Nodo2(10);
        Nodo2 nodo3 = new Nodo2(20);

        // Enlazar los nodos entre sí
        nodo1.sig = nodo2;
        nodo2.sig = nodo3;

        // Recorrer la lista y mostrar los valores
        Nodo2 actual = nodo1;
        while (actual != null) {
            System.out.print(actual.info + " ");
            actual = actual.sig;
        }
    }
}
