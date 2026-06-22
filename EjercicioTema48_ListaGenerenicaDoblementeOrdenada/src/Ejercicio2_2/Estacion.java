package Ejercicio2_2;

public class Estacion {
	private String nombre;
    private int viajerosDiarios;

    public Estacion(String nombre, int viajerosDiarios) {
        this.nombre = nombre;
        this.viajerosDiarios = viajerosDiarios;
    }

    public String getNombre() {
        return nombre;
    }

    public int getViajerosDiarios() {
        return viajerosDiarios;
    }

    @Override
    public String toString() {
        return nombre + " (" + viajerosDiarios + " viajeros)";
    }
}
