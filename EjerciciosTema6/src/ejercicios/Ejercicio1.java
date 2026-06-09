package ejercicios;

import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce el lado del cuadrado: ");
        double lado = teclado.nextDouble();

        double perimetro = lado * 4;

        System.out.println("El perímetro del cuadrado es: " + perimetro);

        teclado.close();
    }
}
