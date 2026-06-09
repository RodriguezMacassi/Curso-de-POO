/*
 * 1. Cargar en un vector los nombres de 5 países y en otro vector paralelo la cantidad de habitantes del mismo. 
 * Ordenar alfabéticamente e imprimir los resultados.
 *  Por último, ordenar con respecto a la cantidad de habitantes (de mayor a menor) e imprimir nuevamente.
 */
package ejercicios;

import java.util.Scanner;

public class VectoresParalelos21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] paises = new String[5];
        int[] habitantes = new int[5];

        // Cargar datos
        for (int i = 0; i < 5; i++) {
            System.out.print("Ingrese el nombre del país " + (i + 1) + ": ");
            paises[i] = sc.nextLine();

            System.out.print("Ingrese la cantidad de habitantes de " + paises[i] + ": ");
            habitantes[i] = sc.nextInt();
            sc.nextLine(); // limpiar buffer
        }

        // Ordenar alfabéticamente
        for (int i = 0; i < 4; i++) {
            for (int j = i + 1; j < 5; j++) {
                if (paises[i].compareToIgnoreCase(paises[j]) > 0) {
                    // Intercambio en ambos vectores
                    String auxPais = paises[i];
                    paises[i] = paises[j];
                    paises[j] = auxPais;

                    int auxHab = habitantes[i];
                    habitantes[i] = habitantes[j];
                    habitantes[j] = auxHab;
                }
            }
        }

        System.out.println("\n--- Ordenados alfabéticamente ---");
        for (int i = 0; i < 5; i++) {
            System.out.println(paises[i] + " - " + habitantes[i] + " habitantes");
        }

        // Ordenar por cantidad de habitantes (de mayor a menor)
        for (int i = 0; i < 4; i++) {
            for (int j = i + 1; j < 5; j++) {
                if (habitantes[i] < habitantes[j]) {
                    // Intercambio en ambos vectores
                    int auxHab = habitantes[i];
                    habitantes[i] = habitantes[j];
                    habitantes[j] = auxHab;

                    String auxPais = paises[i];
                    paises[i] = paises[j];
                    paises[j] = auxPais;
                }
            }
        }

        System.out.println("\n--- Ordenados por cantidad de habitantes (mayor a menor) ---");
        for (int i = 0; i < 5; i++) {
            System.out.println(paises[i] + " - " + habitantes[i] + " habitantes");
            
            sc.close();
        }
    }
}

