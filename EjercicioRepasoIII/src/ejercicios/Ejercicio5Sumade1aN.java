package ejercicios;

import java.util.Scanner;

public class Ejercicio5Sumade1aN {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		        Scanner sc = new Scanner(System.in);

		        System.out.print("Número positivo: ");
		        int n = sc.nextInt();

		        int suma = 0;
		        for (int i = 1; i <= n; i++)
		            suma += i;

		        System.out.println("Suma total: " + suma);
		        
		        sc.close();
		    }
		}