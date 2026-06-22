/*Mostrar jerarquía y profundidad máxima de un árbol de directorios*/
package Ejercicio4_1;

import java.io.File;

public class Ejercicio4_1 {

    // Método recursivo para mostrar la jerarquía y calcular la profundidad
    public static int mostrarJerarquia(File directorio, int nivel) {
        if (directorio == null || !directorio.isDirectory()) {
            return nivel;
        }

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
    }
}
/*Explicación del funcionamiento
Se usa recursividad para recorrer cada subdirectorio.

El parámetro nivel controla la sangría visual y el conteo de profundidad.

Cada vez que se entra en un subdirectorio, se incrementa el nivel.

Se imprime la estructura jerárquica con símbolos (├──, │) para simular un árbol.

Al final, se muestra la profundidad máxima encontrada.

 Ejemplo de salida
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

📁 Profundidad máxima: 10 niveles
🧠 Validación
Si el programa imprime 10 niveles, significa que tu estructura tiene efectivamente 10 carpetas anidadas desde la raíz.

Puedes verificarlo manualmente navegando por las carpetas y contando los niveles.*/