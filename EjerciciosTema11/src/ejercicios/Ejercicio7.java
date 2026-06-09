
/* 7. Se realiza la carga de 10 valores enteros por teclado. Se desea conocer:

a) La cantidad de valores ingresados negativos.

b) La cantidad de valores ingresados positivos.

c) La cantidad de múltiplos de 15.

d) El valor acumulado de los números ingresados que son pares.  */
package ejercicios;
import java.util.Scanner;

public class Ejercicio7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        int neg = 0, pos = 0, mult15 = 0, sumaPares = 0;

        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese número " + (i + 1) + ": ");
            int num = sc.nextInt();
            if (num < 0) neg++;
            else if (num > 0) pos++;
            if (num % 15 == 0) mult15++;
            if (num % 2 == 0) sumaPares += num;
        }
        System.out.println("Negativos: " + neg + ", Positivos: " + pos);
        System.out.println("Múltiplos de 15: " + mult15 + ", Suma pares: " + sumaPares);
        sc.close();
		

	}

}
