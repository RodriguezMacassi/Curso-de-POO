//Condicional simple y compuesta
//2. Solicita la edad de una persona y el precio de una entrada. 
//Si es menor de 18 años, aplica un descuento del 30 %. Si no, muestra el precio sin descuento.
package ejercicios;

import java.util.Scanner;

public class Tema7 {
    public static void main(String[] args) {
    	
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Edad: ");
        int edad = sc.nextInt();
        System.out.print("Precio entrada: ");
        double precio = sc.nextDouble();

        if (edad < 18) {
            precio *= 0.7;
            System.out.println("Precio de Entrada con descuento: " + precio);
        } else {
            System.out.println("Precio de Entrada  sin descuento: " + precio);
            
            sc.close();
        }
    }
}
