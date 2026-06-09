package ejercicios;

import java.util.Scanner;


public class Tema21JugadoresGoles {
	 
	class JugadoresGoles {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        String[] nombres = new String[8];
	        int[] goles = new int[8];

	        for (int i = 0; i < 8; i++) {
	            System.out.print("Jugador " + (i+1) + ": ");
	            nombres[i] = sc.next();
	            System.out.print("Goles: ");
	            goles[i] = sc.nextInt();
	        }

	        // Ordenar por goles (burbuja)
	        for (int i = 0; i < 7; i++) {
	            for (int j = 0; j < 7 - i; j++) {
	                if (goles[j] < goles[j+1]) {
	                    int auxG = goles[j];
	                    goles[j] = goles[j+1];
	                    goles[j+1] = auxG;

	                    String auxN = nombres[j];
	                    nombres[j] = nombres[j+1];
	                    nombres[j+1] = auxN;
	                }
	            }
	        }

	        System.out.println("Clasificación final:");
	        for (int i = 0; i < 8; i++) {
	            System.out.println((i+1) + ". " + nombres[i] + " - " + goles[i] + " goles");
	            
	            sc.close();
	        }
	    }
	}
}
	    
	
