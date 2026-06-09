/*Ejercicio 4. Verificador de palíndromos
Utilizando una pila enlazada de caracteres, crea un programa que determine si una palabra o frase es palíndroma.

El programa deberá:
a.	Ignorar espacios.
b.	Ignorar mayúsculas y minúsculas.
c.	Comparar la cadena original con la obtenida al vaciar la pila.
Ejemplos válidos:
RECONOCER
ANITA LAVA LA TINA
DABALEARROZALAZORRAELABAD
Salida: La cadena es palíndroma.

*/

package ejercicios;
 
import java.util.Scanner;

public class Palindromo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PilaChar pila = new PilaChar();

        System.out.print("Introduce palabra o frase: ");
        String entrada = sc.nextLine();

        String limpia = entrada.replace(" ", "").toLowerCase();

        for (char c : limpia.toCharArray()) {
            pila.push(c);
        }

        String invertida = "";
        while (!pila.vacia()) {
            invertida += pila.pop();
        }

        if (limpia.equals(invertida))
            System.out.println("La cadena es palíndroma.");
        else
            System.out.println("No es palíndroma.");
        
        sc.close();
    }
}

/*¿Qué busca este ejercicio?

Demostrar que entiendes cómo usar una pila de caracteres para comparar una cadena con su versión invertida, 
aplicando el comportamiento LIFO.

Idea central

Una palabra es palíndroma si:
Se lee igual de izquierda a derecha que de derecha a izquierda.

Ejemplos:
RECONOCER
ANITA LAVA LA TINA
DABA LE ARROZ A LA ZORRA EL ABAD

¿Qué te obligan a hacer?
Ignorar espacios“ANITA LAVA LA TINA” → “ANITALAVALATINA”
Ignorar mayúsculas/minúsculas“Reconocer” → “reconocer”
Meter cada carácter en una pila enlazadaCada push() coloca el carácter en la cima.
Extraer todos los caracteresEl pop() devuelve la palabra invertida.
Comparar original vs invertidaSi son iguales → es palíndromo.

 ¿Qué concepto evalúa?

Uso de pila enlazada (no arrays).
Recorrido de cadenas.
Normalización de texto.
Comparación de cadenas.
Comprensión del comportamiento LIFO.

Explicación profesional para defenderlo

“El ejercicio utiliza una pila enlazada de caracteres para invertir una cadena.
Al insertar cada carácter en la pila y luego extraerlos, obtenemos la cadena invertida gracias al comportamiento LIFO.
Si la cadena normalizada coincide con su versión invertida, entonces es palíndroma.
El objetivo es demostrar dominio de estructuras dinámicas y manipulación de cadenas.”*/