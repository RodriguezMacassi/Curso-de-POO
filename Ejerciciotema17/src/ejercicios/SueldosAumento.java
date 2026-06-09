package ejercicios;

import java.util.Scanner;

public class SueldosAumento {
 
    private double[] sueldos;
    private Scanner teclado;

    public SueldosAumento() {
        teclado = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de sueldos: ");
        int n = teclado.nextInt();
        sueldos = new double[n];
    }

    public void cargar() {
        for (int i = 0; i < sueldos.length; i++) {
            System.out.print("Ingrese sueldo " + (i + 1) + ": ");
            sueldos[i] = teclado.nextDouble();
        }
    }

    public void aplicarAumento(double porcentaje) {
        for (int i = 0; i < sueldos.length; i++) {
            sueldos[i] += sueldos[i] * porcentaje / 100;
        }
    }

    public void imprimir() {
        System.out.println("\nSueldos con aumento:");
        for (double s : sueldos) {
            System.out.println(s);
        }
    }

    public static void main(String[] args) {
        SueldosAumento sa = new SueldosAumento();
        sa.cargar();
        sa.aplicarAumento(25); // ejemplo: 15%
        sa.imprimir();
    }
}
