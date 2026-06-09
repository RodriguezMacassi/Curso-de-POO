 /*Cola de números con menú
Crea un programa que implemente una cola enlazada de enteros con las clases Nodo y Cola.
Debe incluir un menú con estas opciones:
1. Insertar número en la cola. 
2. Extraer número de la cola. 
3. Imprimir cola completa. 
4. Comprobar si la cola está vacía. 
5. Salir. 
No se permite usar arrays ni colecciones.*/

package ejercicios;

class Nodo {
    int dato;
    Nodo siguiente;

    public Nodo(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}
