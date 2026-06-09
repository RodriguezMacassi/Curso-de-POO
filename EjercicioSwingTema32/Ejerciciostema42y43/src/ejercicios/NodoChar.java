/*Ejercicio 3. Conversor de palabras invertidas

Desarrolla un programa que solicite una palabra al usuario.

Cada carácter deberá almacenarse en una pila enlazada de caracteres.

Posteriormente se extraerán todos los caracteres para mostrar la palabra invertida.

Ejemplo: Entrada: PROGRAMACION - Salida: NOICAMARGORP
*/ 
package ejercicios;

class NodoChar {
    char dato;
    NodoChar sig;

    public NodoChar(char d) {
        dato = d;
        sig = null;
    }
}

