/*Suma recursiva de dígitos (sin usar String)
 * 2. Desarrolla un programa Java que solicite un número entero positivo y calcule recursivamente la suma de sus dígitos.

Por ejemplo, si se introduce 5832, el programa deberá devolver 18.

El método recursivo no podrá convertir el número a String.
 * */
package Ejercicio2;
 
import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número positivo: ");
        int n = sc.nextInt();

        System.out.println("Suma de dígitos: " + sumaDigitos(n));
    }

    public static int sumaDigitos(int n) {
        if (n < 10) return n;
        return (n % 10) + sumaDigitos(n / 10);
    
        
    }
}
