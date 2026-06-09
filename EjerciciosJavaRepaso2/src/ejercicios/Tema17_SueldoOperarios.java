/*8. Se desea almacenar los sueldos de operarios. 
 * Cuando se ejecuta el programa se debe pedir la cantidad de sueldos a ingresar.
 *  Luego crear un vector con dicho tamaño.
 * */
package ejercicios;
import java.util.Scanner;

 
public class Tema17_SueldoOperarios {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de sueldos a cargar: ");
        int cantidad = sc.nextInt();

        double[] sueldos = new double[cantidad];

        System.out.println("Ingrese los sueldos:");

        for (int i = 0; i < cantidad; i++) {
            System.out.print("Sueldo " + (i + 1) + ": ");
            sueldos[i] = sc.nextDouble();
        }

        System.out.println("\nSueldos ingresados:");
        for (int i = 0; i < cantidad; i++) {
            System.out.println("Operario " + (i + 1) + ": " + sueldos[i]);
            
            sc.close();
        }
    }
}

		

