package ejercicios;

import java.util.Scanner;

public class Tema16 {

    public static void main(String[] args) {
        // Usamos try‑with‑resources para evitar fugas de recursos
        try (Scanner sc = new Scanner(System.in)) {
            double[] temperaturas = new double[7];
            double suma = 0;

            System.out.println("Introduce las temperaturas de los 7 días:");

            // Cargar las temperaturas en el vector
            for (int i = 0; i < temperaturas.length; i++) {
                System.out.print("Día " + (i + 1) + ": ");
                temperaturas[i] = sc.nextDouble();
                suma += temperaturas[i];
            }

            // Calcular la media
            double media = suma / temperaturas.length;

            // Contadores de días por encima y por debajo de la media
            int diasEncima = 0;
            int diasDebajo = 0;

            for (double temp : temperaturas) {
                if (temp > media) {
                    diasEncima++;
                } else if (temp < media) {
                    diasDebajo++;
                }
            }

            // Mostrar resultados
            System.out.println("\nTemperatura media: " + media);
            System.out.println("Días por encima de la media: " + diasEncima);
            System.out.println("Días por debajo de la media: " + diasDebajo);
        }
    }
}
