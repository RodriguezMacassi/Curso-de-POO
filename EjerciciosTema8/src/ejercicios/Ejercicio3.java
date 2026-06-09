 package ejercicios;

import java.util.Scanner;

public class Ejercicio3 {

    public static void main(String[] args) {

        try (Scanner teclado = new Scanner(System.in)) {

            System.out.print("Ingrese un número entero positivo (hasta 3 cifras): ");
            int numero = teclado.nextInt();

            if (numero <= 0) {
                System.out.println("Error: el número debe ser entero positivo.");
            } else if (numero < 10) {
                System.out.println("El número tiene 1 cifra.");
            } else if (numero < 100) {
                System.out.println("El número tiene 2 cifras.");
            } else if (numero < 1000) {
                System.out.println("El número tiene 3 cifras.");
            } else {
                System.out.println("Error: el número tiene más de 3 cifras.");
            }
        }
    }
}

