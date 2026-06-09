package ejercicios;
import java.util.Scanner;

public class  Ejercicio18MatrizDinámicaPareseImpares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Filas: ");
        int f = sc.nextInt();

        System.out.print("Columnas: ");
        int c = sc.nextInt();

        int[][] m = new int[f][c];
        int pares = 0, impares = 0;

        for (int i = 0; i < f; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print("Valor ["+i+"]["+j+"]: ");
                m[i][j] = sc.nextInt();

                if (m[i][j] % 2 == 0) pares++;
                else impares++;
            }
        }

        System.out.println("Pares: " + pares);
        System.out.println("Impares: " + impares);
        
        sc.close();
    }
}