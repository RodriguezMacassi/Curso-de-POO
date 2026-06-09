/* 1. Desarrollar un programa que pida el ingreso del precio de un artículo y la cantidad que lleva el cliente.
 *  Mostrar lo que debe abonar el comprador.*/
package ejercicios;
import java.util.Scanner;


public class Tema6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el precio del artículo: ");
        double precio = sc.nextDouble();

        System.out.print("Ingrese la cantidad que lleva el cliente: ");
        int cantidad = sc.nextInt();

        double total = precio * cantidad;

        System.out.println("El comprador debe abonar: " + total + " €");
        
        sc.close();
    }
}
