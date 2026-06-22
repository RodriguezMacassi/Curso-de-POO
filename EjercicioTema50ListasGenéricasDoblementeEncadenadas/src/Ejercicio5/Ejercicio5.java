/*Explicación paso a paso
Caso base:  
Si el número es menor que 10, tiene una sola cifra → devuelve 1.

Llamada recursiva:  
Cada vez que se divide entre 10, se elimina una cifra del número.
Se suma 1 por cada llamada hasta llegar al caso base.

Estructura recursiva:

contarCifras(45872) → 1 + contarCifras(4587)

contarCifras(4587) → 1 + contarCifras(458)

contarCifras(458) → 1 + contarCifras(45)

contarCifras(45) → 1 + contarCifras(4)

contarCifras(4) → 1  
Resultado final: 5*/
package Ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {

    // Método recursivo para contar las cifras de un número
    public static int contarCifras(int n) {
        if (n < 10) {
            return 1; // caso base: un solo dígito
        } else {
            return 1 + contarCifras(n / 10); // llamada recursiva
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número entero positivo: ");
        int numero = sc.nextInt();

        int cifras = contarCifras(numero);

        System.out.println("\nEl número " + numero + " tiene " + cifras + " cifras.");

        sc.close();
    }
}
