/*Recursividad: bajar de n a 1 y subir de 1 a n
 * 1. Crea un programa Java con un método recursivo que reciba un número entero positivo n. El método deberá mostrar primero los números desde n hasta 1 y, durante el desapilamiento de las llamadas recursivas, mostrar de nuevo los números desde 1 hasta n.

El programa deberá permitir introducir el valor inicial por teclado y controlar que sea mayor que cero
 * */
package Ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {
    @SuppressWarnings("resource")
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        do {
            System.out.print("Introduce un número mayor que cero: ");
            n = sc.nextInt();
        } while (n <= 0);

        mostrar(n);
    }

    public static void mostrar(int n) {
        if (n == 0) return;

        System.out.println(n);     // fase de bajada
        mostrar(n - 1);
        System.out.println(n);     // fase de subida
        
        
    }
}

