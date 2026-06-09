package ejercicios;

import java.util.Scanner;

public class Ejercicio_Socio {
    private String nombre;
    private int antiguedad;

    // Constructor: recibe el Scanner como parámetro
    public Ejercicio_Socio(Scanner sc) {
        System.out.print("Ingrese el nombre del socio: ");
        nombre = sc.nextLine();
        System.out.print("Ingrese la antigüedad en años: ");
        antiguedad = sc.nextInt();
        sc.nextLine(); // limpiar buffer
    }

    public int retornarAntiguedad() {
        return antiguedad;
    }

    public String retornarNombre() {
        return nombre;
    }

    public void mostrarInfo() {
        System.out.println(nombre + " tiene " + antiguedad + " años de antigüedad en el club.");
    }
}
