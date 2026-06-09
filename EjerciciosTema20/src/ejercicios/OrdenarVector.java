package ejercicios;
import java.util.Scanner;
import java.util.Arrays;

public class OrdenarVector {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedir tamaño del vector
        System.out.print("Ingrese la cantidad de elementos del vector: ");
        int n = sc.nextInt();

        // Crear el vector
        int[] vector = new int[n];

        // Cargar el vector
        System.out.println("Ingrese los elementos del vector:");
        for (int i = 0; i < n; i++) {
            System.out.print("Elemento " + (i + 1) + ": ");
            vector[i] = sc.nextInt();
        }

        // Ordenar el vector de menor a mayor
        Arrays.sort(vector);

        // Mostrar el vector ordenado
        System.out.println("\nVector ordenado de menor a mayor:");
        for (int num : vector) {
            System.out.print(num + " ");
        }

        sc.close();
    }
}
