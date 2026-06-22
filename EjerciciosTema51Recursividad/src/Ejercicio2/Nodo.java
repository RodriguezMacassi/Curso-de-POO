/*2. Desarrolla una clase que implemente una lista simplemente enlazada de enteros.

El programa deberá permitir:

· Insertar nodos al principio.

· Mostrar la lista en orden normal.

· Mostrar la lista en orden inverso utilizando recursividad.

Ejemplo

Lista almacenada: 8 → 3 → 15 → 20

Salida inversa: 20 - 15 - 3 - 8

Restricción: No se permite utilizar pilas (Stack) ni vectores auxiliares.*/
package Ejercicio2;

public class Nodo {
    int dato;
    Nodo siguiente;

    public Nodo(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}
