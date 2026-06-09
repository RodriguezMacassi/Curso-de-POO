package ejercicios;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese el primer número: ");
        double num1 = teclado.nextDouble();

        System.out.print("Ingrese el segundo número: ");
        double num2 = teclado.nextDouble();

        System.out.print("Ingrese el tercer número: ");
        double num3 = teclado.nextDouble();

        System.out.print("Ingrese el cuarto número: ");
        double num4 = teclado.nextDouble();

        double suma = num1 + num2;
        double producto = num3 * num4;

        System.out.println("La suma de los dos primeros números es: " + suma);
        System.out.println("El producto del tercero y el cuarto es: " + producto);

        teclado.close();
    }
}

