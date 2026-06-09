package ejercicios;

import java.util.Scanner;

public class Ejercicio3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, contador = 1;
        double sueldo, gasto = 0;
        int entre100y300 = 0, masDe300 = 0;

        System.out.print("Ingrese cantidad de empleados: ");
        n = sc.nextInt();

        while (contador <= n) {
            System.out.print("Ingrese sueldo del empleado " + contador + ": ");
            sueldo = sc.nextDouble();
            
            // Validamos que el sueldo esté en el rango permitido
            if (sueldo >= 100 && sueldo <= 500) {
                gasto += sueldo;

                if (sueldo >= 100 && sueldo <= 300) {
                    entre100y300++;
                } else if (sueldo > 300) {
                    masDe300++;
                }
                contador++; // Solo incrementamos si el sueldo fue válido
            } else {
                System.out.println("Error: El sueldo debe estar entre $100 y $500. Intente de nuevo.");
            }
        }

        System.out.println("Empleados que cobran entre $100 y $300: " + entre100y300);
        System.out.println("Empleados que cobran más de $300: " + masDe300);
        System.out.println("Gasto total en sueldos: $" + gasto);
        
        sc.close(); // Siempre es buena práctica cerrar el Scanner
    }
}

	 