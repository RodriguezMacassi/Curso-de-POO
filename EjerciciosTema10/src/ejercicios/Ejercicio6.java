/*6. Realizar un programa que permita cargar dos listas de 5 valores cada una. 
 * Informar con un mensaje cuál de las dos listas tiene un valor acumulado mayor (mensajes "Lista 1 mayor", "Lista 2 mayor", "Listas iguales")

Tener en cuenta que puede haber dos o más estructuras repetitivas en un algoritmo.*/

package ejercicios;

import java.util.Scanner;

public class Ejercicio6 {
public static void main(String[] args) {
	// TODO Auto-generated method stub
	 Scanner sc = new Scanner(System.in);
        int contador = 1;
        int suma1 = 0, suma2 = 0, valor;

        System.out.println("Cargar lista 1:");
        while (contador <= 5) {
            System.out.print("Valor " + contador + ": ");
            valor = sc.nextInt();
            suma1 += valor;
            contador++;
        }

        contador = 1;
        System.out.println("Cargar lista 2:");
        while (contador <= 5) {
            System.out.print("Valor " + contador + ": ");
            valor = sc.nextInt();
            suma2 += valor;
            contador++;
        }

        if (suma1 > suma2)
            System.out.println("Lista 1 mayor");
        else if (suma2 > suma1)
            System.out.println("Lista 2 mayor");
        else
            System.out.println("Listas iguales");
    }
}
