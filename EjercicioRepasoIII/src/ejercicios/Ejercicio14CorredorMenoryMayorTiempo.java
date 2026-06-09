
package ejercicios;
 
import java.util.Scanner;

public class Ejercicio14CorredorMenoryMayorTiempo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] nombres = new String[6];
        double[] tiempos = new double[6];

        for (int i = 0; i < 6; i++) {
            System.out.print("Corredor " + (i+1) + ": ");
            nombres[i] = sc.next();

            System.out.print("Tiempo: ");
            tiempos[i] = sc.nextDouble();
        }

        int posMin = 0, posMax = 0;

        for (int i = 1; i < 6; i++) {
            if (tiempos[i] < tiempos[posMin]) posMin = i;
            if (tiempos[i] > tiempos[posMax]) posMax = i;
        }

        System.out.println("Mejor tiempo: " + nombres[posMin]);
        System.out.println("Peor tiempo: " + nombres[posMax]);
        
        sc.close();
    }
}