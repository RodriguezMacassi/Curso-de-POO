/*Laberinto con recursividad (matriz, camino marcado)*/
package Ejercicio7;

import java.util.Scanner;

public class Ejercicio7 {

    static char[][] lab = {
        {'0','0','1','0','0'},
        {'1','0','1','0','1'},
        {'0','0','0','0','0'},
        {'0','1','1','1','0'},
        {'0','0','0','S','1'}
    };

    public static void main(String[] args) {
        if (buscar(0, 0)) {
            System.out.println("Salida encontrada.\n");
        } else {
            System.out.println("No existe camino.\n");
        }

        mostrar();
    }

    public static boolean buscar(int f, int c) {
        if (f < 0 || f >= lab.length || c < 0 || c >= lab[0].length)
            return false;

        if (lab[f][c] == 'S') return true;
        if (lab[f][c] != '0') return false;

        lab[f][c] = 'X';

        if (buscar(f + 1, c)) return true;
        if (buscar(f - 1, c)) return true;
        if (buscar(f, c + 1)) return true;
        if (buscar(f, c - 1)) return true;

        lab[f][c] = '0';
        return false;
    }

    public static void mostrar() {
        for (char[] fila : lab) {
            for (char x : fila) System.out.print(x + " ");
            System.out.println();
        }
    }
}

