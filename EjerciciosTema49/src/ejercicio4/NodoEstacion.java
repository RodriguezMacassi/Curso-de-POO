/*Cada nodo representa una estación con su nombre y el tiempo estimado hasta la siguiente.*/

package ejercicio4;

class NodoEstacion {
    String nombre;
    int tiempo; // minutos hasta la siguiente estación
    NodoEstacion siguiente;
    NodoEstacion anterior;

    public NodoEstacion(String nombre, int tiempo) {
        this.nombre = nombre;
        this.tiempo = tiempo;
        this.siguiente = this.anterior = null;
    }
}
/*
Ejercicio 4	    Tipo de dato	     Operaciones clave	                             Concepto que demuestra
 
Línea de metro	estación, tiempo	recorrer horario/antihorario, calcular total	recorrido circular con acumulación de tiempos*/
