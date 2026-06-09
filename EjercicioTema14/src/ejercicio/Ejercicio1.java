package ejercicio;

import java.util.Scanner;
 
class Persona {
    private String nombre;
    private int edad;

    public void inicializar() {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Ingrese nombre: ");
        nombre = teclado.nextLine();
        System.out.print("Ingrese edad: ");
        edad = teclado.nextInt();
        teclado.close();
    }

    public void imprimir() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
    }

    public void esMayorEdad() {
        if (edad >= 18) {
            System.out.println(nombre + " es mayor de edad.");
        } else {
            System.out.println(nombre + " no es mayor de edad.");
        }
    }
}

public class Ejercicio1 {
    public static void main(String[] args) {
        Persona persona1 = new Persona();
        persona1.inicializar();
        persona1.imprimir();
        persona1.esMayorEdad();
    }
}

