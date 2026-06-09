package ejercicios;

import java.util.Scanner;

public class Ejercicio7VentasHastaIntroducir0 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  
		        Scanner sc = new Scanner(System.in);

		        double total = 0;
		        int mayores100 = 0;
		        double venta;

		        do {
		            System.out.print("Importe (0 para terminar): ");
		            venta = sc.nextDouble();

		            if (venta > 0) {
		                total += venta;
		                if (venta > 100) mayores100++;
		            }

		        } while (venta != 0);

		        System.out.println("Total recaudado: " + total);
		        System.out.println("Ventas > 100€: " + mayores100);
		        
		        sc.close();
		}