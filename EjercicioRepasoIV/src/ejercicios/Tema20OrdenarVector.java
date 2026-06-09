package ejercicios;
import java.util.Arrays;
import java.util.Scanner;


public class Tema20OrdenarVector {
	 
	class OrdenarVector {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int[] v = new int[10];

	        for (int i = 0; i < 10; i++) {
	            System.out.print("Número " + (i+1) + ": ");
	            v[i] = sc.nextInt();
	        }

	        System.out.println("Original: " + Arrays.toString(v));

	        Arrays.sort(v);

	        // Invertir para mayor→menor
	        int[] desc = new int[10];
	        for (int i = 0; i < 10; i++) desc[i] = v[9 - i];

	        System.out.println("Ordenado: " + Arrays.toString(desc));

	        double mediana = (desc[4] + desc[5]) / 2.0;
	        System.out.println("Mediana: " + mediana);
	        
	        sc.close();
	        
	    }
	}
}
	  


