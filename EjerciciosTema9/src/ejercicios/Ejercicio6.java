 package ejercicios;

import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            System.out.print("Ingrese el primer número: ");
            int n1 = teclado.nextInt();
            System.out.print("Ingrese el segundo número: ");
            int n2 = teclado.nextInt();
            System.out.print("Ingrese el tercer número: ");
            int n3 = teclado.nextInt();

            int mayor = Math.max(n1, Math.max(n2, n3));
            int menor = Math.min(n1, Math.min(n2, n3));

            System.out.println("Mayor: " + mayor);
            System.out.println("Menor: " + menor);
        }
    }
}

