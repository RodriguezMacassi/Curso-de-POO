package ejercicios;

import java.util.Scanner;

public class SueldosOperarios {

    public static void main(String[] args) {
        // Crear el objeto Scanner para leer desde teclado
        Scanner teclado = new Scanner(System.in);

        System.out.print("¿Cuántos sueldos desea ingresar? ");
        int cantidad = teclado.nextInt();

        // Crear el vector con el tamaño indicado
        int[] sueldos = new int[cantidad];

        // Cargar los sueldos
        for (int i = 0; i < sueldos.length; i++) {
            System.out.print("Ingrese el sueldo del operario " + (i + 1) + ": ");
            sueldos[i] = teclado.nextInt();
        }

        // Mostrar los sueldos ingresados
        System.out.println("\nSueldos ingresados:");
        for (int i = 0; i < sueldos.length; i++) {
            System.out.println("Operario " + (i + 1) + ": " + sueldos[i]);
        }

        teclado.close();
    }
}
