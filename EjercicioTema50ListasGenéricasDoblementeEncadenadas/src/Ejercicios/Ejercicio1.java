/*1. Desarrolla un programa que solicite al usuario un número entero positivo y muestre una cuenta atrás hasta llegar a 1 
 * utilizando exclusivamente recursividad.
Ejemplo
Entrada:
7
Salida:
7 6 5 4 3 2 1
Restricción: No se permite utilizar bucles (for, while o do-while*/
package Ejercicios;

import java.util.Scanner;

public class Ejercicio1 {

    // Método recursivo para mostrar la cuenta atrás
    public static void cuentaAtras(int n) {
        if (n <= 0) {
            return; // caso base: termina cuando llega a 0
        }
        System.out.print(n + " ");
        cuentaAtras(n - 1); // llamada recursiva
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número entero positivo: ");
        int numero = sc.nextInt();

        System.out.println("\nCuenta atrás:");
        cuentaAtras(numero);

        sc.close();
    }
}

/*Explicación paso a paso
Caso base:  
Cuando n <= 0, el método termina (no se hace más llamadas).

Llamada recursiva:  
Cada vez que se llama a cuentaAtras(n - 1), 
el método imprime el número actual y continúa con el siguiente menor.

Sin bucles:  
No se usa for, while ni do-while; la repetición se logra mediante las llamadas recursivas.*/