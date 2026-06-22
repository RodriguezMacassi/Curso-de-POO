/*Recorrido recursivo de un laberinto
Enunciado:
Representa un laberinto mediante una matriz de caracteres:

0 → pasillo

1 → pared

S → salida

La persona comienza en la posición (0,0).
Desarrolla un método recursivo que determine si existe un camino hasta la salida.*/
package Ejercicio5_3;

public class Ejercicio5_3 {
 

	    // Matriz que representa el laberinto
	    static char[][] laberinto = {
	        {'0', '1', '0', '0', '0'},
	        {'0', '1', '0', '1', '0'},
	        {'0', '0', '0', '1', '0'},
	        {'1', '1', '0', '0', 'S'}
	    };

	    // Matriz para marcar posiciones visitadas
	    static boolean[][] visitado = new boolean[laberinto.length][laberinto[0].length];

	    public static void main(String[] args) {
	        boolean salidaEncontrada = buscarSalida(0, 0);
	        if (salidaEncontrada) {
	            System.out.println("✅ Se ha encontrado un camino hasta la salida.");
	        } else {
	            System.out.println("❌ No existe un camino hasta la salida.");
	        }
	    }

	    // Método recursivo para buscar la salida
	    public static boolean buscarSalida(int fila, int columna) {
	        // Comprobar límites
	        if (fila < 0 || fila >= laberinto.length || columna < 0 || columna >= laberinto[0].length) {
	            return false;
	        }

	        // Comprobar si es pared o ya visitado
	        if (laberinto[fila][columna] == '1' || visitado[fila][columna]) {
	            return false;
	        }

	        // Comprobar si es la salida
	        if (laberinto[fila][columna] == 'S') {
	            return true;
	        }

	        // Marcar como visitado
	        visitado[fila][columna] = true;

	        // Llamadas recursivas en las cuatro direcciones
	        return buscarSalida(fila - 1, columna) || // arriba
	               buscarSalida(fila + 1, columna) || // abajo
	               buscarSalida(fila, columna - 1) || // izquierda
	               buscarSalida(fila, columna + 1);   // derecha
	    }
	}
/*Explicación del algoritmo
Se usa recursividad para explorar el laberinto en las cuatro direcciones posibles.

Cada llamada recursiva representa un paso hacia una nueva celda.

Se evita volver atrás marcando las posiciones visitadas.

Cuando se encuentra la celda 'S', la función retorna true y se propaga hacia arriba en la pila de llamadas.*/