
/*Problema 3:
Desarrollar un programa que permita recorrer un Laberinto e indique si tiene salida o no. 
Para resolver este problema al Laberinto lo representaremos con una matriz de 10 x 10 JLabel. 
El valor:
"0" Representa pasillo

"1" Representa pared

"9" Persona

"s" Salida

A la salida ubicarla en la componente de la fila 9 y columna 9 de la matriz. 
La persona comienza a recorrer el Laberinto en la fila 0 y columna 0. 
Los ceros y unos disponerlos en forma aleatoria (con la función random)*/
package Ejercicio3;
 
import java.util.Random;

public class LaberintoRecursivo {

    static final int FILAS = 10;
    static final int COLUMNAS = 10;
    static String[][] laberinto = new String[FILAS][COLUMNAS];

    // Método para generar el Laberinto aleatorio
    public static void generarLaberinto() {
        Random r = new Random();
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                laberinto[i][j] = r.nextInt(2) == 0 ? "0" : "1"; // pasillo o pared
            }
        }
        laberinto[0][0] = "9"; // posición inicial
        laberinto[FILAS - 1][COLUMNAS - 1] = "s"; // salida
    }

    // Método recursivo para buscar la salida
    public static boolean buscarSalida(int fila, int columna) {
        // Verificar límites del Laberinto
        if (fila < 0 || fila >= FILAS || columna < 0 || columna >= COLUMNAS) {
            return false;
        }

        // Si es una pared o ya visitado, no continuar
        if (laberinto[fila][columna].equals("1") || laberinto[fila][columna].equals("x")) {
            return false;
        }

        // Si es la salida, ¡éxito!
        if (laberinto[fila][columna].equals("s")) {
            return true;
        }

        // Marcar como visitado
        laberinto[fila][columna] = "x";

        // Intentar moverse en las 4 direcciones
        if (buscarSalida(fila + 1, columna) || // abajo
            buscarSalida(fila - 1, columna) || // arriba
            buscarSalida(fila, columna + 1) || // derecha
            buscarSalida(fila, columna - 1)) { // izquierda
            return true;
        }

        return false; // no hay salida desde esta posición
    }

    // Mostrar el Laberinto
    public static void mostrarLaberinto() {
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                System.out.print(laberinto[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        generarLaberinto();
        System.out.println("Laberinto generado:");
        mostrarLaberinto();

        System.out.println("\nBuscando salida...");
        boolean tieneSalida = buscarSalida(0, 0);

        if (tieneSalida) {
            System.out.println("✅ El Laberinto tiene salida.");
        } else {
            System.out.println("❌ El Laberinto no tiene salida.");
        }
    }
}
