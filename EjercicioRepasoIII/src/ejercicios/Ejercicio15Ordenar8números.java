package ejercicios;


import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio15Ordenar8números {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   
		        Scanner sc = new Scanner(System.in);

		        int[] v = new int[8];

		        for (int i = 0; i < 8; i++) {
		            System.out.print("Número " + (i+1) + ": ");
		            v[i] = sc.nextInt();
		        }

		        System.out.println("Original: " + Arrays.toString(v));

		        Arrays.sort(v);

		        System.out.println("Ordenado: " + Arrays.toString(v));
		        sc.close();
		    }
		}