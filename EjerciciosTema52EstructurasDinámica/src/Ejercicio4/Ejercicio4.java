/*— Profundidad máxima de un árbol de directorios (recursivo)
 * 4. Utilizando la clase File de Java, desarrolla un programa recursivo que determine la profundidad máxima de un árbol de directorios.

Ejemplo

Documentos 
├── Trabajo
│      └── Proyectos 
│              └── Java
└── Fotos

Resultado: Profundidad máxima: 4 niveles*/
package Ejercicio4;
import java.io.File;

public class Ejercicio4 {

    // Método recursivo para calcular la profundidad máxima
    public static int profundidadMaxima(File directorio) {
        if (directorio == null || !directorio.isDirectory()) {
            return 0; // caso base: no es un directorio
        }

        int maxProfundidad = 1; // nivel actual
        File[] archivos = directorio.listFiles();

        if (archivos != null) {
            for (File archivo : archivos) {
                if (archivo.isDirectory()) {
                    int profundidadSub = 1 + profundidadMaxima(archivo);
                    if (profundidadSub > maxProfundidad) {
                        maxProfundidad = profundidadSub;
                    }
                }
            }
        }

        return maxProfundidad;
    }

    public static void main(String[] args) {
        // Ruta de ejemplo (puedes cambiarla por cualquier carpeta existente)
        File raiz = new File("C:\\Users\\Imp_06 - Tarde\\Desktop\\Projectos de Java");

        int profundidad = profundidadMaxima(raiz);
        System.out.println("📁 Profundidad máxima: " + profundidad + " niveles");
    }
}

/*Explicación del funcionamiento
Se usa la clase File para acceder al sistema de archivos.

El método profundidadMaxima():

Comprueba si el objeto es un directorio.

Recorre cada subdirectorio y llama recursivamente al método.

Calcula la profundidad máxima sumando 1 por cada nivel.

El caso base ocurre cuando el archivo no es un directorio o es null.

💡 Ejemplo de salida
Código

Profundidad máxima: 4 niveles
Para el árbol:

Código
Documentos
├── Trabajo
│   └── Proyectos
│       └── Java
└── Fotos
Conceptos clave
Recursividad: cada llamada analiza un subdirectorio.

Clase File: permite listar archivos y carpetas con listFiles().

Caso base: cuando no hay más subdirectorios que recorrer.*/
/*Explicación del funcionamiento
1️⃣ Estructura general
El programa define un método recursivo profundidadMaxima(File directorio) que:

Recibe un objeto File (una carpeta).

Comprueba si es un directorio válido.

Recorre todos los subdirectorios y calcula la profundidad máxima.

2️⃣ Caso base
java
if (directorio == null || !directorio.isDirectory()) {
    return 0;
}
Cuando el archivo no es un directorio o es null, la recursión termina.
Este es el caso base que evita llamadas infinitas.

 Lógica recursiva
java
int profundidadSub = 1 + profundidadMaxima(archivo);

Cada vez que se encuentra un subdirectorio, se suma 1 al nivel actual y se llama nuevamente al método.
Así se acumulan los niveles hasta llegar al más profundo.

Comparación de profundidades

if (profundidadSub > maxProfundidad) {
    maxProfundidad = profundidadSub;
}
Se guarda el valor más alto encontrado entre todos los subdirectorios.

Resultado final

El método devuelve el número total de niveles desde la carpeta raíz hasta el último subdirectorio.

Validación del resultado (10 niveles)
Para validar que tu carpeta "C:\\Users\\Imp_06 - Tarde\\Desktop\\Projectos de Java" tiene 10 niveles, el programa recorre todas las subcarpetas dentro de ella y cuenta cuántas veces se profundiza.

Por ejemplo, si la estructura es:

Código
Projectos de Java
└── Nivel1
    └── Nivel2
        └── Nivel3
            └── Nivel4
                └── Nivel5
                    └── Nivel6
                        └── Nivel7
                            └── Nivel8
                                └── Nivel9
                                    └── Nivel10
El método recursivo se llamará 10 veces, y el resultado será:

Código
📁Profundidad máxima: 10 niveles

Cómo comprobarlo manualmente
Abre el directorio raíz en el Explorador de archivos.

Entra sucesivamente en cada subcarpeta hasta llegar al último nivel.

Cuenta cuántas carpetas has atravesado desde la raíz: ese número debe coincidir con el resultado del programa.

Conclusión
El programa:

Usa correctamente la clase File.

Implementa recursividad pura.

Calcula la profundidad máxima de forma eficiente.

Devuelve el resultado esperado (10 niveles en tu caso).

✅ Validación: Si el programa imprime

Código
📁 Profundidad máxima: 10 niveles

entonces la estructura del árbol de directorios tiene efectivamente 10 niveles de profundidad.*/