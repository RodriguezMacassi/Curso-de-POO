package ejercicios;

import java.util.Scanner;

public class Ejercicio16AlumnosyNotas {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
		        Scanner sc = new Scanner(System.in);

		        String[] nombres = new String[5];
		        double[] notas = new double[5];

		        for (int i = 0; i < 5; i++) {
		            System.out.print("Alumno " + (i+1) + ": ");
		            nombres[i] = sc.next();

		            System.out.print("Nota: ");
		            notas[i] = sc.nextDouble();
		        }

		        for (int i = 0; i < 4; i++) {
		            for (int j = 0; j < 4 - i; j++) {
		                if (notas[j] < notas[j+1]) {
		                    double auxN = notas[j];
		                    notas[j] = notas[j+1];
		                    notas[j+1] = auxN;

		                    String auxS = nombres[j];
		                    nombres[j] = nombres[j+1];
		                    nombres[j+1] = auxS;
		                }
		            }
		        }

		        System.out.println("Clasificación:");
		        for (int i = 0; i < 5; i++)
		            System.out.println(nombres[i] + " - " + notas[i]);
		        
		        sc.close();
		    }
		}