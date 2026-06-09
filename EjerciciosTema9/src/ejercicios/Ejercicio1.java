package ejercicios;

import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            System.out.print("Ingrese el día: ");
            int dia = teclado.nextInt();
            System.out.print("Ingrese el mes (número): ");
            int mes = teclado.nextInt();

            if (dia == 25 && mes == 12) {
                System.out.println("¡La fecha corresponde a Navidad!");
            } else {
                System.out.println("La fecha no es Navidad.");
            }
        }
    }
}

