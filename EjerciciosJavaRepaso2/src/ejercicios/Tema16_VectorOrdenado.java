/*7. Cargar un vector de 10 elementos y verificar posteriormente si el mismo está ordenado de menor a mayor.
 * */

package ejercicios;
import java.util.Scanner;

public class Tema16_VectorOrdenado {


		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        int[] vector = new int[10];

		        // Cargar el vector
		        System.out.println("Ingrese 10 valores enteros:");
		        for (int i = 0; i < 10; i++) {
		            System.out.print("Valor " + (i + 1) + ": ");
		            vector[i] = sc.nextInt();
		        }

		        // Verificar si está ordenado de menor a mayor
		        boolean ordenado = true;

		        for (int i = 0; i < 9; i++) {
		            if (vector[i] > vector[i + 1]) {
		                ordenado = false;
		                break;
		            }
		        }

		        if (ordenado) {
		            System.out.println("El vector está ordenado de menor a mayor");
		        } else {
		            System.out.println("El vector NO está ordenado de menor a mayor");
		            
		            sc.close();
		        }
		    }
		}
