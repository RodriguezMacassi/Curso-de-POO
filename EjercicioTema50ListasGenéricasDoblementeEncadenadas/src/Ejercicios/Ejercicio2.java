package Ejercicios;
import java.util.Scanner;

public class Ejercicio2 {

    // Método recursivo para mostrar los números desde 1 hasta n
    public static void mostrarAscendente(int n) {
        if (n == 0) {
            return; // caso base: cuando llega a 0, termina
        }
        mostrarAscendente(n - 1); // llamada recursiva antes de imprimir
        System.out.print(n + " ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número entero positivo: ");
        int numero = sc.nextInt();

        System.out.println("\nNúmeros desde 1 hasta " + numero + ":");
        mostrarAscendente(numero);

        sc.close();
    }
}
/*Explicación paso a paso
Caso base:  
Cuando n == 0, la función termina (no imprime nada más).

Llamada recursiva antes de imprimir:  
La llamada mostrarAscendente(n - 1) se ejecuta primero, lo que hace que los números se impriman de menor a mayor.

Diferencia con el ejercicio anterior:

En la recursión descendente (Ejercicio 1), se imprime antes de llamar.

En la recursión ascendente (Ejercicio 2), se imprime después de llamar.*/