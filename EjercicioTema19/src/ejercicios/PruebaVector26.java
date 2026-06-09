//Calcular el promedio y mostrar cuántos están por debajo
package ejercicios;  
import java.util.Scanner;

public class PruebaVector26 {
 
    private Scanner teclado;
    private int[] numeros;

    public void cargar() {
        teclado = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de elementos del vector: ");
        int n = teclado.nextInt();
        numeros = new int[n];

        for (int f = 0; f < numeros.length; f++) {
            System.out.print("Ingrese el número " + (f + 1) + ": ");
            numeros[f] = teclado.nextInt();
        }
    }

    public void promedioYMenores() {
        int suma = 0;
        for (int num : numeros) {
            suma += num;
        }
        double promedio = (double) suma / numeros.length;

        int contador = 0;
        for (int num : numeros) {
            if (num < promedio) {
                contador++;
            }
        }

        System.out.println("\nEl promedio es: " + promedio);
        System.out.println("Cantidad de elementos por debajo del promedio: " + contador);
    }

    public static void main(String[] args) {
        PruebaVector26 pv = new PruebaVector26();
        pv.cargar();
        pv.promedioYMenores();
    }
}
