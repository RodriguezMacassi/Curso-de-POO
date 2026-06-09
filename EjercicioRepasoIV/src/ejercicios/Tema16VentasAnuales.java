package ejercicios;
import java.util.Scanner;

public class Tema16VentasAnuales {
 
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);
		        double[] ventas = new double[12];

		        for (int i = 0; i < 12; i++) {
		            System.out.print("Venta mes " + (i+1) + ": ");
		            ventas[i] = sc.nextDouble();
		        }

		        double total = 0;
		        for (double v : ventas) total += v;

		        double promedio = total / 12;

		        System.out.println("Total anual: " + total);
		        System.out.println("Promedio mensual: " + promedio);
		        System.out.println("Meses por encima del promedio:");

		        for (int i = 0; i < 12; i++) {
		            if (ventas[i] > promedio)
		                System.out.println("Mes " + (i+1) + ": " + ventas[i]);
		            
		            sc.close();
		  
		        }
		    }
		}

