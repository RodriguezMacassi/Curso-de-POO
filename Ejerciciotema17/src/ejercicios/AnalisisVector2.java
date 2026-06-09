
package ejercicios;
import java.util.Scanner;

public class AnalisisVector2 {

    private int[] vector;
    private Scanner teclado;

    public AnalisisVector2() {
        teclado = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de elementos del vector: ");
        int n = teclado.nextInt();

        vector = new int[n];
    }

    public void cargar() {
        for (int i = 0; i < vector.length; i++) {
            System.out.print("Ingrese el valor del elemento " + (i + 1) + ": ");
            vector[i] = teclado.nextInt();
        }
    }

    public int sumar() {
        int suma = 0;
        for (int i = 0; i < vector.length; i++) {
            suma += vector[i];
        }
        return suma;
    }

    public double promedio() {
        return (double) sumar() / vector.length;
    }

    public int contarMayores() {
        double prom = promedio();
        int contador = 0;

        for (int valor : vector) {
            if (valor > prom) {
                contador++;
            }
        }
        return contador;
    }

    public void imprimirResultados() {
        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Suma total: " + sumar());
        System.out.println("Promedio: " + promedio());
        System.out.println("Elementos mayores que el promedio: " + contarMayores());
    }

    public static void main(String[] args) {
        AnalisisVector2 av = new AnalisisVector2();
        av.cargar();
        av.imprimirResultados();
    }
}
