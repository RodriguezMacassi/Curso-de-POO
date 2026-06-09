/*   3. Desarrollar un programa que permita cargar n números enteros y luego nos informe cuántos valores fueron pares
 *  y cuántos impares.Emplear el operador % en la condición de la estructura condicional:
if (valor%2==0) //Si el if da verdadero luego es par.*/
package ejercicios;
import java.util.Scanner;
public class Tema10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos números desea ingresar?: ");
        int n = sc.nextInt();

        int pares = 0;
        int impares = 0;

        for (int i = 1; i <= n; i++) {
            System.out.print("Ingrese un número: ");
            int valor = sc.nextInt();

            if (valor % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }

        System.out.println("Cantidad de números pares: " + pares);
        System.out.println("Cantidad de números impares: " + impares);
        
        
        sc.close();
    }
}
