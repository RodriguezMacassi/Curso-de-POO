package ejercicios;

import java.util.Scanner;

public class Ejercicio13CiudadesconTemperaturamayorA50 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   
		        Scanner sc = new Scanner(System.in);

		        String[] ciudades = new String[5];
		        double[] temp = new double[5];

		        for (int i = 0; i < 5; i++) {
		            System.out.print("Ciudad " + (i+1) + ": ");
		            ciudades[i] = sc.next();

		            System.out.print("Temperatura: ");
		            temp[i] = sc.nextDouble();
		        }

		        System.out.println("Ciudades > 25°:");
		        for (int i = 0; i < 5; i++)
		            if (temp[i] > 25)
		                System.out.println(ciudades[i]);
		        
		        sc.close();
		    }
		}