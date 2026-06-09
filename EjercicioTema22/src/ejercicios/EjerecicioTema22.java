package ejercicios;


import java.util.Scanner;

public class EjerecicioTema22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   
		        Scanner sc = new Scanner(System.in);

		        int[][] matriz = new int[2][5];

		        // Cargar la matriz por columnas
		        System.out.println("Carga de la matriz por columnas:");
		        for (int j = 0; j < 5; j++) {
		            for (int i = 0; i < 2; i++) {
		                System.out.print("Ingrese valor para [" + i + "][" + j + "]: ");
		                matriz[i][j] = sc.nextInt();
		            }
		        }

		        // Imprimir la matriz
		        System.out.println("\nMatriz completa:");
		        for (int i = 0; i < 2; i++) {
		            for (int j = 0; j < 5; j++) {
		                System.out.print(matriz[i][j] + " ");
		            }
		            System.out.println();
		        }

		        sc.close();
		    }
		}