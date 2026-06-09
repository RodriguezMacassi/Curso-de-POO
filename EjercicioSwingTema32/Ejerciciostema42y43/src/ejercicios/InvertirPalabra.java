package ejercicios;

import java.util.Scanner;

public class InvertirPalabra {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PilaChar pila = new PilaChar();

        System.out.print("Palabra: ");
        String palabra = sc.nextLine();

        for (char c : palabra.toCharArray()) {
            pila.push(c);
        }

        System.out.print("Invertida: ");
        while (!pila.vacia()) {
            System.out.print(pila.pop());
            
            sc.close();
        }
    }
}
