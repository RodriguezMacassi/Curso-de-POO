/*2. Se ingresan por teclado tres números, 
 * si todos los valores ingresados son menores a 10, imprimir en pantalla la leyenda 
 * "Todos los números son menores a diez". */
package ejercicios;
import java.util.Scanner;

public class Tema9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);

		        System.out.print("Ingrese el primer número: ");
		        int n1 = sc.nextInt();

		        System.out.print("Ingrese el segundo número: ");
		        int n2 = sc.nextInt();

		        System.out.print("Ingrese el tercer número: ");
		        int n3 = sc.nextInt();

		        if (n1 < 10 && n2 < 10 && n3 < 10) 
		            System.out.println("Todos los números son menores a Diez");
		            
		        if (n1 > 10 && n2 > 10 && n3 >10) {
		        	System.out.println("Todos los valores mayores a Diez");
		            
		            sc.close();

		        }
		    }
	 


	}
 
