package Ejercicio5_2;
import java.io.File;
import java.text.SimpleDateFormat;

public class Ejercicio5_2 {

    private static int totalArchivos = 0;
    private static int totalCarpetas = 0;

    public static void main(String[] args) {
        // Cambia la ruta por la que quieras analizar
        String ruta = "C:\\\\Users\\\\Imp_06 - Tarde\\\\Desktop";
        File directorio = new File(ruta);

        if (directorio.exists() && directorio.isDirectory()) {
            recorrerDirectorio(directorio, 0);
            System.out.println("\nNúmero total de archivos: " + totalArchivos);
            System.out.println("Número total de carpetas: " + totalCarpetas);
        } else {
            System.out.println("La ruta especificada no es válida o no es un directorio.");
        }
    }

    // Método recursivo para recorrer el directorio
    public static void recorrerDirectorio(File dir, int nivel) {
        System.out.println(" ".repeat(nivel * 2) + "Directorio: " + dir.getName() + " (nivel " + nivel + ")");
        totalCarpetas++;

        File[] elementos = dir.listFiles();
        if (elementos != null) {
            for (File elemento : elementos) {
                if (elemento.isDirectory()) {
                    // Llamada recursiva para subdirectorios
                    recorrerDirectorio(elemento, nivel + 1);
                } else {
                    // Mostrar información del archivo
                    String fecha = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(elemento.lastModified());
                    System.out.println(" ".repeat((nivel + 1) * 2) + "Archivo: " + elemento.getName() +
                            " | Tamaño: " + elemento.length() + " bytes | Última modificación: " + fecha +
                            " (nivel " + (nivel + 1) + ")");
                    totalArchivos++;
                }
            }
        }
    }
}
/*Explicación del funcionamiento
Usa recursividad: el método recorrerDirectorio() se llama a sí mismo cada vez que encuentra una carpeta.

El parámetro nivel indica la profundidad y se usa para indentar la salida.

Se cuentan archivos y carpetas con variables globales.

Se muestra información adicional de cada archivo (tamaño y fecha).

💡 Ejemplo de salida
Código
Directorio: Documentos (nivel 0)
  Archivo: examen.pdf | Tamaño: 24567 bytes | Última modificación: 15/06/2026 10:32:45 (nivel 1)
  Archivo: notas.docx | Tamaño: 12800 bytes | Última modificación: 14/06/2026 09:12:10 (nivel 1)
  Directorio: Fotos (nivel 1)
    Archivo: verano.jpg | Tamaño: 345678 bytes | Última modificación: 10/06/2026 18:45:22 (nivel 2)

Número total de archivos: 3
Número total de carpetas: 2*/