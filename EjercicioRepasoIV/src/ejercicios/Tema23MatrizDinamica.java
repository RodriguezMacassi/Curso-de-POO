package ejercicios;

import java.util.Scanner;


public class Tema23MatrizDinamica {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Filas: ");
	        int f = sc.nextInt();
	        System.out.print("Columnas: ");
	        int c = sc.nextInt();

	        int[][] m = new int[f][c];

	        for (int i = 0; i < f; i++) {
	            for (int j = 0; j < c; j++) {
	                System.out.print("Valor ["+i+"]["+j+"]: ");
	                m[i][j] = sc.nextInt();
	            }
	        }

	        int pares = 0, impares = 0;

	        for (int[] fila : m) {
	            for (int val : fila) {
	                if (val % 2 == 0) pares++;
	                else impares++;
	            }
	        }

	        System.out.println("Pares: " + pares);
	        System.out.println("Impares: " + impares);

	        double mayorSuma = -1;
	        int filaMayor = 0;

	        for (int i = 0; i < f; i++) {
	            double suma = 0;
	            for (int j = 0; j < c; j++) suma += m[i][j];

	            System.out.println("Promedio fila " + i + ": " + (suma / c));

	            if (suma > mayorSuma) {
	                mayorSuma = suma;
	                filaMayor = i;
	            }
	        }

	        System.out.println("Fila con mayor suma: " + filaMayor);
	        
	        sc.close();
 	    }
	}
