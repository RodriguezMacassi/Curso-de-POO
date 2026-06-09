package ejercicios;

import java.util.Scanner;

public class SegundoMayor {
 
    private int[] vector;
    private Scanner teclado;

    public SegundoMayor() {
        teclado = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de elementos: ");
        int n = teclado.nextInt();
        vector = new int[n];
    }

    public void cargar() {
        for (int i = 0; i < vector.length; i++) {
            System.out.print("Ingrese el número " + (i + 1) + ": ");
            vector[i] = teclado.nextInt();
        }
    }

    public int segundoMayor() {
        int mayor = Integer.MIN_VALUE;
        int segundo = Integer.MIN_VALUE;

        for (int valor : vector) {
            if (valor > mayor) {
                segundo = mayor;
                mayor = valor;
            } else if (valor > segundo && valor != mayor) {
                segundo = valor;
            }
        }
        return segundo;
    }

    public static void main(String[] args) {
        SegundoMayor sm = new SegundoMayor();
        sm.cargar();
        System.out.println("El segundo mayor es: " + sm.segundoMayor());
    }
}
