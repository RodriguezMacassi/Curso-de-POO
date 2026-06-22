package Ejercicio3_2;
 
import java.awt.Color;

public class Recorrido {

    private boolean salida = false;

    public boolean tieneSalida(Celda[][] l, int fil, int col) {
        if (fil >= 0 && fil < 10 && col >= 0 && col < 10 && !salida) {
            String tipo = l[fil][col].getTipo();

            if ("s".equals(tipo)) { // comparación segura
                salida = true;
            } else if ("0".equals(tipo)) { // pasillo libre
                l[fil][col].setTipo("9");
                l[fil][col].setForeground(Color.red);

                // llamadas recursivas en las 4 direcciones
                tieneSalida(l, fil, col + 1); // derecha
                tieneSalida(l, fil + 1, col); // abajo
                tieneSalida(l, fil - 1, col); // arriba
                tieneSalida(l, fil, col - 1); // izquierda
            }
        }
        return salida;
    }
}


