/*Versión correcta del ejercicio 4 (una sola clase)
java
4. Implementa una lista simplemente enlazada de números enteros. Añade varios nodos al principio de la lista y crea un método recursivo que cuente cuántos nodos contiene la lista.

El método deberá detenerse cuando llegue a null.*/
package Ejercicio4;

class Nodo {
    int dato;
    Nodo sig;

    public Nodo(int d) {
        dato = d;
        sig = null;
    }
}

public class Ejercicio4 {
    Nodo inicio = null;

    public void insertarInicio(int d) {
        Nodo nuevo = new Nodo(d);
        nuevo.sig = inicio;
        inicio = nuevo;
    }

    public int contar(Nodo n) {
        if (n == null) return 0;
        return 1 + contar(n.sig);
    }

    public static void main(String[] args) {
        Ejercicio4 lista = new Ejercicio4();
        lista.insertarInicio(10);
        lista.insertarInicio(20);
        lista.insertarInicio(30);

        System.out.println("Nodos: " + lista.contar(lista.inicio));
    }

 
	}
 
