//Alumno con la nota más alta
package ejercicios;

import java.util.Scanner;

public class PruebaVector21 {
 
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

    public void mayorNota() {
        int mayor = notas[0];
        int pos = 0;

        for (int f = 1; f < notas.length; f++) {
            if (notas[f] > mayor) {
                mayor = notas[f];
                pos = f;
            }
        }

        System.out.println("El alumno con mayor nota es: " + alumnos[pos]);
        System.out.println("Nota: " + mayor);
    }

    public static void main(String[] args) {
        PruebaVector21 pv = new PruebaVector21();
        pv.cargar();
        pv.mayorNota();
    }
}
