package ejercicios;

import java.util.Scanner;


public class ClasificacionVector {
    private int[] vector;
    private Scanner teclado;

    public ClasificacionVector() {
        teclado = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de números a cargar: ");
        int n = teclado.nextInt();

        vector = new int[n];
    }

    public void cargar() {
        for (int i = 0; i < vector.length; i++) {
            System.out.print("Ingrese el número " + (i + 1) + ": ");
            vector[i] = teclado.nextInt();
        }
    }

    public void contarParesImpares() {
        int pares = 0;
        int impares = 0;

        for (int valor : vector) {
            if (valor % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }

        System.out.println("\nCantidad de números pares: " + pares);
        System.out.println("Cantidad de números impares: " + impares);
    }

    public void clasificarSignos() {
        int positivos = 0;
        int negativos = 0;
        int ceros = 0;

        for (int valor : vector) {
            if (valor > 0) {
                positivos++;
            } else if (valor < 0) {
                negativos++;
            } else {
                ceros++;
            }
        }

        System.out.println("\nNúmeros positivos: " + positivos);
        System.out.println("Números negativos: " + negativos);
        System.out.println("Ceros: " + ceros);
    }

    public static void main(String[] args) {
        ClasificacionVector cv = new ClasificacionVector();
        cv.cargar();
        cv.contarParesImpares();
        cv.clasificarSignos();
    }
}
