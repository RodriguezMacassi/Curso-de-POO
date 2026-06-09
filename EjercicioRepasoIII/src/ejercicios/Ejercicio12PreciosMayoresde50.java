package ejercicios;

import java.util.Scanner;

public class Ejercicio12PreciosMayoresde50 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		        Scanner sc = new Scanner(System.in);

		        System.out.print("¿Cuántos precios?: ");
		        int n = sc.nextInt();

		        double[] precios = new double[n];
		        int cont = 0;

		        for (int i = 0; i < n; i++) {
		            System.out.print("Precio " + (i+1) + ": ");
		            precios[i] = sc.nextDouble();
		            if (precios[i] > 50) cont++;
		        }

		        System.out.println("Precios > 50: " + cont);
		        
		        sc.close();
		    }
		}
