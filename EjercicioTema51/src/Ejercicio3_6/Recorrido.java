package Ejercicio3_6;
 
public class Recorrido implements Runnable {

    private Celda[][] l;
    private boolean salida = false;

    public Recorrido(Celda[][] l) {
        this.l = l;
    }

    @Override
    public void run() {
        tieneSalida(0, 0);
    }

    public boolean tieneSalida(int fil, int col) {
        if (fil >= 0 && fil < 10 && col >= 0 && col < 10 && !salida) {
            String tipo = l[fil][col].getTipo();

            if ("s".equals(tipo)) {
                salida = true;
            } else if ("0".equals(tipo)) {
                l[fil][col].setTipo("9");

                try {
                    Thread.sleep(100); // retardo visual
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                tieneSalida(fil, col + 1); // derecha
                tieneSalida(fil + 1, col); // abajo
                tieneSalida(fil - 1, col); // arriba
                tieneSalida(fil, col - 1); // izquierda

                if (!salida) {
                    l[fil][col].setTipo("v"); // deja rastro
                }
            }
        }
        return salida;
    }

    public boolean haySalida() {
        return salida;
    }
}
