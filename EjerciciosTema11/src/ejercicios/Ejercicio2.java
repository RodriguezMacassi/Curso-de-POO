/*  2. Desarrollar un programa que solicite la carga de 10 números e imprima la suma de los últimos 5 valores ingresados.  */
package ejercicios;

import java.util.Scanner;
public class Ejercicio2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	  
		        Scanner sc = new Scanner(System.in);
		        int suma = 0;
		        
		        for (int i = 1; i <= 10; i++) {
		            System.out.print("Ingrese número " + i + ": ");
		            int valor = sc.nextInt();
		            
		            // Si el índice es mayor a 5, sumamos
		            if (i > 5) {
		                suma += valor;
		            }
		        }
		        System.out.println("La suma de los últimos 5 valores es: " + suma);
		        sc.close();
		    }
		}

 