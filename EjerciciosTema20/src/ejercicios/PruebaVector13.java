package ejercicios;
import java.util.Scanner;

public class PruebaVector13 {
    private Scanner teclado;
    private int[] sueldos;

    public void cargar() {
        teclado = new Scanner(System.in);
        sueldos = new int[5];

        // Cargar los sueldos
        for (int i = 0; i < sueldos.length; i++) {
            System.out.print("Ingrese el sueldo " + (i + 1) + ": ");
            sueldos[i] = teclado.nextInt();
        }
    }

    public void ordenar() {
        // Ordenamiento de menor a mayor (método burbuja)
        for (int k = 0; k < 4; k++) {
            for (int f = 0; f < 4 - k; f++) {
                if (sueldos[f] > sueldos[f + 1]) {
                    int aux = sueldos[f];
                    sueldos[f] = sueldos[f + 1];
                    sueldos[f + 1] = aux;
                }
            }
        }
    }

    public void imprimir() {
        System.out.println("\nSueldos ordenados de menor a mayor:");
        for (int sueldo : sueldos) {
            System.out.println(sueldo);
        }
    }

    public static void main(String[] args) {
        PruebaVector13 pv = new PruebaVector13();
        pv.cargar();
        pv.ordenar();
        pv.imprimir();
    }
}
