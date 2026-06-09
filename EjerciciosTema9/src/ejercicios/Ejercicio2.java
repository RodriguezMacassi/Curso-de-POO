package ejercicios;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            System.out.print("Ingrese el primer valor: ");
            int v1 = teclado.nextInt();
            System.out.print("Ingrese el segundo valor: ");
            int v2 = teclado.nextInt();
            System.out.print("Ingrese el tercer valor: ");
            int v3 = teclado.nextInt();

            if (v1 == v2 && v2 == v3) {
                int resultado = (v1 + v2) * v3;
                System.out.println("Todos son iguales. Resultado: " + resultado);
            } else {
                System.out.println("Los valores no son iguales.");
            }
        }
    }
}
