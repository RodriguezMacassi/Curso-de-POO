package ejercicios;

import java.util.Scanner;

public class tema19PreciosProductos {
	 
	    public static void main(String[] args) {
	    	 Scanner sc = new Scanner(System.in);
	      
	        double[] precios = new double[15];

	        for (int i = 0; i < 15; i++) {
	            System.out.print("Precio " + (i+1) + ": ");
	            precios[i] = sc.nextDouble();
	        }

	        double max = precios[0], min = precios[0];
	        int posMax = 0, posMin = 0;

	        for (int i = 1; i < 15; i++) {
	            if (precios[i] > max) { max = precios[i]; posMax = i; }
	            if (precios[i] < min) { min = precios[i]; posMin = i; }
	        }

	        System.out.println("Máximo: " + max + " en posición " + posMax);
	        System.out.println("Mínimo: " + min + " en posición " + posMin);
	        System.out.println("Diferencia: " + (max - min));
	        
	        sc.close();
	    }
	}
