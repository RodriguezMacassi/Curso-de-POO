/*Laberinto con recorrido mostrado (recursivo y con retroceso)
 * 
 * 6. Amplía el clásico problema del laberinto para que el programa no solo determine si existe salida, sino que además muestre el camino recorrido.

Ejemplo de salida: (0,0) → (0,1) → (1,1) → (1,2) → (2,2) → SALIDA

El algoritmo deberá:

· Marcar las posiciones visitadas.

· Retroceder cuando encuentre un camino sin salida.

· Mostrar el recorrido correcto si existe.*/
package Ejercicio6;

import java.util.ArrayList;
import java.util.List;

public class Ejercicio6 {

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

    // Lista para guardar el camino recorrido
    static List<String> camino = new ArrayList<>();

    // Método recursivo para buscar la salida
    public static boolean buscarSalida(int fila, int col) {
        // Verificar límites y obstáculos
        if (fila < 0 || col < 0 || fila >= filas || col >= columnas || laberinto[fila][col] == 1 || visitado[fila][col]) {
            return false;
        }

        // Marcar posición como visitada
        visitado[fila][col] = true;
        camino.add("(" + fila + "," + col + ")");

        // Caso base: llegada a la salida (última celda)
        if (fila == filas - 1 && col == columnas - 1) {
            camino.add("SALIDA");
            return true;
        }

        // Intentar moverse en las cuatro direcciones
        if (buscarSalida(fila, col + 1) || // derecha
            buscarSalida(fila + 1, col) || // abajo
            buscarSalida(fila, col - 1) || // izquierda
            buscarSalida(fila - 1, col)) { // arriba
            return true;
        }

        // Retroceder si no hay salida desde esta posición
        camino.remove(camino.size() - 1);
        return false;
    }

    public static void main(String[] args) {
        System.out.println("🧩 Laberinto:");
        for (int[] fila : laberinto) {
            for (int celda : fila) {
                System.out.print(celda + " ");
            }
            System.out.println();
        }

        System.out.println("\n🔍 Buscando salida...\n");

        if (buscarSalida(0, 0)) {
            System.out.println("✅ Se encontró salida:");
            System.out.println(String.join(" → ", camino));
        } else {
            System.out.println("❌ No existe salida en el laberinto.");
        }
    }
}
/*Explicación del funcionamiento
El laberinto se representa como una matriz de enteros (0 = libre, 1 = pared).

Se usa una matriz visitado para evitar volver a celdas ya exploradas.

El método buscarSalida():

Marca la celda actual como visitada.

Comprueba si es la salida.

Intenta avanzar en las cuatro direcciones posibles.

Si ninguna funciona, retrocede (elimina la última posición del camino).

El caso base ocurre cuando se llega a la celda final.

💡 Ejemplo de salida
Código
🧩 Laberinto:
0 0 1
1 0 0
1 1 0

Buscando salida...

Se encontró salida:
(0,0) → (0,1) → (1,1) → (1,2) → (2,2) → SALIDA

Conceptos clave
Recursividad: cada llamada explora una dirección del laberinto.

Backtracking: el algoritmo retrocede cuando encuentra un camino sin salida.

Estructuras dinámicas: se usa una lista para almacenar el recorrido.

Control de estados: la matriz visitado evita ciclos infinitos.

Este Ejercicio 6 es una excelente introducción al backtracking, 
una técnica fundamental en algoritmos de búsqueda y resolución de problemas complejos*/
