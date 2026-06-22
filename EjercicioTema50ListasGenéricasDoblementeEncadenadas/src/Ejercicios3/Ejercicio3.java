package Ejercicios3;
import java.util.Scanner;

public class Ejercicio3 {

    // Método recursivo para calcular la suma de 1 hasta n
    public static int suma(int n) {
        if (n == 1) {
            return 1; // caso base: la suma de 1 es 1
        } else {
            return n + suma(n - 1); // llamada recursiva
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número entero positivo: ");
        int numero = sc.nextInt();

        int resultado = suma(numero);

        // Mostrar el proceso y el resultado
        System.out.print("\n1");
        for (int i = 2; i <= numero; i++) {
            System.out.print(" + " + i);
        }
        System.out.println(" = " + resultado);

        sc.close();
    }
}
/*Explicación paso a paso
Caso base:  
Cuando n == 1, el método devuelve 1 y termina la recursión.

Llamada recursiva:  
Cada llamada devuelve n + suma(n - 1), acumulando los valores hasta llegar al caso base.

Estructura recursiva:

suma(5) → 5 + suma(4)

suma(4) → 4 + suma(3)

suma(3) → 3 + suma(2)

suma(2) → 2 + suma(1)

suma(1) → 1  
Resultado final: 5 + 4 + 3 + 2 + 1 = 15*/
