package ejercicios;
 
import java.util.Scanner;

public class  Ejercicio10MayordeTresNumeros{

    public static void mayor(int a, int b, int c) {
        int max = Math.max(a, Math.max(b, c));
        System.out.println("Mayor: " + max);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("A: ");
        int a = sc.nextInt();

        System.out.print("B: ");
        int b = sc.nextInt();

        System.out.print("C: ");
        int c = sc.nextInt();

        mayor(a, b, c);
        
        sc.close();
    }
}