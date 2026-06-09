package ejercicios;

import java.util.Scanner;

public class Ejercicio11VentasdeSeisDias {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  
		        Scanner sc = new Scanner(System.in);

		        double[] v = new double[6];
		        double total = 0;

		        for (int i = 0; i < 6; i++) {
		            System.out.print("Venta día " + (i+1) + ": ");
		            v[i] = sc.nextDouble();
		            total += v[i];
		        }

		        System.out.println("Total: " + total);
		        System.out.println("Promedio: " + (total / 6));
		        
		        sc.close();
		    }
		}