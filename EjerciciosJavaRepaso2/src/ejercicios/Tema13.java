/*
 * 4. Solicitar el ingreso del apellido, nombre y edad de dos personas. 
 * Mostrar el nombre de la persona con mayor edad. 
 * Realizar la carga del apellido y nombre en una variable de tipo String.
 * */
package ejercicios;
import java.util.Scanner;

public class Tema13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
        Scanner sc = new Scanner(System.in);

        // Persona 1
        System.out.print("Ingrese el apellido de la primera persona: ");
        String apellido1 = sc.nextLine();

        System.out.print("Ingrese el nombre de la primera persona: ");
        String nombre1 = sc.nextLine();

        System.out.print("Ingrese la edad de la primera persona: ");
        int edad1 = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        // Persona 2
        System.out.print("Ingrese el apellido de la segunda persona: ");
        String apellido2 = sc.nextLine();

        System.out.print("Ingrese el nombre de la segunda persona: ");
        String nombre2 = sc.nextLine();

        System.out.print("Ingrese la edad de la segunda persona: ");
        int edad2 = sc.nextInt();
        sc.nextLine();

        // Comparación
        if (edad1 > edad2) {
        	
            System.out.println("La persona de mayor edad es: " + nombre1 + " " + apellido1);
        } else if (edad2 > edad1) {
        	
            System.out.println("La persona de mayor edad es: " + nombre2 + " " + apellido2);
        } else {
        	
            System.out.println("Ambas personas tienen la misma edad");
            
            sc.close();
        }
    }
}
