package ejercicios;

import java.util.Scanner;

public class Ejercicio2ConsumoElectrico {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Scanner sc = new Scanner(System.in);
  

        System.out.print("Consumo mensual (kWh): ");
        
        double consumo = sc.nextDouble();

        if (consumo > 300)
            System.out.println("Consumo elevado");
        else
            System.out.println("Consumo normal");
        
        sc.close();
    
    }
}
 
  