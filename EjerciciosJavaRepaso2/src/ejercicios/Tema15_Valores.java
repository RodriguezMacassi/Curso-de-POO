/*6. Confeccionar una clase que permita ingresar tres valores por teclado. Luego mostrar el mayor y el menor.*/
package ejercicios;

import java.util.Scanner;

public class Tema15_Valores {


		    private int v1, v2, v3;

		    public void cargar() {
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Ingrese el primer valor: ");
		        v1 = sc.nextInt();

		        System.out.print("Ingrese el segundo valor: ");
		        v2 = sc.nextInt();

		        System.out.print("Ingrese el tercer valor: ");
		        v3 = sc.nextInt();
		        
		        sc.close();
		    }

		    public void mostrarMayorMenor() {
		        int mayor = v1;
		        int menor = v1;

		        // Determinar mayor
		        
		        if (v2 > mayor) mayor = v2;
		        if (v3 > mayor) mayor = v3;

		        // Determinar menor
		        
		        if (v2 < menor) menor = v2;
		        if (v3 < menor) menor = v3;

		        System.out.println("El mayor valor es: " + mayor);
		        System.out.println("El menor valor es: " + menor);
		    }

		    public static void main(String[] args) {
		    	Tema15_Valores val = new Tema15_Valores();
		        val.cargar();
		        val.mostrarMayorMenor();
		    }
		}
