 package ejercicios;

import java.util.Scanner;

public class Ejercicio2 {

    public static void main(String[] args) {

        try (Scanner teclado = new Scanner(System.in)) {

            System.out.print("Ingrese la primera nota: ");
            double nota1 = teclado.nextDouble();

            System.out.print("Ingrese la segunda nota: ");
            double nota2 = teclado.nextDouble();

            System.out.print("Ingrese la tercera nota: ");
            double nota3 = teclado.nextDouble();

            double promedio = (nota1 + nota2 + nota3) / 3;

            System.out.println("Promedio: " + promedio);

            if (promedio >= 7) {
                System.out.println("Promocionado");
            } else {
                System.out.println("No promociona");
            }
        }
    }
}
