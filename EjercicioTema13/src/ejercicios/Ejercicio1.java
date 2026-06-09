package ejercicios;

import java.util.Scanner;

public class Ejercicio1 {
 
 
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Solicitar el ingreso de los apellidos
        System.out.print("Ingrese el primer apellido: ");
        String apellido1 = scanner.nextLine();
        
        System.out.print("Ingrese el segundo apellido: ");
        String apellido2 = scanner.nextLine();
        
        // Comparar los apellidos
        if (apellido1.equalsIgnoreCase(apellido2)) {
            System.out.println("Los apellidos son iguales.");
        } else {
            System.out.println("Los apellidos son distintos.");
        }
        
        scanner.close();
    }
}