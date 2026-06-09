
/*  4. Confeccionar un programa que permita ingresar un valor del 1 al 10 y nos muestre la tabla de multiplicar del mismo (los primeros 12 términos)

Ejemplo: Si ingreso 3 deberá aparecer en pantalla los valores 3, 6, 9, hasta el 36 */
package ejercicios;
import java.util.Scanner;
public class Ejercicio4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
	        System.out.print("Ingrese un valor del 1 al 10: ");
	        int valor = sc.nextInt();
	        
	        for (int i = 1; i <= 12; i++) {
	            System.out.println(valor + " x " + i + " = " + (valor * i));
	        }
	        sc.close();

	}

}
