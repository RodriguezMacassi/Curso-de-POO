/*Calcular el tamaño total de los archivos en un árbol de directorios (recursivo)*/
package Ejercicio4_3;
import java.io.File;

public class Ejercicio4_3 {

    // Variables globales para contar archivos, carpetas y tamaño total
    static int totalArchivos = 0;
    static int totalCarpetas = 0;
    static long tamañoTotal = 0;

    // Método recursivo para mostrar jerarquía y calcular tamaño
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
                    // Contar archivo y sumar tamaño
                    totalArchivos++;
                    tamañoTotal += archivo.length(); // tamaño en bytes

                    for (int i = 0; i < nivel + 1; i++) {
                        System.out.print("│   ");
                    }
                    System.out.println("📄 " + archivo.getName() + " (" + archivo.length() + " bytes)");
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

        // Convertir tamaño total a MB
        double tamañoMB = tamañoTotal / (1024.0 * 1024.0);

        System.out.println("\n📁 Profundidad máxima: " + profundidad + " niveles");
        System.out.println("📦 Total de carpetas: " + totalCarpetas);
        System.out.println("📄 Total de archivos: " + totalArchivos);
        System.out.printf("💾 Tamaño total: %.2f MB (%d bytes)%n", tamañoMB, tamañoTotal);
    }
}
/*Explicación del funcionamiento
Se usa recursividad para recorrer cada carpeta y archivo.

Se acumula el tamaño de cada archivo con archivo.length().

Se muestran los nombres y tamaños individuales.

Al final, se calcula el tamaño total en bytes y se convierte a MB.

El caso base ocurre cuando el archivo no es un directorio.

💡 Ejemplo de salida
Código
📂 Árbol de directorios:

├── Projectos de Java
│   ├── Nivel1
│   │   ├── Nivel2
│   │   │   ├── Nivel3
│   │   │   │   📄 ejemplo.txt (2048 bytes)
│   │   │   │   📄 datos.csv (10240 bytes)

📁 Profundidad máxima: 10 niveles
📦 Total de carpetas: 10
📄 Total de archivos: 2
💾 Tamaño total: 0.01 MB (12288 bytes)
🧠 Validación
Si el programa muestra 10 niveles, tu estructura tiene efectivamente 10 carpetas anidadas.

El tamaño total se calcula correctamente sumando todos los archivos dentro del árbol.*/
