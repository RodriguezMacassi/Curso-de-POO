 /*Desarrolla un programa que implemente una pila enlazada de números enteros mediante las clases Nodo y Pila.
El programa deberá mostrar un menú con las siguientes opciones:
1.	Insertar un número en la pila.
2.	Extraer un número de la pila.
3.	Mostrar todos los elementos de la pila.
4.	Mostrar cuántos elementos contiene la pila.
5.	Comprobar si la pila está vacía.
6.	Salir.
Requisitos:
a.	No se permite utilizar arrays ni colecciones de Java.
b.	Toda la gestión debe realizarse mediante nodos enlazados.
*/

package ejercicios;

import java.util.Scanner;

@SuppressWarnings("unused")
class Nodo {
    int dato;
    Nodo siguiente;

    public Nodo(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}

 