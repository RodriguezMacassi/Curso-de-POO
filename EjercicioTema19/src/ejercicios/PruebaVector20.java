//Producto más barato
package ejercicios;

import java.util.Scanner;


public class PruebaVector20 {
 
    private Scanner teclado;
    private String[] productos;
    private float[] precios;

    public void cargar() {
        teclado = new Scanner(System.in);
        productos = new String[5];
        precios = new float[5];

        for (int f = 0; f < productos.length; f++) {
            System.out.print("Ingrese el nombre del producto: ");
            productos[f] = teclado.next();
            System.out.print("Ingrese el precio: ");
            precios[f] = teclado.nextFloat();
        }
    }

    public void menorPrecio() {
        float menor = precios[0];
        int pos = 0;

        for (int f = 1; f < precios.length; f++) {
            if (precios[f] < menor) {
                menor = precios[f];
                pos = f;
            }
        }

        System.out.println("El producto más barato es: " + productos[pos]);
        System.out.println("Precio: " + menor);
    }

    public static void main(String[] args) {
        PruebaVector20 pv = new PruebaVector20();
        pv.cargar();
        pv.menorPrecio();
    }
}
