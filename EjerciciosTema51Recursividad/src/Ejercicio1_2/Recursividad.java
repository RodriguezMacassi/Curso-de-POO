package Ejercicio1_2;

public class Recursividad {

    public void destaparCeros(Celda[][] tablero, int fila, int col) {
        if (fila < 0 || fila >= 10 || col < 0 || col >= 10)
            return;

        Celda celda = tablero[fila][col];
        if (celda.isDestapada())
            return;

        celda.destapar();

        if (celda.getValor() == 0) {
            for (int i = -1; i <= 1; i++) {
                for (int j = -1; j <= 1; j++) {
                    if (i != 0 || j != 0)
                        destaparCeros(tablero, fila + i, col + j);
                }
            }
        }
    }
}

