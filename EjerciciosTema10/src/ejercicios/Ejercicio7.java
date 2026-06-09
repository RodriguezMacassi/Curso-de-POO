/*  Desarrollar un programa que permita cargar n números enteros y 
 * luego nos informe cuántos valores fueron pares y cuántos impares.
Emplear el operador % en la condición de la estructura condicional: 
if (valor%2==0) //Si el if da verdadero luego es par.  */
package ejercicios;
import java.util.Scanner;

import java.util.Scanner;

public class Ejercicio7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stubimport java.util.Scanner;

  
        Scanner sc = new Scanner(System.in);
        int n, contador = 1, valor;
        int pares = 0, impares = 0;

        System.out.print("Ingrese cantidad de números: ");
        n = sc.nextInt();

        while (contador <= n) {
            System.out.print("Ingrese número " + contador + ": ");
            valor = sc.nextInt();

            if (valor % 2 == 0)
                pares++;
            else
                impares++;

            contador++;
        }

        System.out.println("Cantidad de pares: " + pares);
        System.out.println("Cantidad de impares: " + impares);


	}

}
