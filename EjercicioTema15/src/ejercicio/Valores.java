package ejercicio;

import java.util.Scanner;

public class Valores {

	 
		    private int valor1, valor2, valor3;

		    // Método para ingresar los valores por teclado
		    public void inicializar() {
		        Scanner teclado = new Scanner(System.in);
		        System.out.print("Ingrese el primer valor: ");
		        valor1 = teclado.nextInt();
		        System.out.print("Ingrese el segundo valor: ");
		        valor2 = teclado.nextInt();
		        System.out.print("Ingrese el tercer valor: ");
		        valor3 = teclado.nextInt();
		        teclado.close();
		    }

		    // Método para mostrar el mayor valor
		    public void mostrarMayor() {
		        int mayor = valor1;
		        if (valor2 > mayor) mayor = valor2;
		        if (valor3 > mayor) mayor = valor3;
		        System.out.println("El mayor valor es: " + mayor);
		    }

		    // Método para mostrar el menor valor
		    public void mostrarMenor() {
		        int menor = valor1;
		        if (valor2 < menor) menor = valor2;
		        if (valor3 < menor) menor = valor3;
		        System.out.println("El menor valor es: " + menor);
		    }

		    // Método principal
		    public static void main(String[] args) {
		        Valores valores = new Valores();
		        valores.inicializar();
		        valores.mostrarMayor();
		        valores.mostrarMenor();
		    }
		}
