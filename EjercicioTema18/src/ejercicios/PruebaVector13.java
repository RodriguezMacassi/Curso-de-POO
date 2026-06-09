//Productos y precios (mostrar el más caro)
package ejercicios;

import java.util.Scanner;


public class PruebaVector13 {
 
    private Scanner teclado;
    private String[] productos;
    private double[] precios;

    public void cargar() {
        teclado = new Scanner(System.in);
        productos = new String[5];
        precios = new double[5];

        for (int f = 0; f < productos.length; f++) {
            System.out.print("Ingrese producto: ");
            productos[f] = teclado.next();
            System.out.print("Ingrese precio: ");
            precios[f] = teclado.nextDouble();
        }
    }

    public void productoMasCaro() {
        double mayor = precios[0];
        String nombreMayor = productos[0];

        for (int f = 1; f < precios.length; f++) {
            if (precios[f] > mayor) {
                mayor = precios[f];
                nombreMayor = productos[f];
            }
        }

        System.out.println("Producto más caro: " + nombreMayor + " ($" + mayor + ")");
    }

    public static void main(String[] args) {
        PruebaVector13 pv = new PruebaVector13();
        pv.cargar();
        pv.productoMasCaro();
    }
}
