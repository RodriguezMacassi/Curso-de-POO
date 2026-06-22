/*6_2: recorrido paso a paso*/
package Ejercicio6_2;


public class Ejercicio6_2 {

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
            System.out.println("\n✅ Existe una salida");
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

        // Mostrar posición actual
        System.out.println("Visitando posición (" + fila + "," + columna + ")");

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
            System.out.println("⬅️ Retrocediendo desde (" + fila + "," + columna + ")");
            return true;
        }

        // Si no hay salida desde esta posición
        return false;
    }
}
/*Explicación del funcionamiento
Se usa recursividad para explorar el laberinto en las cuatro direcciones.

Cada llamada imprime la posición actual y, si no hay salida, retrocede.

Cuando se encuentra 'S', se muestra la coordenada exacta de la salida.

El recorrido completo se imprime en consola, mostrando el proceso paso a paso.

💡 Ejemplo de salida
Código
🔍 Buscando salida desde (0,0)...

Visitando posición (0,0)
Visitando posición (0,1)
Visitando posición (1,1)
Visitando posición (1,2)
Visitando posición (2,2)
Visitando posición (2,3)
Visitando posición (3,3)
🎯 ¡Salida encontrada en (3,3)!

✅ Existe una salida*/
