/*5. Utilizando la clase File de Java, desarrolla un programa recursivo que recorra un directorio y muestre:

· El nombre de cada archivo.

· El nombre de cada subdirectorio.

· El nivel de profundidad de cada elemento.

Ejemplo de salida:

Directorio: Documentos Archivo: examen.pdf Archivo: notas.docx Directorio: Fotos Archivo: verano.jpg

Ampliación:

Mostrar también:

· Número total de archivos.

· Número total de carpetas.

Este ejercicio está inspirado en el segundo problema resuelto del tema.*/
package Ejercicio5;
import java.io.File;

public class RecorrerDirectorioRecursivo {

    private static int totalArchivos = 0;
    private static int totalCarpetas = 0;

    public static void main(String[] args) {
        // Cambia esta ruta por la que quieras analizar
        String ruta =  "C:\\Users\\Imp_06 - Tarde\\Desktop";
        File directorio = new File(ruta);

        if (directorio.exists() && directorio.isDirectory()) {
            recorrer(directorio, 0);
            System.out.println("\nNúmero total de archivos: " + totalArchivos);
            System.out.println("Número total de carpetas: " + totalCarpetas);
        } else {
            System.out.println("La ruta especificada no es válida o no es un directorio.");
        }
    }

    // Método recursivo
    public static void recorrer(File dir, int nivel) {
        // Mostrar el nombre del directorio y su nivel
        System.out.println(" ".repeat(nivel * 2) + "Directorio: " + dir.getName() + " (nivel " + nivel + ")");
        totalCarpetas++;

        File[] elementos = dir.listFiles();
        if (elementos != null) {
            for (File elemento : elementos) {
                if (elemento.isDirectory()) {
                    // Llamada recursiva: se profundiza un nivel más
                    recorrer(elemento, nivel + 1);
                } else {
                    System.out.println(" ".repeat((nivel + 1) * 2) + "Archivo: " + elemento.getName() + " (nivel " + (nivel + 1) + ")");
                    totalArchivos++;
                }
            }
        }
    }
}
/*Cómo funciona la recursividad aquí
El método recorrer() se llama a sí mismo cada vez que encuentra un subdirectorio.

Cada llamada recursiva aumenta el nivel (nivel + 1), lo que permite saber la profundidad.

Cuando ya no hay más subdirectorios, la recursión retrocede (vuelve al nivel anterior).

🧠 Ejemplo de salida
Código
Directorio: Documentos (nivel 0)
  Archivo: examen.pdf (nivel 1)
  Archivo: notas.docx (nivel 1)
  Directorio: Fotos (nivel 1)
    Archivo: verano.jpg (nivel 2)

Número total de archivos: 3
Número total de carpetas: 2
Este patrón —llamarse a sí mismo para procesar subdirectorios— es un ejemplo clásico de recursividad estructural, 
muy útil para recorrer árboles o jerarquías como las del sistema de archivos.*/
