package ejercicios;

import java.util.Scanner;

public class Ejercicio3 {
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

        double suma = num1 + num2 + num3 + num4;
        double promedio = suma / 4;

        System.out.println("La suma de los cuatro números es: " + suma);
        System.out.println("El promedio de los cuatro números es: " + promedio);

        teclado.close();
    }
}
