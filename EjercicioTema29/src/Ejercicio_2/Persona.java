package Ejercicio_2;

import java.util.Scanner;

public class Persona {
    protected String nombre;
    protected int edad;

    public void cargarDatos() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el nombre: ");
        nombre = sc.nextLine();
        System.out.print("Ingrese la edad: ");
        edad = sc.nextInt();
        sc.nextLine(); // limpiar buffer
    }

    public void imprimirDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
    }
}

