package ejercicios;

import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int contador = 1;
        int mayores = 0, menores = 0;
        double nota;

        while (contador <= 10) {
            System.out.print("Ingrese la nota " + contador + ": ");
            nota = sc.nextDouble();

            if (nota >= 7)
                mayores++;
            else
                menores++;

            contador++;
        }

        System.out.println("Notas mayores o iguales a 7: " + mayores);
        System.out.println("Notas menores a 7: " + menores);
    }
}
