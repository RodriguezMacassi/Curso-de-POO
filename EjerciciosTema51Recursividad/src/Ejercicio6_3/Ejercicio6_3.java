 /*6_3: almacenamiento del camino
 */
package Ejercicio6_3;

import java.util.ArrayList;
import java.util.List;

public class Ejercicio6_3 {

    // Representación del laberinto
    static char[][] laberinto = {
        {'0', '0', '1', '1'},
        {'1', '0', '0', '1'},
        {'1', '1', '0', '0'},
        {'1', '1', '1', 'S'}
    };

    // Matriz para marcar posiciones visitadas
    static boolean[][] visitado = new boolean[laberinto.length][laberinto[0].length];

    // Lista para guardar el camino recorrido
    static List<String> camino = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("🔍 Buscando salida desde (0,0)...\n");
        boolean salida = buscarSalida(0, 0);
        if (salida) {
            System.out.println("\n✅ Existe una salida");
            System.out.println("🧭 Camino recorrido:");
            for (String paso : camino) {
                System.out.println("  " + paso);
            }
        } else {
            System.out.println("\n❌ No existe salida");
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

        // Añadir posición al camino
        camino.add("(" + fila + "," + columna + ")");

        // Comprobar si es la salida
        if (laberinto[fila][columna] == 'S') {
            System.out.println("🎯 ¡Salida encontrada en (" + fila + "," + columna + ")!");
            return true;
        }

        // Marcar como visitado
        visitado[fila][columna] = true;

        // Llamadas recursivas en las cuatro direcciones
        if (buscarSalida(fila - 1, columna) || // arriba
            buscarSalida(fila + 1, columna) || // abajo
            buscarSalida(fila, columna - 1) || // izquierda
            buscarSalida(fila, columna + 1)) { // derecha
            return true;
        }

        // Si no hay salida desde esta posición, eliminar del camino (retroceso)
        camino.remove(camino.size() - 1);
        return false;
    }
}
/*Explicación del funcionamiento
Se usa recursividad para explorar el laberinto en las cuatro direcciones.

Cada posición visitada se guarda en la lista camino.

Si una ruta no lleva a la salida, se elimina el último paso (retroceso).

Al encontrar 'S', se muestra el recorrido completo hasta la salida.

💡 Ejemplo de salida
Código
🔍 Buscando salida desde (0,0)...

🎯 ¡Salida encontrada en (3,3)!

✅ Existe una salida
🧭 Camino recorrido:
  (0,0)
  (0,1)
  (1,1)
  (1,2)
  (2,2)
  (2,3)
  (3,3)
Este Ejercicio6_3 es una versión más avanzada del laberinto recursivo, ideal para visualizar cómo la recursión construye y retrocede en el camino hasta encontrar la solución.*/