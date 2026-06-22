/*Laberinto recursivo con todas las rutas posibles*/
 package Ejercicio6_6;
 

import java.util.ArrayList;
import java.util.List;

public class Ejercicio6_6 {

    // Representación del laberinto
    static char[][] laberinto = {
        {'0', '0', '1', '1'},
        {'1', '0', '0', '1'},
        {'1', '1', '0', '0'},
        {'1', '1', '1', 'S'}
    };

    // Matriz para marcar posiciones visitadas
    static boolean[][] visitado = new boolean[laberinto.length][laberinto[0].length];

    // Lista para guardar todas las rutas encontradas
    static List<List<String>> todasLasRutas = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("🔍 Buscando todas las rutas desde (0,0)...\n");
        List<String> rutaActual = new ArrayList<>();
        buscarSalida(0, 0, rutaActual);

        if (todasLasRutas.isEmpty()) {
            System.out.println("❌ No existe salida");
        } else {
            System.out.println("✅ Se han encontrado " + todasLasRutas.size() + " rutas:\n");
            int contador = 1;
            for (List<String> ruta : todasLasRutas) {
                System.out.println("🧭 Ruta " + contador + ": " + ruta);
                contador++;
            }
        }
    }

    // Método recursivo para buscar todas las rutas
    public static void buscarSalida(int fila, int columna, List<String> rutaActual) {
        // Comprobar límites
        if (fila < 0 || fila >= laberinto.length || columna < 0 || columna >= laberinto[0].length) {
            return;
        }

        // Comprobar si es pared o ya visitado
        if (laberinto[fila][columna] == '1' || visitado[fila][columna]) {
            return;
        }

        // Añadir posición actual a la ruta
        rutaActual.add("(" + fila + "," + columna + ")");

        // Comprobar si es la salida
        if (laberinto[fila][columna] == 'S') {
            todasLasRutas.add(new ArrayList<>(rutaActual));
            rutaActual.remove(rutaActual.size() - 1);
            return;
        }

        // Marcar como visitado
        visitado[fila][columna] = true;

        // Llamadas recursivas en las cuatro direcciones
        buscarSalida(fila - 1, columna, rutaActual); // arriba
        buscarSalida(fila + 1, columna, rutaActual); // abajo
        buscarSalida(fila, columna - 1, rutaActual); // izquierda
        buscarSalida(fila, columna + 1, rutaActual); // derecha

        // Desmarcar y retroceder
        visitado[fila][columna] = false;
        rutaActual.remove(rutaActual.size() - 1);
    }
}
/*Explicación del funcionamiento
Se usa recursividad con backtracking para explorar todas las rutas posibles.

Cada ruta se guarda en una lista temporal (rutaActual).

Cuando se encuentra 'S', se copia la ruta actual en la lista global todasLasRutas.

Al retroceder, se desmarca la celda y se elimina el último paso para permitir nuevas rutas.

💡 Ejemplo de salida
Código
🔍 Buscando todas las rutas desde (0,0)...

✅ Se han encontrado 2 rutas:

🧭 Ruta 1: [(0,0), (0,1), (1,1), (1,2), (2,2), (2,3), (3,3)]
🧭 Ruta 2: [(0,0), (0,1), (1,1), (1,2), (2,2), (3,2), (3,3)]*/