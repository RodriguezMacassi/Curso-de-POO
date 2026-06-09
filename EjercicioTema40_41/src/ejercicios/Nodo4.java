/*Ejercico 4
 * . Crear una clase Nodo
Crea en Java una clase llamada Nodo que contenga:
· Un atributo entero llamado info
· Un atributo llamado sig que almacene la referencia al siguiente nodo
Después:
· Crea un objeto de la clase Nodo
· Guarda el valor 15
· Muestra el contenido por pantalla*/
 package ejercicios;

public class Nodo4 {
    int info;       // información del nodo
    Nodo4 sig;      // referencia al siguiente nodo

    // Constructor
    public Nodo4(int i) {
        info = i;
        sig = null;
    }

    public static void main(String[] args) {
        Nodo4 raiz = null; // lista vacía

        // Insertar varios nodos al principio
        raiz = insertarAlPrincipio(raiz, 5);
        raiz = insertarAlPrincipio(raiz, 10);
        raiz = insertarAlPrincipio(raiz, 15);
        raiz = insertarAlPrincipio(raiz, 20);
        raiz = insertarAlPrincipio(raiz, 25);
        raiz = insertarAlPrincipio(raiz, 30);

        // Mostrar la lista
        mostrarLista(raiz);

        // Contar los nodos
        int cantidad = contarNodos(raiz);
        System.out.println("\nLa lista contiene " + cantidad + " nodos");
    }

    // Método para insertar al principio
    public static Nodo4 insertarAlPrincipio(Nodo4 raiz, int valor) {
        Nodo4 nuevo = new Nodo4(valor);
        nuevo.sig = raiz; // el nuevo nodo apunta al anterior primero
        raiz = nuevo;     // ahora el nuevo nodo es la raíz
        return raiz;
    }

    // Método para mostrar la lista
    public static void mostrarLista(Nodo4 raiz) {
        Nodo4 actual = raiz;
        while (actual != null) {
            System.out.print(actual.info + " ");
            actual = actual.sig;
        }
    }

    // Método para contar los nodos
    public static int contarNodos(Nodo4 raiz) {
        int contador = 0;
        Nodo4 actual = raiz;
        while (actual != null) {
            contador++;
            actual = actual.sig;
        }
        return contador;
    }
}

