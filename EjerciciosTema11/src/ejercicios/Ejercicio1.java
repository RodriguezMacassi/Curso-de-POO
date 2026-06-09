
/* Confeccionar un programa que lea n pares de datos, cada par de datos corresponde a la medida de la base y la altura de un triángulo. El programa deberá informar:
a) De cada triángulo la medida de su base, su altura y su superficie.

b) La cantidad de triángulos cuya superficie es mayor a 12. */
 package ejercicios;
import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- EJERCICIO 1: Triángulos ---
        System.out.println("=== EJERCICIO 1: Triángulos ===");
        System.out.print("Ingrese la cantidad de triángulos: ");
        int n = sc.nextInt();
        int contadorSuperficieMayor12 = 0;
        int i = 1;

        while (i <= n) {
            System.out.println("Triángulo " + i + ":");
            System.out.print("Ingrese base: ");
            double base = sc.nextDouble();
            System.out.print("Ingrese altura: ");
            double altura = sc.nextDouble();
            double superficie = (base * altura) / 2;
            System.out.println("Superficie: " + superficie);

            if (superficie > 12) {
                contadorSuperficieMayor12++;
            }
            i++;
        }
        System.out.println("Cantidad de triángulos con superficie mayor a 12: " + contadorSuperficieMayor12);

        System.out.println("\n---------------------------------------------\n");

        // --- EJERCICIO 3: Clasificación de Piezas ---
        System.out.println("=== EJERCICIO 3: Clasificación de Piezas ===");
        int cantMayor = 0;
        int cantAptas = 0;
        int cantMenor = 0;
        float peso;

        do {
            System.out.print("Ingrese el peso de la pieza (0 para finalizar): ");
            peso = sc.nextFloat();

            if (peso != 0) {
                if (peso > 10.2) {
                    cantMayor++;
                } else if (peso >= 9.8) {
                    cantAptas++;
                } else {
                    cantMenor++;
                }
            }
        } while (peso != 0);

        System.out.println("Piezas aptas: " + cantAptas);
        System.out.println("Piezas > 10.2: " + cantMayor);
        System.out.println("Piezas < 9.8: " + cantMenor);

        sc.close();
        System.out.println("\n¡Ejercicios finalizados!");
    }
}