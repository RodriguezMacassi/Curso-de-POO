package ejercicios;
import java.util.Scanner;

public class CompararVectores {
 
    private int[] v1;
    private int[] v2;
    private Scanner teclado;

    public CompararVectores() {
        teclado = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de elementos: ");
        int n = teclado.nextInt();

        v1 = new int[n];
        v2 = new int[n];
    }

    public void cargar() {
        System.out.println("Cargar vector 1:");
        for (int i = 0; i < v1.length; i++) {
            System.out.print("Elemento " + (i + 1) + ": ");
            v1[i] = teclado.nextInt();
        }

        System.out.println("Cargar vector 2:");
        for (int i = 0; i < v2.length; i++) {
            System.out.print("Elemento " + (i + 1) + ": ");
            v2[i] = teclado.nextInt();
        }
    }

    public boolean sonIguales() {
        for (int i = 0; i < v1.length; i++) {
            if (v1[i] != v2[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        CompararVectores cv = new CompararVectores();
        cv.cargar();
        System.out.println("\n¿Los vectores son iguales? " + cv.sonIguales());
    }
}

