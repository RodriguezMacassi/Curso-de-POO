/*1.	Implementa una lista circular doblemente encadenada que represente una línea circular de metro.
Cada nodo almacenará:
•	Nombre de la estación. 
•	Tiempo estimado hasta la siguiente estación. 
El programa deberá:
•	Añadir estaciones. 
•	Eliminar estaciones por nombre. 
•	Recorrer la línea en sentido horario. 
•	Recorrer la línea en sentido antihorario. 
•	Calcular el tiempo total necesario para completar una vuelta completa. 
Ejemplo: 
Sol → Gran Vía → Callao → Ópera → Sol
 
*/

package ejercicio4;

public class MainM {
    public static void main(String[] args) {
        LineaMetro linea = new LineaMetro();

        linea.agregarEstacion("Sol", 2);
        linea.agregarEstacion("Gran Vía", 3);
        linea.agregarEstacion("Callao", 2);
        linea.agregarEstacion("Ópera", 4);

        linea.recorrerHorario();
        linea.tiempoTotal();
        linea.eliminarEstacion("Callao");
        linea.recorrerAntihorario();
    }
}
/*Sustentación técnica
Circularidad: el último nodo enlaza con el primero, simulando una línea cerrada.

Doble enlace: permite recorrer en ambos sentidos (horario y antihorario).

Ventaja: se puede calcular el tiempo total sin estructuras adicionales.

Complejidad: recorrido y cálculo son O(n), inserción al final O(1).

Aplicación práctica: ideal para sistemas de transporte, simuladores o recorridos cíclicos.*/