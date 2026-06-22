/*Cada nodo representa un cliente con su código y nombre.*/
package ejercicio5;
class NodoCliente {
    int codigo;
    String nombre;
    NodoCliente siguiente;
    NodoCliente anterior;

    public NodoCliente(int codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.siguiente = this.anterior = null;
    }
}
/*
Ejercicio 5	        Tipo de dato	Operaciones clave	                Concepto que demuestra
 
Clientes pendientes	código, nombre	atender, pasar siguiente, eliminar	simulación de cola circular permanente*/
