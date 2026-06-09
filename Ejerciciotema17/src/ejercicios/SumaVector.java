package ejercicios;

import java.util.Scanner;

public class SumaVector {
 

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de elementos del vector: ");
        int n = teclado.nextInt();

        int[] vector = new int[n];
        int suma = 0;

        // Cargar el vector y acumular la suma
        for (int i = 0; i < vector.length; i++) {
            System.out.print("Ingrese el valor del elemento " + (i + 1) + ": ");
            vector[i] = teclado.nextInt();
            suma += vector[i];
        }

        // Mostrar la suma total
        System.out.println("\nLa suma de todos los elementos es: " + suma);

        teclado.close();
    }
}
