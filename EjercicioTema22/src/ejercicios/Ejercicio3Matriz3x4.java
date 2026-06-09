package ejercicios;
import java.util.Scanner;
public class Ejercicio3Matriz3x4 {

		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        int[][] matriz = new int[3][4];

		        // Cargar la matriz
		        System.out.println("Carga de la matriz 3x4:");
		        for (int i = 0; i < 3; i++) {
		            for (int j = 0; j < 4; j++) {
		                System.out.print("Ingrese valor para [" + i + "][" + j + "]: ");
		                matriz[i][j] = sc.nextInt();
		            }
		        }

		        // Imprimir primera fila
		        System.out.println("\nPrimera fila:");
		        for (int j = 0; j < 4; j++) {
		            System.out.print(matriz[0][j] + " ");
		        }

		        // Imprimir última fila
		        System.out.println("\n\nÚltima fila:");
		        for (int j = 0; j < 4; j++) {
		            System.out.print(matriz[2][j] + " ");
		        }

		        // Imprimir primera columna
		        System.out.println("\n\nPrimera columna:");
		        for (int i = 0; i < 3; i++) {
		            System.out.println(matriz[i][0]);
		        }

		        sc.close();
		    }
		}
