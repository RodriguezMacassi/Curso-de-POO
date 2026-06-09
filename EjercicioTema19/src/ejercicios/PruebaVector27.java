package ejercicios;

import java.util.Scanner;

public class PruebaVector27 {

 
 
    private Scanner teclado;
    private int[] numeros;

    public void cargar() {
        teclado = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de elementos del vector: ");
        int n = teclado.nextInt();
        numeros = new int[n];

        for (int f = 0; f < numeros.length; f++) {
            System.out.print("Ingrese el número " + (f + 1) + ": ");
            numeros[f] = teclado.nextInt();
        }
    }

    public void segundoMenor() {
        int menor = Integer.MAX_VALUE;
        int segundo = Integer.MAX_VALUE;

        for (int num : numeros) {
            if (num < menor) {
                segundo = menor;
                menor = num;
            } else if (num < segundo && num != menor) {
                segundo = num;
            }
        }

        System.out.println("\nEl menor elemento es: " + menor);
        if (segundo != Integer.MAX_VALUE) {
            System.out.println("El segundo menor elemento es: " + segundo);
        } else {
            System.out.println("No hay segundo menor (todos los elementos son iguales).");
        }
    }

    public static void main(String[] args) {
        PruebaVector27 pv = new PruebaVector27();
        pv.cargar();
        pv.segundoMenor();
    }
}
