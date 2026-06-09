package ejercicios;
import java.util.Scanner;

public class Ejerciciotema16 {
 //VectorAnalisis
		    private int[] elementos;

		    public void cargar() {
		        Scanner teclado = new Scanner(System.in);
		        elementos = new int[8];

		        for (int i = 0; i < elementos.length; i++) {
		            System.out.print("Ingrese el valor del elemento " + (i + 1) + ": ");
		            elementos[i] = teclado.nextInt();
		        }
		        teclado.close();
		    }

		    public void procesar() {
		        int sumaTotal = 0;
		        int sumaMayores36 = 0;
		        int cantidadMayores50 = 0;

		        for (int valor : elementos) {
		            sumaTotal += valor;
		            if (valor > 36) sumaMayores36 += valor;
		            if (valor > 50) cantidadMayores50++;
		        }

		        System.out.println("\nSuma total de elementos: " + sumaTotal);
		        System.out.println("Suma de elementos mayores a 36: " + sumaMayores36);
		        System.out.println("Cantidad de valores mayores a 50: " + cantidadMayores50);
		    }

		    public static void main(String[] args) {
		    	Ejerciciotema16 vector = new  Ejerciciotema16();
		        vector.cargar();
		        vector.procesar();
		    }
		}
