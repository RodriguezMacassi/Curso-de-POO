package ejercicio;
import java.util.Scanner;

public class Ejercicio25_MatrizIrregularFija {
 
	  
		    private int[][] matriz;

		    public Ejercicio25_MatrizIrregularFija () {
		        matriz = new int[5][];
		        for (int i = 0; i < 5; i++) {
		            matriz[i] = new int[i + 1]; // fila 0 → 1 col, fila 1 → 2 col, etc.
		        }
		    }

		    public void cargar() {
		        Scanner sc = new Scanner(System.in);
		        System.out.println("Cargando matriz irregular (1 a 5 columnas):");

		        for (int i = 0; i < matriz.length; i++) {
		            System.out.println("Fila " + i + ":");
		            for (int j = 0; j < matriz[i].length; j++) {
		                System.out.print("Valor [" + i + "][" + j + "]: ");
		                matriz[i][j] = sc.nextInt();
		            }
		        }
		    }

		    public void imprimir() {
		        System.out.println("\n--- Matriz Irregular ---");
		        for (int i = 0; i < matriz.length; i++) {
		            for (int j = 0; j < matriz[i].length; j++) {
		                System.out.print(matriz[i][j] + " ");
		            }
		            System.out.println();
		        }
		    }

		    public static void main(String[] args) {
		    	Ejercicio25_MatrizIrregularFija  obj = new Ejercicio25_MatrizIrregularFija ();
		        obj.cargar();
		        obj.imprimir();
		    }
		}