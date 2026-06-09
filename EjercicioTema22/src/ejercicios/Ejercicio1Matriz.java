package ejercicios;
import java.util.Scanner;


public class Ejercicio1Matriz {
 
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        int[][] matriz = new int[3][5];

		        // Cargar la matriz
		        System.out.println("Carga de la matriz:");
		        for (int i = 0; i < 3; i++) {
		            for (int j = 0; j < 5; j++) {
		                System.out.print("Ingrese valor para [" + i + "][" + j + "]: ");
		                matriz[i][j] = sc.nextInt();
		            }
		        }

		        // Imprimir la matriz
		        System.out.println("\nMatriz ingresada:");
		        for (int i = 0; i < 3; i++) {
		            for (int j = 0; j < 5; j++) {
		                System.out.print(matriz[i][j] + "\t");
		            }
		            System.out.println();
		        }

		        sc.close();
		    }
		}