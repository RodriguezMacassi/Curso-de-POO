package Ejercicio3_3;

import java.awt.Color;

public class Recorrido {

    private boolean salida = false;

    public boolean tieneSalida(Celda[][] l, int fil, int col) {
        if (fil >= 0 && fil < 10 && col >= 0 && col < 10 && !salida) {
            String tipo = l[fil][col].getTipo();

            if ("s".equals(tipo)) {
                salida = true;
            } else if ("0".equals(tipo)) {
                l[fil][col].setTipo("9");
                l[fil][col].setForeground(Color.red);

                // 🔹 Retardo visual para ver el Recorrido paso a paso
                try {
                    Thread.sleep(100); // 100 milisegundos
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                // 🔹 Llamadas recursivas en las 4 direcciones
                tieneSalida(l, fil, col + 1); // derecha
                tieneSalida(l, fil + 1, col); // abajo
                tieneSalida(l, fil - 1, col); // arriba
                tieneSalida(l, fil, col - 1); // izquierda
            }
        }
        return salida;
    }
}
