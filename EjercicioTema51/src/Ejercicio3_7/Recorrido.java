package Ejercicio3_7;

public class Recorrido {

    public boolean puedeMover(Celda[][] l, int fil, int col) {
        if (fil < 0 || fil >= 10 || col < 0 || col >= 10)
            return false; // fuera del Laberinto
        String tipo = l[fil][col].getTipo();
        return !"1".equals(tipo); // puede moverse si no es pared
    }
}
