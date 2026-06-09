//Tema 11. Bucle for
//6. Solicita 10 números enteros y muestra cuántos son múltiplos de 3,
//cuántos son múltiplos de 5 y cuántos lo son de ambos.
package ejercicios;

import java.util.Scanner;

public class Tema11 {

	public static void main(String[] args) {
		
		try (Scanner sc = new Scanner(System.in)) {
			  
	                        int numero;
	                        int multiplos3 = 0;
	                        int multiplos5 = 0;
	                        int multiplosAmbos = 0;

	                        System.out.println("Introduce 10 números enteros:");

	                        for (int i = 1; i <= 10; i++) {
	                            System.out.print("Número " + i + ": ");
	                            numero = sc.nextInt();

	                            boolean esMultiplo3 = (numero % 3 == 0);
	                            boolean esMultiplo5 = (numero % 5 == 0);

	                            if (esMultiplo3 && esMultiplo5) {
	                                multiplosAmbos++;
	                            } 
	                            else if (esMultiplo3)
	                            {
	                                multiplos3++;
	                            } 
	                            else if (esMultiplo5) 
	                            {
	                             multiplos5++;
	                            }
	                        }

	                        System.out.println("\nResultados:");
	                        System.out.println("Cuando son Múltiplos de 3: " + multiplos3);
	                        System.out.println("Cuando son Múltiplos de 5: " + multiplos5);
	                        System.out.println("Cuando son Múltiplos de ambos (3 y 5): " + multiplosAmbos);
	                        
	                        sc.close();
	                    }
	   
	        }
	 
	}


