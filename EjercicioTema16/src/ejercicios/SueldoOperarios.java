package ejercicios;

import java.util.Scanner;

public class SueldoOperarios {

	 
		    private int[] sueldos; // Vector para almacenar los sueldos

		    // Método para cargar los sueldos
		    public void cargar() {
		        Scanner teclado = new Scanner(System.in);
		        sueldos = new int[5]; // Definimos el tamaño del vector

		        for (int i = 0; i < sueldos.length; i++) {
		            System.out.print("Ingrese el sueldo del operario " + (i + 1) + ": ");
		            sueldos[i] = teclado.nextInt();
		        }
		        teclado.close();
		    }

		    // Método para imprimir los sueldos
		    public void imprimir() {
		        System.out.println("\nListado de sueldos:");
		        for (int i = 0; i < sueldos.length; i++) {
		            System.out.println("Operario " + (i + 1) + ": " + sueldos[i]);
		        }
		    }

	 
		    public static void main(String[] args) {
		        SueldoOperarios empresa = new SueldoOperarios();
		        empresa.cargar();
		        empresa.imprimir();
		    }
	 
	}

 