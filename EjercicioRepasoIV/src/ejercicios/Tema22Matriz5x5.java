package ejercicios;

import java.util.Scanner;

public class Tema22Matriz5x5 {
 
 
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int[][] m = new int[5][5];

	        for (int i = 0; i < 5; i++) {
	            for (int j = 0; j < 5; j++) {
	                System.out.print("Valor ["+i+"]["+j+"]: ");
	                m[i][j] = sc.nextInt();
	            }
	        }

	        // Suma filas
	        for (int i = 0; i < 5; i++) {
	            int suma = 0;
	            for (int j = 0; j < 5; j++) suma += m[i][j];
	            System.out.println("Suma fila " + i + ": " + suma);
	        }

	        // Suma columnas
	        for (int j = 0; j < 5; j++) {
	            int suma = 0;
	            for (int i = 0; i < 5; i++) suma += m[i][j];
	            System.out.println("Suma columna " + j + ": " + suma);
	        }

	        // Diagonales
	        System.out.print("Diagonal principal: ");
	        for (int i = 0; i < 5; i++) System.out.print(m[i][i] + " ");

	        System.out.print("\nDiagonal secundaria: ");
	        for (int i = 0; i < 5; i++) System.out.print(m[i][4-i] + " ");

	        // Mayor elemento
	        int max = m[0][0];
	        for (int[] fila : m)
	            for (int val : fila)
	                if (val > max) max = val;

	        System.out.println("\nMayor elemento: " + max);
	        
	        sc.close();
	    }
	}

