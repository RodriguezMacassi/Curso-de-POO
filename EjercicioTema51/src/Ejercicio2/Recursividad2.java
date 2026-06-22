/*Problema 2:
Recorrer un árbol de directorios en forma recursiva.
 */
 package Ejercicio2;

import java.io.File;

public class Recursividad2 {

    public void leer(String inicio, String altura) {
        File ar = new File(inicio);
        String[] dir = ar.list();

        // Evita NullPointerException si el directorio no existe o no se puede leer
        if (dir == null) {
            System.out.println(altura + "[No se puede acceder a: " + inicio + "]");
            return;
        }

        for (int f = 0; f < dir.length; f++) {
            File ar2 = new File(inicio + File.separator + dir[f]);

            if (ar2.isFile()) {
                System.out.println(altura + dir[f]);
            }

            if (ar2.isDirectory()) {
                System.out.println(altura + "Directorio: " + dir[f].toUpperCase());
                leer(ar2.getAbsolutePath(), altura + " ");
            }
        }
    }

    public static void main(String[] arguments) {
        Recursividad2 rec = new Recursividad2();
        rec.leer("C:\\Users\\Imp_06 - Tarde\\Downloads","");
    }
}
/*
 * Aquí ocurre la recursión: el método leer se llama a sí mismo, pero ahora con la ruta de la subcarpeta.
Así el programa “entra” dentro de cada carpeta y repite el proceso.

La variable altura sirve para la indentación  
Cada vez que entra en una subcarpeta, se añade un espacio " " a altura, para que los nombres aparezcan más sangrados y se vea la jerarquía.

🧠 En resumen
El método leer se llama a sí mismo cada vez que encuentra una carpeta.

Eso permite recorrer todas las carpetas y archivos, sin usar bucles anidados.

La recursión termina cuando llega a una carpeta sin subcarpetas (caso base).

Ejemplo visual simplificado
Supón que tienes esta estructura:

Código
eclipse
 ├── carpeta1
 │    ├── archivoA.txt
 │    └── archivoB.txt
 └── carpeta2
      └── subcarpeta
           └── archivoC.txt
El programa imprimirá algo así:

Código
Directorio: CARPETA1
 archivoA.txt
 archivoB.txt
Directorio: CARPETA2
  Directorio: SUBCARPETA
   archivoC.txt
   */
