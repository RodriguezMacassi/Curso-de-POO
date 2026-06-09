/* Problema 3:

Realizar un programa que permita ingresar el peso (en kilogramos) de piezas. El proceso termina cuando ingresamos el valor 0. Se debe informar: a)
Cuántas piezas tienen un peso entre 9.8 Kg. y 10.2 Kg.?, cuántas con más de 10.2 Kg.?
y cuántas con menos de 9.8 Kg.? b) La cantidad total de piezas procesadas.*/
package ejercicio;

import java.util.Scanner;

public class Ejercicio3{

    public static void main(String[] ar) {
        Scanner teclado = new Scanner(System.in);

        int cantMayor = 0; // Más de 10.2
        int cantAptas = 0; // Entre 9.8 y 10.2
        int cantMenor = 0; // Menos de 9.8
        int totalPiezas = 0;

        float peso;

        do {
            System.out.print("Ingrese el peso de la pieza (0 para finalizar): ");
            peso = teclado.nextFloat();

            if (peso != 0) {
                if (peso > 10.2) {
                    cantMayor++;
                } else if (peso >= 9.8) {
                    cantAptas++;
                } else {
                    cantMenor++;
                }
            }
        } while (peso != 0);

        totalPiezas = cantMayor + cantAptas + cantMenor;

        System.out.println("-------------------------------------------");
        System.out.println("Piezas aptas (entre 9.8 y 10.2): " + cantAptas);
        System.out.println("Piezas con un peso superior a 10.2: " + cantMayor);
        System.out.println("Piezas con un peso inferior a 9.8: " + cantMenor);
        System.out.println("Cantidad total de piezas procesadas: " + totalPiezas);
        
        teclado.close();
    }
}
