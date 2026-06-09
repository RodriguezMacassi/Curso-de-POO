 //Tema 15. Métodos
//10. Crea una clase que permita introducir varios números hasta escribir 0. 
//Debe tener un método que reciba un número como parámetro y muestre si es positivo, negativo o cero.
package ejercicios;

import java.util.Scanner;

public class Tema15 {

    // Método que recibe un número y muestra si es positivo, negativo o cero
    public void evaluarNumero(int numero) {
        if (numero > 0) {
            System.out.println(numero + " es positivo.");
        } else if (numero < 0) {
            System.out.println(numero + " es negativo.");
        } else {
            System.out.println(numero + " es cero.");
        }
    }

    public static void main(String[] args) {
        Tema15 programa = new Tema15();

        // Usamos try‑with‑resources para evitar fugas de recursos
        try (Scanner sc = new Scanner(System.in)) {
            int numero;

            System.out.println("Introduce varios números (0 para finalizar):");

            do {
                System.out.print("Número: ");
                numero = sc.nextInt();

                if (numero != 0) {
                    programa.evaluarNumero(numero);
                }

            } while (numero != 0);

            System.out.println("Programa finalizado.");
        }
    }
}
