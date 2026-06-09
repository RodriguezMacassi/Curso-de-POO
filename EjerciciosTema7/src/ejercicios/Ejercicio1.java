package ejercicios;

import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {

        try (Scanner teclado = new Scanner(System.in)) {

            System.out.print("Ingrese el primer número: ");
            double num1 = teclado.nextDouble();

            System.out.print("Ingrese el segundo número: ");
            double num2 = teclado.nextDouble();

            if (num1 > num2) {
                double suma = num1 + num2;
                double diferencia = num1 - num2;

                System.out.println("El primer número es mayor.");
                System.out.println("Suma: " + suma);
                System.out.println("Diferencia: " + diferencia);

            } else {
                double producto = num1 * num2;
                double division = num1 / num2;

                System.out.println("El primer número NO es mayor.");
                System.out.println("Producto: " + producto);
                System.out.println("División: " + division);
            }
        }
    }
}
