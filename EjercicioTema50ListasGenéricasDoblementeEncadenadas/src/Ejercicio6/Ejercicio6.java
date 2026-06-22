package Ejercicio6;

import java.util.Scanner;

public class Ejercicio6 {

    // Método auxiliar para contar cuántas cifras tiene el número
    public static int contarCifras(int n) {
        if (n < 10) {
            return 1;
        } else {
            return 1 + contarCifras(n / 10);
        }
    }

    // Método recursivo para invertir el número
    public static int invertirNumero(int n) {
        if (n < 10) {
            return n; // caso base: un solo dígito
        } else {
            int cifras = contarCifras(n) - 1;
            int ultimo = n % 10;
            return (int) (ultimo * Math.pow(10, cifras) + invertirNumero(n / 10));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número entero positivo: ");
        int numero = sc.nextInt();

        int invertido = invertirNumero(numero);

        System.out.println("\nNúmero original: " + numero);
        System.out.println("Número invertido: " + invertido);

        sc.close();
    }
}
/*Explicación paso a paso
Caso base:  
Si el número tiene una sola cifra (n < 10), se devuelve tal cual.

Llamada recursiva:

Se obtiene el último dígito con n % 10.

Se calcula cuántas cifras quedan (contarCifras(n) - 1).

Se multiplica el último dígito por la potencia de 10 correspondiente y se suma el resultado de invertir el resto (n / 10).

Ejemplo con 12345:

Código
invertirNumero(12345)
= 5 * 10^4 + invertirNumero(1234)
= 5 * 10000 + (4 * 10^3 + invertirNumero(123))
= 50000 + 4000 + 300 + 20 + 1
= 54321*/
