//Tema 9. Operadores lógicos
//4. Solicita un número entero y muestra si está comprendido entre 10 y 50 y, además, si es par.
package ejercicios;

import java.util.Scanner;

public class Tema9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		  try (Scanner sc = new Scanner(System.in)) {
	             
	            System.out.print("Introduce un número entero: ");
	            int numero = sc.nextInt();

	            // Verificar si está entre 10 y 50
	            if (numero >= 10 && numero <= 50) {
	                System.out.println("El número está comprendido entre 10 y 50.");
	            } else {
	                System.out.println("El número NO está comprendido entre 10 y 50.");
	            }

	            // Verificar si es par
	            if (numero % 2 == 0) {
	                System.out.println("El número es par.");
	            } else {
	                System.out.println("El número es impar.");
	                
	                sc.close();
	            }
	        }
	    }
	}
