package Ejercicio4;
import java.util.Scanner;

public class Ejercicio4 {

    // Método recursivo para calcular la potencia
    public static int potencia(int base, int exponente) {
        if (exponente == 0) {
            return 1; // cualquier número elevado a 0 es 1
        } else {
            return base * potencia(base, exponente - 1); // llamada recursiva
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce la base: ");
        int base = sc.nextInt();

        System.out.print("Introduce el exponente: ");
        int exponente = sc.nextInt();

        int resultado = potencia(base, exponente);

        System.out.println("\nResultado: " + base + "^" + exponente + " = " + resultado);

        sc.close();
    }
}
/*Explicación paso a paso
Caso base:  
Si el exponente es 0, el método devuelve 1 (regla matemática universal).

Llamada recursiva:  
Cada llamada multiplica la base por el resultado de potencia(base, exponente - 1).

Estructura recursiva:

potencia(2, 4) → 2 * potencia(2, 3)

potencia(2, 3) → 2 * potencia(2, 2)

potencia(2, 2) → 2 * potencia(2, 1)

potencia(2, 1) → 2 * potencia(2, 0)

potencia(2, 0) → 1  
Resultado final: 2 * 2 * 2 * 2 = 16*/
