/*
 * Desarrolla una aplicación que gestione una línea de metro utilizando una lista genérica doblemente encadenada.
Cada estación tendrá:
· Nombre.
· Número de viajeros diarios.
El programa deberá permitir:
1. Añadir estaciones al principio y al final de la línea.
2. Mostrar todas las estaciones desde la primera hasta la última.
3. Mostrar todas las estaciones desde la última hasta la primera.
4. Buscar una estación por nombre.
5. Eliminar una estación determinada.
6. Mostrar el número total de estaciones existentes.
Ejemplo
Sol Gran Vía Tribunal Bilbao Iglesia

El usuario podrá recorrer la línea en ambos se
 */
package Ejercicio2;
 

public class Estacion {
    private String nombre;
    private int viajerosDiarios;

    public Estacion(String nombre, int viajerosDiarios) {
        this.nombre = nombre;
        this.viajerosDiarios = viajerosDiarios;
    }

    public String getNombre() {
        return nombre;
    }

    public int getViajerosDiarios() {
        return viajerosDiarios;
    }

    @Override
    public String toString() {
        return nombre + " (" + viajerosDiarios + " viajeros)";
    }
}
