 package Ejercicio_2;

public class Prueba {
    public static void main(String[] args) {
        System.out.println("=== Datos de la Persona ===");
        Persona persona = new Persona();
        persona.cargarDatos();
        persona.imprimirDatos();

        System.out.println("\n=== Datos del Empleado ===");
        Empleado empleado = new Empleado();
        empleado.cargarDatos();
        empleado.cargarSueldo();
        empleado.imprimirDatos();
        empleado.imprimirSueldo();

        System.out.println("\n--- Calculando aumento de sueldo ---");
        empleado.calcularAumento();
    }
}
