package ejercicios;

import java.util.Scanner;

public class Ejercicio2 {

    public static void main(String[] args) {

        try (Scanner teclado = new Scanner(System.in)) {

            System.out.print("Ingrese un número entero: ");
            int numero = teclado.nextInt();

            if (numero > 0) {
                System.out.println("El número es positivo.");
            } else if (numero == 0) {
                System.out.println("El número es nulo (cero).");
            } else {
                System.out.println("El número es negativo.");
            }
        }
    }
}
