
/*Desarrolla una aplicación que gestione una línea de metro utilizando una lista genérica doblemente encadenada.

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

El usuario podrá recorrer la línea en ambos se*/
package Ejercicio2;

class Nodo<T> {
    T info;
    Nodo<T> sig, ant;

    public Nodo(T info) {
        this.info = info;
        this.sig = null;
        this.ant = null;
    }
}
