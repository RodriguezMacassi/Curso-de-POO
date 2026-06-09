package ejercicios;

import java.util.Scanner;

public class PruebaVector12 {
 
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

    public void menorElemento() {
        int menor = numeros[0];

        // Buscar el menor
        for (int f = 1; f < numeros.length; f++) {
            if (numeros[f] < menor) {
                menor = numeros[f];
            }
        }

        // Verificar si se repite
        int contador = 0;
        for (int f = 0; f < numeros.length; f++) {
            if (numeros[f] == menor) {
                contador++;
            }
        }

        System.out.println("\nEl menor elemento es: " + menor);
        if (contador > 1) {
            System.out.println("El menor se repite " + contador + " veces dentro del vector.");
        } else {
            System.out.println("El menor no se repite dentro del vector.");
        }
    }

    public static void main(String[] args) {
        PruebaVector12 pv = new PruebaVector12();
        pv.cargar();
        pv.menorElemento();
    }
}
