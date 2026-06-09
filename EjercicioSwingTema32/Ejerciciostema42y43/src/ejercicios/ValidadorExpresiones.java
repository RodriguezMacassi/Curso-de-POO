/*Ejercicio 5. Verificador avanzado de expresiones matemáticas

Partiendo del programa estudiado en el tema 43, crea una aplicación Swing que:

1.	Permita introducir una expresión matemática.
2.	Compruebe el balanceo de:
a.	Paréntesis ()
b.	Corchetes []
c.	Llaves {}
3.	Muestre, además:
a.	Número de aperturas encontradas.
b.	Número de cierres encontrados.
c.	Posición aproximada donde se detectó el error, si existe.

Ejemplos: Correcta: (2+[3*5]-{4/2}) - Incorrecta: (2+[3*5}-{4/2})

Salida: Error en la posición 8. Se esperaba ] y se encontró }.
*/
package ejercicios;

class ValidadorExpresiones {

    public static String validar(String exp) {
        PilaChar pila = new PilaChar();
        int aperturas = 0, cierres = 0;

        for (int i = 0; i < exp.length(); i++) {
            char c = exp.charAt(i);

            if (c == '(' || c == '[' || c == '{') {
                pila.push(c);
                aperturas++;
            }

            if (c == ')' || c == ']' || c == '}') {
                cierres++;
                if (pila.vacia()) {
                    return "Error en posición " + i + ". Sobrante: " + c;
                }

                char cima = pila.pop();
                if (!coinciden(cima, c)) {
                    return "Error en posición " + i + ". Se esperaba " +
                           esperado(cima) + " y se encontró " + c;
                }
            }
        }

        if (!pila.vacia()) {
            return "Error: faltan cierres.";
        }

        return "Correcta. Aperturas: " + aperturas + " | Cierres: " + cierres;
    }

    private static boolean coinciden(char a, char b) {
        return (a == '(' && b == ')') ||
               (a == '[' && b == ']') ||
               (a == '{' && b == '}');
    }

    private static char esperado(char a) {
        if (a == '(') return ')';
        if (a == '[') return ']';
        return '}';
    }
}
