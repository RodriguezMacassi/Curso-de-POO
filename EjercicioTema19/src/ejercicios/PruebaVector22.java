//Ciudad con mayor temperatura
package ejercicios;

import java.util.Scanner;

public class PruebaVector22 {
  
    private Scanner teclado;
    private String[] ciudades;
    private int[] temperaturas;

    public void cargar() {
        teclado = new Scanner(System.in);
        ciudades = new String[5];
        temperaturas = new int[5];

        for (int f = 0; f < ciudades.length; f++) {
            System.out.print("Ingrese ciudad: ");
            ciudades[f] = teclado.next();
            System.out.print("Ingrese temperatura: ");
            temperaturas[f] = teclado.nextInt();
        }
    }

    public void mayorTemperatura() {
        int mayor = temperaturas[0];
        int pos = 0;

        for (int f = 1; f < temperaturas.length; f++) {
            if (temperaturas[f] > mayor) {
                mayor = temperaturas[f];
                pos = f;
            }
        }

        System.out.println("La ciudad con mayor temperatura es: " + ciudades[pos]);
        System.out.println("Temperatura: " + mayor + "°");
    }

    public static void main(String[] args) {
        PruebaVector22 pv = new PruebaVector22();
        pv.cargar();
        pv.mayorTemperatura();
    }
}

