package Ejercicio3_5;

public class Recorrido {

    private boolean salida = false;

    public boolean tieneSalida(Celda[][] l, int fil, int col) {
        if (fil >= 0 && fil < 10 && col >= 0 && col < 10 && !salida) {
            String tipo = l[fil][col].getTipo();

            if ("s".equals(tipo)) {
                salida = true;
            } else if ("0".equals(tipo)) {
                l[fil][col].setTipo("9"); // marca posición actual

                // 🔹 Retardo visual
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                // 🔹 Llamadas recursivas
                tieneSalida(l, fil, col + 1); // derecha
                tieneSalida(l, fil + 1, col); // abajo
                tieneSalida(l, fil - 1, col); // arriba
                tieneSalida(l, fil, col - 1); // izquierda

                // 🔹 Si no encontró salida, deja rastro
                if (!salida) {
                    l[fil][col].setTipo("v");
                }
            }
        }
        return salida;
    }
}
