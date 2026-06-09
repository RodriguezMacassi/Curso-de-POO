package ejercicios;

import java.util.Scanner;

public class Ejerciciciotema16_2 {
	/* Ejerciciciotema16_2 = Suma de Vectores*/

  
		    private int[] vector1;
		    private int[] vector2;
		    private int[] suma;

		    public void cargar() {
		        Scanner teclado = new Scanner(System.in);
		        vector1 = new int[4];
		        vector2 = new int[4];
		        suma = new int[4];

		        System.out.println("=== Carga del primer vector ===");
		        for (int i = 0; i < vector1.length; i++) {
		            System.out.print("Elemento " + (i + 1) + ": ");
		            vector1[i] = teclado.nextInt();
		        }

		        System.out.println("\n=== Carga del segundo vector ===");
		        for (int i = 0; i < vector2.length; i++) {
		            System.out.print("Elemento " + (i + 1) + ": ");
		            vector2[i] = teclado.nextInt();
		        }

		        teclado.close();
		    }

		    public void sumarVectores() {
		        for (int i = 0; i < suma.length; i++) {
		            suma[i] = vector1[i] + vector2[i];
		        }
		    }

		    public void imprimir() {
		        System.out.println("\n=== Resultado de la suma ===");
		        for (int i = 0; i < suma.length; i++) {
		            System.out.println("Componente " + (i + 1) + ": " + suma[i]);
		        }
		    }

		    public static void main(String[] args) {
		    	 Ejerciciciotema16_2 sv = new  Ejerciciciotema16_2();
		        sv.cargar();
		        sv.sumarVectores();
		        sv.imprimir();
		    }
		}
