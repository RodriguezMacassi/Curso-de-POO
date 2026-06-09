package ejercicios;
import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
		        Scanner scanner = new Scanner(System.in);
		        
		        // Solicitar el ingreso de la primera persona
		        System.out.print("Ingrese el nombre de la primera persona: ");
		        String nombre1 = scanner.nextLine();
		        
		        System.out.print("Ingrese la edad de " + nombre1 + ": ");
		        int edad1 = scanner.nextInt();
		        scanner.nextLine();  // Limpiar el buffer
		        
		        // Solicitar el ingreso de la segunda persona
		        System.out.print("Ingrese el nombre de la segunda persona: ");
		        String nombre2 = scanner.nextLine();
		        
		        System.out.print("Ingrese la edad de " + nombre2 + ": ");
		        int edad2 = scanner.nextInt();
		        
		        // Determinar quién es mayor
		        if (edad1 > edad2) {
		            System.out.println("La persona con mayor edad es: " + nombre1);
		        } else if (edad2 > edad1) {
		            System.out.println("La persona con mayor edad es: " + nombre2);
		        } else {
		            System.out.println("Ambas personas tienen la misma edad.");
		        }
		        
		        scanner.close();
		    }
		}
		/*Explicación:
		Entrada de Datos: Usa Scanner para leer el nombre y la edad de dos personas.
		Comparación de Edades: Compara las edades para determinar quién es mayor.
		Salida: Muestra el nombre de la persona con mayor edad o indica si tienen la misma edad.
		 */

		 