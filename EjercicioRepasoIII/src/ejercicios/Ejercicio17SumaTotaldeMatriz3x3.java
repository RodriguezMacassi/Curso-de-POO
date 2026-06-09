package ejercicios;


import java.util.Scanner;

public class Ejercicio17SumaTotaldeMatriz3x3 {
 
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int[][] m = new int[3][3];
	        int suma = 0;

	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                System.out.print("Valor ["+i+"]["+j+"]: ");
	                m[i][j] = sc.nextInt();
	                suma += m[i][j];
	            }
	        }

	        System.out.println("Suma total: " + suma);
	        
	        sc.close();
	    }
	}