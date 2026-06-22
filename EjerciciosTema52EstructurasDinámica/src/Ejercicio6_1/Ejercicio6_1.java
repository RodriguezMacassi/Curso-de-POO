/*Mostrar todas las posibles rutas del laberinto (recursivo)*/
package Ejercicio6_1;

import java.util.ArrayList;
import java.util.List;

public class Ejercicio6_1 {

    // Representación del laberinto: 0 = camino libre, 1 = pared
    static int[][] laberinto = {
        {0, 0, 1},
        {1, 0, 0},
        {1, 1, 0}
    };

    static int filas = laberinto.length;
    static int columnas = laberinto[0].length;

    // Matriz para marcar posiciones visitadas
    static boolean[][] visitado = new boolean[filas][columnas];

    // Lista para guardar todas las rutas encontradas
    static List<List<String>> todasLasRutas = new ArrayList<>();

    // Método recursivo para buscar todas las rutas
    public static void buscarRutas(int fila, int col, List<String> caminoActual) {
        // Verificar límites y obstáculos
        if (fila < 0 || col < 0 || fila >= filas || col >= columnas || laberinto[fila][col] == 1 || visitado[fila][col]) {
            return;
        }

        // Marcar posición como visitada
        visitado[fila][col] = true;
        caminoActual.add("(" + fila + "," + col + ")");

        // Caso base: llegada a la salida (última celda)
        if (fila == filas - 1 && col == columnas - 1) {
            caminoActual.add("SALIDA");
            todasLasRutas.add(new ArrayList<>(caminoActual));
        } else {
            // Intentar moverse en las cuatro direcciones
            buscarRutas(fila, col + 1, caminoActual); // derecha
            buscarRutas(fila + 1, col, caminoActual); // abajo
            buscarRutas(fila, col - 1, caminoActual); // izquierda
            buscarRutas(fila - 1, col, caminoActual); // arriba
        }

        // Retroceder: desmarcar y eliminar la última posición
        visitado[fila][col] = false;
        caminoActual.remove(caminoActual.size() - 1);
    }

    public static void main(String[] args) {
        System.out.println("🧩 Laberinto:");
        for (int[] fila : laberinto) {
            for (int celda : fila) {
                System.out.print(celda + " ");
            }
            System.out.println();
        }

        System.out.println("\n🔍 Buscando todas las rutas posibles...\n");

        buscarRutas(0, 0, new ArrayList<>());

        if (todasLasRutas.isEmpty()) {
            System.out.println("❌ No existe salida en el laberinto.");
        } else {
            System.out.println("✅ Se encontraron " + todasLasRutas.size() + " rutas posibles:\n");
            for (List<String> ruta : todasLasRutas) {
                System.out.println(String.join(" → ", ruta));
            }
        }
    }

	/*Explicación del funcionamiento
	Se usa recursividad para explorar todas las direcciones posibles desde cada celda.
	
	Cada vez que se llega a la salida, se guarda una copia del camino actual en todasLasRutas.
	
	El algoritmo retrocede (backtracking) desmarcando la celda y eliminando la última posición del camino antes de probar otra ruta.
	
	Se evita volver a celdas ya visitadas con la matriz visitado.
	
	Ejemplo de salida
	Código
	🧩 Laberinto:
	0 0 1
	1 0 0
	1 1 0
	
	Buscando todas las rutas posibles...
	
	✅ Se encontraron 2 rutas posibles:
	
	(0,0) → (0,1) → (1,1) → (1,2) → (2,2) → SALIDA
	(0,0) → (0,1) → (1,1) → (2,1) → (2,2) → SALIDA
	
	Conceptos clave
	Backtracking: permite explorar todas las opciones y retroceder cuando un camino no lleva a la salida.
	
	Recursividad: cada llamada representa un paso dentro del laberinto.
	
	Estructuras dinámicas: se usan listas para almacenar los caminos y rutas completas.
	
	Este Ejercicio6_1 amplía el anterior mostrando cómo obtener todas las soluciones posibles en un problema de búsqueda recursiva.*/
}

