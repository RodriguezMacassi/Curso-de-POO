package ejercicios;

import java.util.Scanner;

public class Tema18EmleadosHoras {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	 

		        Scanner sc = new Scanner(System.in);

		        String[] nombres = new String[5];
		        int[] horas = new int[5];

		        for (int i = 0; i < 5; i++) {
		            System.out.print("Nombre empleado " + (i+1) + ": ");
		            nombres[i] = sc.next();
		            System.out.print("Horas trabajadas: ");
		            horas[i] = sc.nextInt();
		        }

		        int maxHoras = horas[0];
		        int posMax = 0;
		        int total = 0;

		        for (int i = 0; i < 5; i++) {
		            total += horas[i];
		            if (horas[i] > maxHoras) {
		                maxHoras = horas[i];
		                posMax = i;
		            }
		        }

		        System.out.println("Empleado con más horas: " + nombres[posMax]);
		        System.out.println("Total horas: " + total);
		        System.out.println("Superan 40 horas:");

		        for (int i = 0; i < 5; i++) {
		            if (horas[i] > 40)
		                System.out.println(nombres[i]);
		            
		            sc.close();
		            
		        }
		    }
		}

