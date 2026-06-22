/*Mostrar el archivo más reciente y el más antiguo (recursivo)*/
package Ejercicio4_5;
 
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Ejercicio4_5 {

    static int totalArchivos = 0;
    static int totalCarpetas = 0;
    static File archivoMasReciente = null;
    static File archivoMasAntiguo = null;

    // Método recursivo para recorrer el árbol y encontrar fechas extremas
    public static int mostrarJerarquia(File directorio, int nivel) {
        if (directorio == null || !directorio.isDirectory()) {
            return nivel;
        }

        totalCarpetas++;

        // Imprimir carpeta con sangría
        for (int i = 0; i < nivel; i++) {
            System.out.print("│   ");
        }
        System.out.println("📁 " + directorio.getName());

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
                    totalArchivos++;
                    long fechaMod = archivo.lastModified();

                    // Inicializar o comparar fechas
                    if (archivoMasReciente == null || fechaMod > archivoMasReciente.lastModified()) {
                        archivoMasReciente = archivo;
                    }
                    if (archivoMasAntiguo == null || fechaMod < archivoMasAntiguo.lastModified()) {
                        archivoMasAntiguo = archivo;
                    }

                    for (int i = 0; i < nivel + 1; i++) {
                        System.out.print("│   ");
                    }
                    System.out.println("📄 " + archivo.getName() + " (" + formatearFecha(fechaMod) + ")");
                }
            }
        }

        return maxProfundidad;
    }

    // Método auxiliar para formatear fechas
    public static String formatearFecha(long milisegundos) {
        Date fecha = new Date(milisegundos);
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        return formato.format(fecha);
    }

    public static void main(String[] args) {
        File raiz = new File("C:\\Users\\Imp_06 - Tarde\\Desktop\\Projectos de Java");

        System.out.println("📂 Árbol de directorios con fechas:\n");
        int profundidad = mostrarJerarquia(raiz, 0);

        System.out.println("\n📁 Profundidad máxima: " + profundidad + " niveles");
        System.out.println("📦 Total de carpetas: " + totalCarpetas);
        System.out.println("📄 Total de archivos: " + totalArchivos);

        if (archivoMasReciente != null && archivoMasAntiguo != null) {
            System.out.println("\n🕒 Archivo más reciente: " + archivoMasReciente.getName() +
                               " (" + formatearFecha(archivoMasReciente.lastModified()) + ")");
            System.out.println("⌛ Archivo más antiguo: " + archivoMasAntiguo.getName() +
                               " (" + formatearFecha(archivoMasAntiguo.lastModified()) + ")");
        } else {
            System.out.println("\n⚠️ No se encontraron archivos en el directorio.");
        }
    }
}
/*Explicación del funcionamiento
Se usa recursividad para recorrer todas las carpetas y archivos.

Se comparan las fechas de modificación con lastModified():

Si una fecha es mayor → archivo más reciente.

Si una fecha es menor → archivo más antiguo.

Se imprimen las fechas formateadas con SimpleDateFormat.

Al final se muestran los resultados globales.

💡 Ejemplo de salida
Código
📂 Árbol de directorios con fechas:

📁 Projectos de Java
│   📁 Nivel1
│   │   📄 ejemplo.txt (16/06/2026 09:32:10)
│   │   📄 datos.csv (15/06/2026 11:45:00)

📁 Profundidad máxima: 10 niveles
📦 Total de carpetas: 10
📄 Total de archivos: 2

🕒 Archivo más reciente: ejemplo.txt (16/06/2026 09:32:10)
⌛ Archivo más antiguo: datos.csv (15/06/2026 11:45:00)
🧠 Validación
Si el programa muestra 10 niveles, tu estructura tiene efectivamente 10 carpetas anidadas.

Las fechas se corresponden con las últimas modificaciones reales del sistema.

Este Ejercicio4_5 completa la serie de exploración de directorios del Tema 52, 
integrando recursividad, jerarquía, conteo, tamaño, fechas y comparación temporal.*/
