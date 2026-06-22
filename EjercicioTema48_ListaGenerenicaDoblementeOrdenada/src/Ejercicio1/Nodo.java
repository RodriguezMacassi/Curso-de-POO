/*1. Plantear una clase para administrar una lista genérica doblemente encadenada implementando los siguientes métodos:
a) Insertar un nodo al principio de la lista.
b) Insertar un nodo al final de la lista.
c) Insertar un nodo en la segunda posición. Si la lista está vacía no se inserta el nodo.
d) Insertar un nodo en la anteúltima posición.
e) Borrar el primer nodo.
f) Borrar el segundo nodo.
g) Borrar el último nodo.
h) Borrar el nodo con información mayor.*/
package Ejercicio1;

 class Nodo<T>{
	 T info;
	 Nodo<T> sig,ant;
	 
     public Nodo(T info) {
    	 this.info = info;
    	 this.sig = null;
    	 this.ant = null;
    	 
     }
	 
 }
 


