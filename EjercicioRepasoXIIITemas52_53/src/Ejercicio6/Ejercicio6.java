/*Recorrer directorios recursivamente
 * 6. Desarrolla un programa Java que reciba por teclado una ruta delsistema y recorra recursivamente todos sus directorios ysubdirectorios.El programa deberá mostrar los archivos encontrados e indicar alfinal 
 * cuántos archivos y cuántas carpetas se han procesado
 * */
package Ejercicio6;

import java.io.File;
import java.util.Scanner;

public class Ejercicio6 {

    static int archivos = 0;
    static int carpetas = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce una ruta: ");
        String ruta = sc.nextLine();

        File f = new File(ruta);

        if (!f.exists()) {
            System.out.println("Ruta no válida");
            return;
        }

        recorrer(f);

        System.out.println("\nTotal archivos: " + archivos);
        System.out.println("Total carpetas: " + carpetas);
    }

    public static void recorrer(File f) {
        if (f.isFile()) {
            System.out.println("Archivo: " + f.getAbsolutePath());
            archivos++;
        } else {
            System.out.println("Carpeta: " + f.getAbsolutePath());
            carpetas++;

            File[] lista = f.listFiles();
            if (lista != null) {
                for (File x : lista) {
                    recorrer(x);
                    
                   
                }
            }
        }
    }
}

