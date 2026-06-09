 /*Ejercicio 2. Invertir una secuencia de números
Solicita al usuario que introduzca diez números enteros.
Los números deberán almacenarse en una pila enlazada.
Posteriormente, extrae todos los elementos y muéstralos por pantalla.
Objetivo: Comprobar experimentalmente el funcionamiento LIFO (Last In First Out).
Ejemplo:  Entrada: 5 8 2 7 - Salida: 7 2 8 5

*/
package ejercicios;

import java.util.Scanner;

public class InvertirNumeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pila pila = new Pila();

        System.out.println("Introduce 10 números:");
        for (int i = 0; i < 10; i++) {
            pila.insertar(sc.nextInt());
        }

        System.out.println("Salida invertida:");
        while (!pila.estaVacia()) {
            System.out.print(pila.extraer() + " ");
            
            sc.close();
        }
    }
}
