package ejercicios;

import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {

        try (Scanner teclado = new Scanner(System.in)) {

            System.out.print("Ingrese el primer número: ");
            int num1 = teclado.nextInt();

            System.out.print("Ingrese el segundo número: ");
            int num2 = teclado.nextInt();

            System.out.print("Ingrese el tercer número: ");
            int num3 = teclado.nextInt();

            int mayor = num1;

            if (num2 > mayor) {
                mayor = num2;
            }
            if (num3 > mayor) {
                mayor = num3;
            }

            System.out.println("El mayor de los tres números es: " + mayor);
        }
    }
}
