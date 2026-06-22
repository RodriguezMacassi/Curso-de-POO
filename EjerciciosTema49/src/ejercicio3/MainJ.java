/*3.	Desarrolla una aplicación para gestionar los turnos de un juego de mesa.
Cada nodo contendrá:
•	Nombre del jugador. 
•	Puntuación actual. 
El programa deberá:
•	Insertar jugadores. 
•	Mostrar todos los jugadores. 
•	Avanzar al siguiente jugador. 
•	Retroceder al jugador anterior. 
•	Eliminar jugadores que abandonen la partida. 
•	Mostrar quién tiene la mayor puntuación. 
Restricción: No se permite utilizar arrays ni colecciones Java.
*/

package ejercicio3;

public class MainJ {

	public class Main {
	    public static void main(String[] args) {
	        ListaJugadores partida = new ListaJugadores();

	        partida.insertarJugador("Carlos", 15);
	        partida.insertarJugador("Lucía", 22);
	        partida.insertarJugador("Miguel", 18);

	        partida.mostrarJugadores();
	        partida.siguienteJugador();
	        partida.jugadorAnterior();
	        partida.mostrarMayorPuntuacion();
	        partida.eliminarJugador("Miguel");
	        partida.mostrarJugadores();
	    }
	}
}
/*Sustentación técnica
Circularidad: el último jugador enlaza con el primero, simulando turnos infinitos.

Doble enlace: permite avanzar o retroceder sin reiniciar la lista.

Ventaja: no requiere arrays ni colecciones, cumpliendo la restricción del enunciado.

Complejidad: inserción y eliminación son O(1) si se conoce el nodo, y O(n) si se busca por nombre.

Aplicación práctica: ideal para juegos por turnos, simuladores o sistemas de rotación.*/
