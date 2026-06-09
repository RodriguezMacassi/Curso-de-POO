package EjerciciosTema29;

import java.util.Scanner;

public class Persona {
    protected String nombre;
    protected int edad;

    // Método para cargar los datos personales
    public void cargarDatos() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el nombre del Empleado : ");
        nombre = sc.nextLine();
        System.out.print("Ingrese la edad del Empleado: ");
        edad = sc.nextInt();
        sc.nextLine(); // limpiar buffer
    }

    // Método para imprimir los datos personales
    public void imprimirDatos() {
        System.out.println("Nombre del Empleado: " + nombre);
        System.out.println("Edad del Empleado: " + edad);
    }
}
