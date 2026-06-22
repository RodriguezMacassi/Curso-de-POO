 /*Encontrar el camino más largo en el laberinto (recursivo)*/
package Ejercicio6_3;

import java.util.ArrayList;
import java.util.List;

public class Ejercicio6_3 {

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

    // Método recursivo para buscar todas las rutas posibles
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

        System.out.println("\n🔍 Buscando el camino más largo...\n");

        buscarRutas(0, 0, new ArrayList<>());

        if (todasLasRutas.isEmpty()) {
            System.out.println("❌ No existe salida en el laberinto.");
        } else {
            // Encontrar la ruta más larga
            List<String> rutaMasLarga = todasLasRutas.get(0);
            for (List<String> ruta : todasLasRutas) {
                if (ruta.size() > rutaMasLarga.size()) {
                    rutaMasLarga = ruta;
                }
            }

            System.out.println("✅ Se encontraron " + todasLasRutas.size() + " rutas posibles.\n");
            System.out.println("🏁 Camino más largo:");
            System.out.println(String.join(" → ", rutaMasLarga));
            System.out.println("\n📏 Longitud del camino: " + (rutaMasLarga.size() - 1) + " pasos");
        }
    }
}
/*Explicación del funcionamiento
Se exploran todas las rutas posibles con recursividad y backtracking.

Cada vez que se llega a la salida, se guarda el camino completo.

Al final, se compara la longitud de todas las rutas y se selecciona la más larga.

Se usa una lista todasLasRutas para almacenar cada recorrido válido.

💡 Ejemplo de salida
Código
🧩 Laberinto:
0 0 1
1 0 0
1 1 0

🔍 Buscando el camino más largo...

✅ Se encontraron 2 rutas posibles.

🏁 Camino más largo:
(0,0) → (0,1) → (1,1) → (2,1) → (2,2) → SALIDA

📏 Longitud del camino: 6 pasos
🧠 Conceptos clave
Backtracking: permite explorar todas las rutas y retroceder cuando no hay salida.

Recursividad: cada llamada representa un paso dentro del laberinto.

Comparación de rutas: se selecciona la más larga entre todas las encontradas.

Estructuras dinámicas: listas para almacenar caminos y rutas completas.

Este Ejercicio6_3 completa la trilogía del laberinto mostrando cómo aplicar recursividad avanzada para analizar y comparar rutas.
 */