package ejercicios;

public class Cliente2 {
    private String nombre;
    private double monto;

    // Constructor
    public Cliente2(String nombre) {
        this.nombre = nombre;
        this.monto = 0;
    }

    // Método para depositar dinero
    public void depositar(double cantidad) {
        monto += cantidad;
    }

    // Método para extraer dinero
    public void extraer(double cantidad) {
        if (cantidad <= monto) {
            monto -= cantidad;
        } else {
            System.out.println("Fondos insuficientes para " + nombre);
        }
    }

    // Método para retornar el monto actual
    public double retornarMonto() {
        return monto;
    }

    // Mostrar información del cliente
    public void mostrarInfo() {
        System.out.println(nombre + " tiene depositado: $" + monto);
    }
}
