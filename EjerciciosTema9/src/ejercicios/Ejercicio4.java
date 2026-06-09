package ejercicios;

import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            System.out.print("Ingrese la coordenada X: ");
            int x = teclado.nextInt();
            System.out.print("Ingrese la coordenada Y: ");
            int y = teclado.nextInt();

            if (x > 0 && y > 0) {
                System.out.println("1º Cuadrante");
            } else if (x < 0 && y > 0) {
                System.out.println("2º Cuadrante");
            } else if (x < 0 && y < 0) {
                System.out.println("3º Cuadrante");
            } else if (x > 0 && y < 0) {
                System.out.println("4º Cuadrante");
            } else {
                System.out.println("El punto está sobre un eje.");
            }
        }
    }
}

