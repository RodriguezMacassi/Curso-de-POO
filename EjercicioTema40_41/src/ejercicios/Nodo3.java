package ejercicios;

/*3. Insertar nodos al principio
Realiza un programa que permita:
· Insertar números enteros al principio de una lista
· Mostrar posteriormente todos los elementos
Ejemplo:

Insertar: 7 Insertar: 4 Insertar: 9
Resultado:
9 -> 4 -> 7 */
 
public class Nodo3 {
    int info;       // información del nodo
    Nodo3 sig;       // referencia al siguiente nodo

    // Constructor
    public Nodo3(int i) {
        info = i;
        sig = null;
    }

    public static void main(String[] args) {
        Nodo3 raiz = null; // lista vacía

        // Insertar nodos al principio
        raiz = insertarAlPrincipio(raiz, 7);
        raiz = insertarAlPrincipio(raiz, 4);
        raiz = insertarAlPrincipio(raiz, 9);

        // Mostrar la lista
        mostrarLista(raiz);
    }

    // Método para insertar al principio
    public static Nodo3 insertarAlPrincipio(Nodo3 raiz, int valor) {
        Nodo3 nuevo = new Nodo3(valor);
        nuevo.sig = raiz; // el nuevo nodo apunta al anterior primero
        raiz = nuevo;     // ahora el nuevo nodo es la raíz
        return raiz;
    }

    // Método para mostrar la lista
    public static void mostrarLista(Nodo3 raiz) {
        Nodo3 actual = raiz;
        while (actual != null) {
            System.out.print(actual.info);
            if (actual.sig != null) {
                System.out.print(" -> ");
            }
            actual = actual.sig;
        }
    }
}