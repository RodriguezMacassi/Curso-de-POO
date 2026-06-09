package ejercicios;

import java.util.Scanner;

public class OrdenarVector {
 

    private int[] vector;
    private Scanner teclado;

    public OrdenarVector() {
        teclado = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de elementos: ");
        int n = teclado.nextInt();
        vector = new int[n];
    }

    public void cargar() {
        for (int i = 0; i < vector.length; i++) {
            System.out.print("Ingrese el número " + (i + 1) + ": ");
            vector[i] = teclado.nextInt();
        }
    }

    public void ordenar() {
        for (int i = 0; i < vector.length - 1; i++) {
            for (int j = 0; j < vector.length - 1 - i; j++) {
                if (vector[j] > vector[j + 1]) {
                    int aux = vector[j];
                    vector[j] = vector[j + 1];
                    vector[j + 1] = aux;
                }
            }
        }
    }

    public void imprimir() {
        System.out.println("\nVector ordenado:");
        for (int v : vector) {
            System.out.print(v + " ");
        }
    }

    public static void main(String[] args) {
        OrdenarVector ov = new OrdenarVector();
        ov.cargar();
        ov.ordenar();
        ov.imprimir();
    }
}
