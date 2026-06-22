/*Cada nodo representa un jugador con su nombre y puntuación actual.*/
package ejercicio3;
class NodoJugador {
    String nombre;
    int puntuacion;
    NodoJugador siguiente;
    NodoJugador anterior;

    public NodoJugador(String nombre, int puntuacion) {
        this.nombre = nombre;
        this.puntuacion = puntuacion;
        this.siguiente = this.anterior = null;
    }
}
/*
Ejercicio3	   Tipo de dato	        Operaciones clave	                     Concepto que demuestra
Juego de mesa	jugador, puntuación	insertar, eliminar, avanzar, retroceder	control de turnos y búsqueda del máximo*/