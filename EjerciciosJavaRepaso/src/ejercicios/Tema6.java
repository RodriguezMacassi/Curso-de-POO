//Realiza un programa que pida el precio de tres productos y calcule el total de la compra, 
//el IVA del 21 % y el importe final.
 package ejercicios;

import java.util.Scanner;

public class Tema6 {
    public static void main(String[] args) {
    	
        Scanner sc = new Scanner(System.in);
        
        double producto1, producto2, producto3, total, iva, finalTotal;

        System.out.print("Precio del producto 1: ");
        producto1 = sc.nextDouble();
        System.out.print("Precio del producto 2: ");
        producto2= sc.nextDouble();
        System.out.print("Precio del producto 3: ");
        producto3 = sc.nextDouble();

        total =  producto1+  producto2 +  producto3;
        iva = total * 0.21;
        finalTotal = total + iva;

        System.out.println("Total Compra sin IVA: " + total);
        System.out.println("Suma el IVA (21%): " + iva);
        System.out.println("Importe final con IVA: " + finalTotal);

        sc.close(); // 👈 Cierra el Scanner
    }
}
