//Artículos y stock (mostrar los que están en falta)
package ejercicios;

import java.util.Scanner;

public class PruebaVector15 {
 
    private Scanner teclado;
    private String[] articulos;
    private int[] stock;

    public void cargar() {
        teclado = new Scanner(System.in);
        articulos = new String[5];
        stock = new int[5];

        for (int f = 0; f < articulos.length; f++) {
            System.out.print("Ingrese artículo: ");
            articulos[f] = teclado.next();
            System.out.print("Ingrese stock: ");
            stock[f] = teclado.nextInt();
        }
    }

    public void sinStock() {
        System.out.println("Artículos sin stock:");
        for (int f = 0; f < articulos.length; f++) {
            if (stock[f] == 0) {
                System.out.println(articulos[f]);
            }
        }
    }

    public static void main(String[] args) {
        PruebaVector15 pv = new PruebaVector15();
        pv.cargar();
        pv.sinStock();
    }
}
