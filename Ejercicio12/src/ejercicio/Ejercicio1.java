/*  1.	Realizar un programa que acumule (sume) valores ingresados por teclado hasta ingresar el 9999 (no sumar dicho valor, 
 * indica que ha finalizado la carga). 
 * Imprimir el valor acumulado e informar si dicho valor es cero, mayor a cero o menor a cero.   */
package ejercicio; 

import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int valor;
        int suma = 0;

        // Primer bloque: Acumulador
        do {
            System.out.print("Ingrese un valor (9999 para finalizar): ");
            valor = sc.nextInt();
            if (valor != 9999) {
                suma += valor;
            }
        } while (valor != 9999);

        System.out.println("Valor acumulado: " + suma);

        if (suma == 0) {
            System.out.println("El valor acumulado es cero.");
        } else if (suma > 0) {
            System.out.println("El valor acumulado es mayor a cero.");
        } else {
            System.out.println("El valor acumulado es menor a cero.");
        }

        // Segundo bloque: Conteo de dígitos
        // Nota: He cambiado 'teclado' por 'sc' para que coincida con tu Scanner
        do {
            System.out.print("Ingrese un valor entre 0 y 999 (0 finaliza): ");
            valor = sc.nextInt();

            if (valor != 0) {
                if (valor >= 100) {
                    System.out.println("Tiene 3 dígitos.");
                } else if (valor >= 10) {
                    System.out.println("Tiene 2 dígitos.");
                } else {
                    System.out.println("Tiene 1 dígito.");
                }
            }
        } while (valor != 0);

        sc.close();
    }
}