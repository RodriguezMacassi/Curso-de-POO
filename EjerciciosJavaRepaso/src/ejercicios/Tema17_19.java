/*Temas 17-19. Vectores con length, paralelos, mayor y menor
12. Solicita cuántos alumnos se van a registrar. Carga en dos vectores paralelos sus nombres y notas. 
Muestra el alumno con mayor nota, el de menor nota y la nota media del grupo.
 *
 */
package ejercicios;

import java.util.Scanner;

public class Tema17_19 {

    public static void main(String[] args) {
        // Usamos try‑with‑resources para evitar fugas de recursos
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("¿Cuántos alumnos se van a registrar? ");
            int cantidad = sc.nextInt();
            sc.nextLine(); // limpiar salto de línea

            String[] nombres = new String[cantidad];
            double[] notas = new double[cantidad];

            // Cargar datos en los vectores paralelos
            for (int i = 0; i < cantidad; i++) {
                System.out.print("Nombre del alumno " + (i + 1) + ": ");
                nombres[i] = sc.nextLine();
                System.out.print("Nota del alumno " + (i + 1) + ": ");
                notas[i] = sc.nextDouble();
                sc.nextLine(); // limpiar salto de línea
            }

            // Calcular nota media, mayor y menor
            double suma = 0;
            double mayor = notas[0];
            double menor = notas[0];
            int indiceMayor = 0;
            int indiceMenor = 0;

            for (int i = 0; i < notas.length; i++) {
                suma += notas[i];
                if (notas[i] > mayor) {
                    mayor = notas[i];
                    indiceMayor = i;
                }
                if (notas[i] < menor) {
                    menor = notas[i];
                    indiceMenor = i;
                }
            }

            double media = suma / notas.length;

            // Mostrar resultados
            System.out.println("\nResultados:");
            System.out.println("Alumno con mayor nota: " + nombres[indiceMayor] + " (" + mayor + ")");
            System.out.println("Alumno con menor nota: " + nombres[indiceMenor] + " (" + menor + ")");
            System.out.println("Nota media del grupo: " + media);
        }
    }
}

