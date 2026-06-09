 package EjerciciosTema29;

public class Empleado extends Persona {
    private double sueldo;

    // Método para cargar el sueldo
    public void cargarSueldo() {
        System.out.print("Ingrese el sueldo: ");
        sueldo = new java.util.Scanner(System.in).nextDouble();
    }

    // Método para imprimir el sueldo
    public void imprimirSueldo() {
        System.out.println("Sueldo: $" + sueldo);
    }
}
