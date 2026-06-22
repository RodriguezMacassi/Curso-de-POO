/*Búsqueda recursiva en vector
 * 3. Crea un programa que almacene varios números enteros en un vector y permita buscar recursivamente si un número introducido por teclado existe en dicho vector.

El método deberá recibir el vector, la posición actual y el número buscado. Deberá devolver true o false.*/
package Ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        int[] v = {3, 8, 12, 5, 9, 21};
        Scanner sc = new Scanner(System.in);

        System.out.print("Número a buscar: ");
        int buscado = sc.nextInt();

        boolean existe = buscar(v, 0, buscado);
        System.out.println("Existe: " + existe);
    }

    public static boolean buscar(int[] v, int pos, int buscado) {
        if (pos == v.length) return false;
        if (v[pos] == buscado) return true;
        return buscar(v, pos + 1, buscado);
    }
}
