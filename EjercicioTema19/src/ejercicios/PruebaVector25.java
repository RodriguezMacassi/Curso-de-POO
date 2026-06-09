//Buscar el mayor y cuántas veces aparece
package ejercicios;
import java.util.Scanner;


public class PruebaVector25 {
 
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

    public void mayorElemento() {
        int mayor = numeros[0];
        for (int f = 1; f < numeros.length; f++) {
            if (numeros[f] > mayor) {
                mayor = numeros[f];
            }
        }

        int contador = 0;
        for (int f = 0; f < numeros.length; f++) {
            if (numeros[f] == mayor) {
                contador++;
            }
        }

        System.out.println("\nEl mayor elemento es: " + mayor);
        if (contador > 1) {
            System.out.println("El mayor se repite " + contador + " veces.");
        } else {
            System.out.println("El mayor no se repite.");
        }
    }

    public static void main(String[] args) {
        PruebaVector25 pv = new PruebaVector25();
        pv.cargar();
        pv.mayorElemento();
    }
}
