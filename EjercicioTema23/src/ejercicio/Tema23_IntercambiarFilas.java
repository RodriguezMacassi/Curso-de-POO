package ejercicio;
import java.util.Scanner;

public class Tema23_IntercambiarFilas {

	 
 
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Ingrese cantidad de filas (n): ");
	        int n = sc.nextInt();
	        System.out.print("Ingrese cantidad de columnas (m): ");
	        int m = sc.nextInt();

	        int[][] matriz = new int[n][m];

	        // Cargar matriz
	        System.out.println("\nCarga de la matriz:");
	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j < m; j++) {
	                System.out.print("Valor [" + i + "][" + j + "]: ");
	                matriz[i][j] = sc.nextInt();
	            }
	        }

	        // Intercambiar fila 0 con fila 1
	        if (n >= 2) {
	            for (int j = 0; j < m; j++) {
	                int aux = matriz[0][j];
	                matriz[0][j] = matriz[1][j];
	                matriz[1][j] = aux;
	            }
	        }

	        // Imprimir matriz resultante
	        System.out.println("\nMatriz luego de intercambiar la primera fila con la segunda:");
	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j < m; j++) {
	                System.out.print(matriz[i][j] + " ");
	            }
	            System.out.println();
	        }

	        sc.close();
	    }
	}