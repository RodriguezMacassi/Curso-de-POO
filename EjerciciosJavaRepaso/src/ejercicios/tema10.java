
//Tema 10. Bucle while

//5. Pide un número positivo y muestra todos los números impares desde 1 hasta ese número. 
//Al final, indica cuántos impares se han mostrado.

package ejercicios;

import java.util.Scanner;

public class tema10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  try (Scanner sc = new Scanner(System.in)) {
			  
			  System.out.print("Introduce un número Positivo: ");
	            int numero = sc.nextInt();
	            
	         // Validar que el número sea positivo
	            while (numero <= 0) {
	                System.out.print("El número debe ser positivo. Inténtalo de nuevo: ");
	                numero = sc.nextInt();
	            }

	            int contador = 0;
	            int i = 1;

	            System.out.println("Números impares desde 1 hasta " + numero + ":");

	            while (i <= numero) {
	                if (i % 2 != 0) {
	                    System.out.println(i);
	                    contador++;
	                }
	                
	                i++;
	            }

	            System.out.println("Total de números impares mostrados: " + contador);
	            
	            sc.close();
	        }
			  
			  
			 
		  }

             
    }

