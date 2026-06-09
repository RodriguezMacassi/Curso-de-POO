//Sueldos y promedio
package ejercicios;

import java.util.Scanner;

public class PruebaVector11 {
 
    private Scanner teclado;
    private String[] nombres;
    private int[] sueldos;

    public void cargar() {
        teclado = new Scanner(System.in);
        nombres = new String[5];
        sueldos = new int[5];

        for (int f = 0; f < nombres.length; f++) {
            System.out.print("Ingrese nombre: ");
            nombres[f] = teclado.next();
            System.out.print("Ingrese sueldo: ");
            sueldos[f] = teclado.nextInt();
        }
    }

    public void mayoresPromedio() {
        int suma = 0;
        for (int s : sueldos) {
            suma += s;
        }
        double promedio = suma / 5.0;

        System.out.println("Personas con sueldo mayor al promedio:");
        for (int f = 0; f < nombres.length; f++) {
            if (sueldos[f] > promedio) {
                System.out.println(nombres[f] + " (" + sueldos[f] + ")");
            }
        }
    }

    public static void main(String[] args) {
        PruebaVector11 pv = new PruebaVector11();
        pv.cargar();
        pv.mayoresPromedio();
    }
}
