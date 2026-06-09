package ejercicios;

import java.util.Scanner;

public class Ejercicio8ProductoMasCaro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
 
		        Scanner sc = new Scanner(System.in);

		        String nombreMax = "";
		        double precioMax = -1;

		        for (int i = 1; i <= 3; i++) {
		            System.out.print("Producto " + i + ": ");
		            String nombre = sc.next();

		            System.out.print("Precio: ");
		            double precio = sc.nextDouble();

		            if (precio > precioMax) {
		                precioMax = precio;
		                nombreMax = nombre;
		            }
		        }

		        System.out.println("Producto más caro: " + nombreMax);
		        
		        sc.close();
		    }
		}