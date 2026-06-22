/* 6_4: visualización del recorrido
 */
package Ejercicio6_4;

public class Ejercicio6_4 {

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
        System.out.println("🔍 Buscando salida desde (0,0)...\n");
        boolean salida = buscarSalida(0, 0);
        if (salida) {
            System.out.println("\n✅ Existe una salida\n");
        } else {
            System.out.println("\n❌ No existe salida\n");
        }

        // Mostrar el laberinto con el camino marcado
        mostrarLaberinto();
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
            visitado[fila][columna] = true;
            return true;
        }

        // Marcar como visitado
        visitado[fila][columna] = true;

        // Marcar el camino recorrido con '*'
        laberinto[fila][columna] = '*';

        // Llamadas recursivas en las cuatro direcciones
        if (buscarSalida(fila - 1, columna) || // arriba
            buscarSalida(fila + 1, columna) || // abajo
            buscarSalida(fila, columna - 1) || // izquierda
            buscarSalida(fila, columna + 1)) { // derecha
            return true;
        }

        // Si no hay salida desde esta posición, desmarcar el camino
        laberinto[fila][columna] = '0';
        return false;
    }

    // Método para mostrar el laberinto con el camino marcado
    public static void mostrarLaberinto() {
        System.out.println("🧭 Laberinto final:");
        for (int i = 0; i < laberinto.length; i++) {
            for (int j = 0; j < laberinto[i].length; j++) {
                System.out.print(laberinto[i][j] + " ");
            }
            System.out.println();
        }
    }

	/*Explicación del funcionamiento
	Se usa recursividad para explorar el laberinto en las cuatro direcciones.
	
	Cada celda visitada se marca con * para visualizar el recorrido.
	
	Si una ruta no lleva a la salida, se desmarca (retroceso).
	
	Al final, se imprime el laberinto mostrando el camino correcto hasta 'S'.
	
	💡 Ejemplo de salida
	Código
	🔍 Buscando salida desde (0,0)...
	
	✅ Existe una salida
	
	🧭 Laberinto final:
	* * 1 1 
	1 * * 1 
	1 1 * * 
	1 1 1 S */
}
