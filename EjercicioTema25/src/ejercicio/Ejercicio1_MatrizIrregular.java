package ejercicio;
import java.util.Scanner;

public class Ejercicio1_MatrizIrregular {
 
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Ingrese la cantidad de filas: ");
		        int filas = sc.nextInt();

		        // Crear matriz irregular
		        int[][] matriz = new int[filas][];

		        // Cargar la matriz
		        for (int i = 0; i < filas; i++) {
		            System.out.print("Ingrese la cantidad de columnas para la fila " + i + ": ");
		            int columnas = sc.nextInt();

		            matriz[i] = new int[columnas];  // Se crea cada fila con tamaño distinto

		            System.out.println("Cargando fila " + i + ":");
		            for (int j = 0; j < columnas; j++) {
		                System.out.print("Valor [" + i + "][" + j + "]: ");
		                matriz[i][j] = sc.nextInt();
		            }
		        }

		        // Imprimir matriz completa
		        System.out.println("\n--- Matriz Irregular ---");
		        for (int i = 0; i < matriz.length; i++) {
		            for (int j = 0; j < matriz[i].length; j++) {
		                System.out.print(matriz[i][j] + " ");
		            }
		            System.out.println();
		        }

		        sc.close();
		    }
		}