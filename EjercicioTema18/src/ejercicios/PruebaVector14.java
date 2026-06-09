//Ciudades y temperaturas (mostrar las frías)
package ejercicios;

import java.util.Scanner;


public class PruebaVector14 {
 
 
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

    public void ciudadesFrias() {
        System.out.println("Ciudades con temperatura menor a 10°:");
        for (int f = 0; f < ciudades.length; f++) {
            if (temperaturas[f] < 10) {
                System.out.println(ciudades[f] + " (" + temperaturas[f] + "°)");
            }
        }
    }

    public static void main(String[] args) {
        PruebaVector14 pv = new PruebaVector14();
        pv.cargar();
        pv.ciudadesFrias();
    }
}
