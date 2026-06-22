 /*Mostrar fecha de última modificación de archivos y carpetas (recursivo)*/
package Ejercicio4_4;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Ejercicio4_4 {

    // Variables globales para contar archivos y carpetas
    static int totalArchivos = 0;
    static int totalCarpetas = 0;

    // Método recursivo para mostrar jerarquía y fechas
    public static int mostrarJerarquia(File directorio, int nivel) {
        if (directorio == null || !directorio.isDirectory()) {
            return nivel;
        }

        // Contar carpeta actual
        totalCarpetas++;

        // Formatear fecha de última modificación
        String fecha = formatearFecha(directorio.lastModified());

        // Imprimir el nombre del directorio con sangría según el nivel
        for (int i = 0; i < nivel; i++) {
            System.out.print("│   ");
        }
        System.out.println("📁 " + directorio.getName() + " (Última modificación: " + fecha + ")");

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
                    // Contar archivo y mostrar fecha
                    totalArchivos++;
                    String fechaArchivo = formatearFecha(archivo.lastModified());

                    for (int i = 0; i < nivel + 1; i++) {
                        System.out.print("│   ");
                    }
                    System.out.println("📄 " + archivo.getName() + " (Última modificación: " + fechaArchivo + ")");
                }
            }
        }

        return maxProfundidad;
    }

    // Método auxiliar para formatear la fecha
    public static String formatearFecha(long milisegundos) {
        Date fecha = new Date(milisegundos);
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        return formato.format(fecha);
    }

    public static void main(String[] args) {
        // Ruta raíz (ajústala según tu sistema)
        File raiz = new File("C:\\Users\\Imp_06 - Tarde\\Desktop\\Projectos de Java");

        System.out.println("📂 Árbol de directorios con fechas:\n");
        int profundidad = mostrarJerarquia(raiz, 0);

        System.out.println("\n📁 Profundidad máxima: " + profundidad + " niveles");
        System.out.println("📦 Total de carpetas: " + totalCarpetas);
        System.out.println("📄 Total de archivos: " + totalArchivos);
    }
}
/*Explicación del funcionamiento
Se usa recursividad para recorrer cada carpeta y archivo.

El método lastModified() devuelve la fecha en milisegundos desde 1970.

Se convierte a formato legible con SimpleDateFormat.

Se imprime la jerarquía con sangrías y las fechas correspondientes.

Al final, se muestra la profundidad máxima, el total de carpetas y el total de archivos.

💡 Ejemplo de salida
Código
📂 Árbol de directorios con fechas:

📁 Projectos de Java (Última modificación: 17/06/2026 18:15:42)
│   📁 Nivel1 (Última modificación: 17/06/2026 18:10:21)
│   │   📄 ejemplo.txt (Última modificación: 16/06/2026 09:32:10)
│   │   📄 datos.csv (Última modificación: 15/06/2026 11:45:00)

📁 Profundidad máxima: 10 niveles
📦 Total de carpetas: 10
📄 Total de archivos: 2
🧠 Validación
Si el programa muestra 10 niveles, tu estructura tiene efectivamente 10 carpetas anidadas.

Las fechas se corresponden con las últimas modificaciones registradas por el sistema operativo.*/