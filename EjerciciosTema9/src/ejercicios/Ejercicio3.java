package ejercicios;

import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            System.out.print("Ingrese el primer número: ");
            int n1 = teclado.nextInt();
            System.out.print("Ingrese el segundo número: ");
            int n2 = teclado.nextInt();
            System.out.print("Ingrese el tercer número: ");
            int n3 = teclado.nextInt();

            if (n1 < 10 || n2 < 10 || n3 < 10) {
                System.out.println("Alguno de los números es menor a diez.");
            } else {
                System.out.println("Ninguno de los números es menor a diez.");
            }
        }
    }
}
