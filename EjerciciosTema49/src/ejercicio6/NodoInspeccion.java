/*Cada nodo representa un punto de inspección con su código y descripción.*/

package ejercicio6;

class NodoInspeccion {
    int codigo;
    String descripcion;
    NodoInspeccion siguiente;
    NodoInspeccion anterior;

    public NodoInspeccion(int codigo, String descripcion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.siguiente = this.anterior = null;
    }
}


 
