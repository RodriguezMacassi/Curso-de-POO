 package ejercicios;

import java.util.Scanner;

	public class Ejercicio2 {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int n, contador = 1;
	        double altura, suma = 0;

	        System.out.print("Ingrese cantidad de personas: ");
	        n = sc.nextInt();

	        while (contador <= n) {
	            System.out.print("Ingrese altura de la persona " + contador + ": ");
	            altura = sc.nextDouble();
	            suma += altura;
	            contador++;
	        }

	        double promedio = suma / n;
	        System.out.println("Altura promedio: " + promedio);
	    }
	}
