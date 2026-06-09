//Tema 13. Cadenas de caracteres
//8. Solicita el nombre completo y la edad de dos personas. 
//Muestra el nombre de la persona de mayor edad y,
//si tienen la misma edad, muestra ambos nombres.
package ejercicios;

import java.util.Scanner;

public class Tema13 {

	public static void main(String[] args) {
		
		try (Scanner sc = new Scanner(System.in)) {
			   
			            String nombre1, nombre2;
			            int edad1, edad2;

			            System.out.print("Introduce el nombre completo de la primera persona: ");
			            nombre1 = sc.nextLine();
			            System.out.print("Introduce su edad: ");
			            edad1 = sc.nextInt();
			            sc.nextLine(); // limpiar el salto de línea

			            System.out.print("Introduce el nombre completo de la segunda persona: ");
			            nombre2 = sc.nextLine();
			            System.out.print("Introduce su edad : ");
			            edad2 = sc.nextInt();

			            System.out.println("\nResultado:");
			            if (edad1 > edad2) {
			                System.out.println("La persona de mayor edad es: " + nombre1);
			            } else if (edad2 > edad1) {
			                System.out.println("La persona de mayor edad es: " + nombre2);
			            } else {
			                System.out.println("Ambas personas tienen la misma edad: " + edad1 + " años");
			                System.out.println("Nombres: " + nombre1 + " y " + nombre2);
			                
			                sc.close();
			            }
			        }
			    }
			}

 
 
       
