package ejercicios;

import java.util.Scanner;

public class AnalisisVector {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de elementos del vector: ");
        int n = teclado.nextInt();

        int[] vector = new int[n];
        int suma = 0;

        // Cargar el vector
        for (int i = 0; i < vector.length; i++) {
            System.out.print("Ingrese el valor del elemento " + (i + 1) + ": ");
            vector[i] = teclado.nextInt();
            suma += vector[i];
        }

        // Calcular promedio
        double promedio = (double) suma / vector.length;

        // Buscar mayor y menor
        int mayor = vector[0];
        int menor = vector[0];

        for (int i = 1; i < vector.length; i++) {
            if (vector[i] > mayor) {
                mayor = vector[i];
            }
            if (vector[i] < menor) {
                menor = vector[i];
            }
        }

        // Contar cuántos superan el promedio
        int contadorMayores = 0;
        for (int valor : vector) {
            if (valor > promedio) {
                contadorMayores++;
            }
        }

        // Resultados
        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Suma total: " + suma);
        System.out.println("Promedio: " + promedio);
        System.out.println("Valor mayor: " + mayor);
        System.out.println("Valor menor: " + menor);
        System.out.println("Elementos mayores que el promedio: " + contadorMayores);

        teclado.close();
    }
}
