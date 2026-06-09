package ejercicio;
import java.util.Scanner;

public class Tema23_VerticesMatriz {
 

 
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

	        // Imprimir vértices
	        System.out.println("\nVértices de la matriz:");
	        System.out.println("Superior izquierdo: " + matriz[0][0]);
	        System.out.println("Superior derecho: " + matriz[0][m-1]);
	        System.out.println("Inferior izquierdo: " + matriz[n-1][0]);
	        System.out.println("Inferior derecho: " + matriz[n-1][m-1]);

	        sc.close();
	    }
	}