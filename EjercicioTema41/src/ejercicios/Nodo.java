/*Ejercicio 4. Contar nodos de una lista
Crea un programa que:
· Genere una lista enlazada con varios números
· Recorra todos los nodos
· Muestre cuántos nodos contiene la lista
Ejemplo:
La lista contiene 6 nodos*/

 package ejercicios;

public class Nodo {
    int info;       // información del nodo
    Nodo sig;       // referencia al siguiente nodo

    // Constructor
    public Nodo(int i) {
        info = i;
        sig = null;
    }

    public static void main(String[] args) {
        Nodo raiz = null; // lista vacía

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
    public static Nodo insertarAlPrincipio(Nodo raiz, int valor) {
        Nodo nuevo = new Nodo(valor);
        nuevo.sig = raiz;
        raiz = nuevo;
        return raiz;
    }

    // Método para mostrar la lista
    public static void mostrarLista(Nodo raiz) {
        Nodo actual = raiz;
        while (actual != null) {
            System.out.print(actual.info + " ");
            actual = actual.sig;
        }
    }

    // Método para contar los nodos
    public static int contarNodos(Nodo raiz) {
        int contador = 0;
        Nodo actual = raiz;
        while (actual != null) {
            contador++;
            actual = actual.sig;
        }
        return contador;
    }
}
/*Explicación paso a paso
Clase Nodo
Define la estructura del nodo con:

info: el valor almacenado (entero).

sig: el apuntador al siguiente nodo.

Creación de la lista  
Se empieza con una lista vacía (raiz = null) y se van insertando nodos al principio.

Inserción  
Cada nuevo nodo se convierte en la raíz y apunta al anterior:

Código
[30 | →] → [25 | →] → [20 | →] → [15 | →] → [10 | →] → [5 | *]
Recorrido y conteo  
El método contarNodos recorre la lista desde la raíz hasta el último nodo (sig == null) y cuenta cuántos hay.

 Salida esperada
Código
30 25 20 15 10 5 
La lista contiene 6 nodos*/
