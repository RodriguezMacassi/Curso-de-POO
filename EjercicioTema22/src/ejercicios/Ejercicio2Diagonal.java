package ejercicios;
import java.util.Scanner;

public class Ejercicio2Diagonal {

		public class DiagonalPrincipal {
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        int[][] matriz = new int[4][4];

		        // Cargar la matriz
		        System.out.println("Carga de la matriz 4x4:");
		        for (int i = 0; i < 4; i++) {
		            for (int j = 0; j < 4; j++) {
		                System.out.print("Ingrese valor para [" + i + "][" + j + "]: ");
		                matriz[i][j] = sc.nextInt();
		            }
		        }

		        // Imprimir diagonal principal
		        System.out.println("\nDiagonal principal:");
		        for (int i = 0; i < 4; i++) {
		            for (int j = 0; j < 4; j++) {
		                if (i == j) {
		                    System.out.print(matriz[i][j] + " ");
		                } else {
		                    System.out.print("- ");
		                }
		            }
		            System.out.println();
		        }

		        sc.close();
		  
		    }
		    
		}
}