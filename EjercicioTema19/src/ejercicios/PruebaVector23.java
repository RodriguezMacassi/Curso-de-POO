//Número mayor y número menor
package ejercicios;


import java.util.Scanner;

public class PruebaVector23 {
 
    private Scanner teclado;
    private int[] numeros;

    public void cargar() {
        teclado = new Scanner(System.in);
        numeros = new int[5];

        for (int f = 0; f < numeros.length; f++) {
            System.out.print("Ingrese un número: ");
            numeros[f] = teclado.nextInt();
        }
    }

    public void mayorYMenor() {
        int mayor = numeros[0];
        int menor = numeros[0];

        for (int f = 1; f < numeros.length; f++) {
            if (numeros[f] > mayor) {
                mayor = numeros[f];
            }
            if (numeros[f] < menor) {
                menor = numeros[f];
            }
        }

        System.out.println("Número mayor: " + mayor);
        System.out.println("Número menor: " + menor);
    }

    public static void main(String[] args) {
        PruebaVector23 pv = new PruebaVector23();
        pv.cargar();
        pv.mayorYMenor();
    }
}

