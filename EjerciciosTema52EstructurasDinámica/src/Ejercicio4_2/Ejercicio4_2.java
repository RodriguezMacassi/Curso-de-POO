/*Contar archivos y carpetas en un árbol de directorios (recursivo)*/

 package Ejercicio4_2;
import java.io.File;

public class Ejercicio4_2 {

    // Variables globales para contar archivos y carpetas
    static int totalArchivos = 0;
    static int totalCarpetas = 0;

    // Método recursivo para mostrar jerarquía y contar elementos
    public static int mostrarJerarquia(File directorio, int nivel) {
        if (directorio == null || !directorio.isDirectory()) {
            return nivel;
        }

        // Contar carpeta actual
        totalCarpetas++;

        // Imprimir el nombre del directorio con sangría según el nivel
        for (int i = 0; i < nivel; i++) {
            System.out.print("│   ");
        }
        System.out.println("├── " + directorio.getName());

        int maxProfundidad = nivel + 1;
        File[] archivos = directorio.listFiles();

        if (archivos != null) {
            for (File archivo : archivos) {
                if (archivo.isDirectory()) {
                    int profundidadSub = mostrarJerarquia(archivo, nivel + 1);
                    if (profundidadSub > maxProfundidad) {
                        maxProfundidad = profundidadSub;
                    }
                } else {
                    // Contar archivo
                    totalArchivos++;
                    for (int i = 0; i < nivel + 1; i++) {
                        System.out.print("│   ");
                    }
                    System.out.println("📄 " + archivo.getName());
                }
            }
        }

        return maxProfundidad;
    }

    public static void main(String[] args) {
        // Ruta raíz (ajústala según tu sistema)
        File raiz = new File("C:\\Users\\Imp_06 - Tarde\\Desktop\\Projectos de Java");

        System.out.println("📂 Árbol de directorios:\n");
        int profundidad = mostrarJerarquia(raiz, 0);

        System.out.println("\n📁 Profundidad máxima: " + profundidad + " niveles");
        System.out.println("📦 Total de carpetas: " + totalCarpetas);
        System.out.println("📄 Total de archivos: " + totalArchivos);
    }
}
/*Explicación del funcionamiento
Se usa recursividad para recorrer cada carpeta y archivo.

Se mantienen dos contadores globales:

totalCarpetas → incrementa cada vez que se entra en un directorio.

totalArchivos → incrementa cada vez que se encuentra un archivo.

El método mostrarJerarquia() imprime la estructura jerárquica con sangrías y símbolos.

Al final, se muestra la profundidad máxima, el total de carpetas y el total de archivos.

💡 Ejemplo de salida
Código
📂 Árbol de directorios:

├── Projectos de Java
│   ├── Nivel1
│   │   ├── Nivel2
│   │   │   ├── Nivel3
│   │   │   │   ├── Nivel4
│   │   │   │   │   ├── Nivel5
│   │   │   │   │   │   ├── Nivel6
│   │   │   │   │   │   │   ├── Nivel7
│   │   │   │   │   │   │   │   ├── Nivel8
│   │   │   │   │   │   │   │   │   ├── Nivel9
│   │   │   │   │   │   │   │   │   │   ├── Nivel10
│   │   │   │   │   │   │   │   │   │   │   📄 ejemplo.txt

📁 Profundidad máxima: 10 niveles
📦 Total de carpetas: 10
📄 Total de archivos: 1
🧠 Validación
Si el programa muestra 10 niveles, significa que tu estructura tiene efectivamente 10 carpetas anidadas.

Los contadores finales confirman cuántos archivos y carpetas hay en total.*/