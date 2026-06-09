//Notas y Aprobados
package ejercicios;

import java.util.Scanner;

public class PruebeVector12 {
 
    private Scanner teclado;
    private String[] alumnos;
    private int[] notas;

    public void cargar() {
        teclado = new Scanner(System.in);
        alumnos = new String[5];
        notas = new int[5];

        for (int f = 0; f < alumnos.length; f++) {
            System.out.print("Ingrese nombre del alumno: ");
            alumnos[f] = teclado.next();
            System.out.print("Ingrese nota: ");
            notas[f] = teclado.nextInt();
        }
    }

    public void aprobados() {
        System.out.println("Alumnos aprobados (nota >= 6):");
        for (int f = 0; f < alumnos.length; f++) {
            if (notas[f] >= 6) {
                System.out.println(alumnos[f] + " (" + notas[f] + ")");
            }
        }
    }

    public static void main(String[] args) {
        PruebeVector12 pv = new PruebeVector12();
        pv.cargar();
        pv.aprobados();
    }
}
