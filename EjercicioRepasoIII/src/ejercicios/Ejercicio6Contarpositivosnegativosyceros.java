package ejercicios;

import java.util.Scanner;

public class Ejercicio6Contarpositivosnegativosyceros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  
		        Scanner sc = new Scanner(System.in);

		        int pos = 0, neg = 0, cer = 0;

		        for (int i = 1; i <= 8; i++) {
		            System.out.print("Número " + i + ": ");
		            int n = sc.nextInt();

		            if (n > 0) pos++;
		            else if (n < 0) neg++;
		            else cer++;
		        }

		        System.out.println("Positivos: " + pos);
		        System.out.println("Negativos: " + neg);
		        System.out.println("Ceros: " + cer);
		        
		        sc.close();
		    }
		}