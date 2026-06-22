
/*6. Representa un laberinto mediante una matriz de caracteres:

0 = pasillo 1 = pared S = salida

La persona comienza en la posición (0,0).

Desarrolla un método recursivo que determine si existe un camino hasta la salida.

El algoritmo deberá poder desplazarse:

· Arriba.

· Abajo.

· Izquierda.

· Derecha.

Ejemplo de matriz:

0 0 1 1 1 0 0 1 1 1 0 0 1 1 1 S

Salida esperada: “Existe una salida” o “No existe salida”.*/
package Ejercicio6;

public class Ejercicio6 {

    // Representación del laberinto
    static char[][] laberinto = {
        {'0', '0', '1', '1'},
        {'1', '0', '0', '1'},
        {'1', '1', '0', '0'},
        {'1', '1', '1', 'S'}
    };

    // Matriz para marcar posiciones visitadas
    static boolean[][] visitado = new boolean[laberinto.length][laberinto[0].length];

    public static void main(String[] args) {
        boolean salida = buscarSalida(0, 0);
        if (salida) {
            System.out.println("✅ Existe una salida");
        } else {
            System.out.println("❌ No existe salida");
        }
    }

    // Método recursivo para buscar la salida
    public static boolean buscarSalida(int fila, int columna) {
        // Comprobar límites del laberinto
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

