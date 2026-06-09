package ejercicios;
import java.util.Scanner;

public class EjercicioTema24_1 {
	 
 
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        String[] nombres = new String[4];
	        int[][] sueldos = new int[4][3];
	        int[] acumulados = new int[4];

	        // a) Cargar nombres y sueldos
	        System.out.println("Carga de empleados y sus sueldos:");

	        for (int i = 0; i < 4; i++) {
	            System.out.print("Ingrese nombre del empleado " + (i + 1) + ": ");
	            nombres[i] = sc.next();

	            System.out.println("Ingrese los 3 sueldos de " + nombres[i] + ":");
	            for (int j = 0; j < 3; j++) {
	                System.out.print("Mes " + (j + 1) + ": ");
	                sueldos[i][j] = sc.nextInt();
	            }
	        }

	        // b) Vector de acumulados
	        for (int i = 0; i < 4; i++) {
	            int suma = 0;
	            for (int j = 0; j < 3; j++) {
	                suma += sueldos[i][j];
	            }
	            acumulados[i] = suma;
	        }

	        // c) Total pagado en sueldos
	        int totalGeneral = 0;
	        for (int i = 0; i < 4; i++) {
	            totalGeneral += acumulados[i];
	        }

	        System.out.println("\nTotal pagado en sueldos en los últimos 3 meses: " + totalGeneral);

	        // d) Empleado con mayor ingreso acumulado
	        int mayor = acumulados[0];
	        String nombreMayor = nombres[0];

	        for (int i = 1; i < 4; i++) {
	            if (acumulados[i] > mayor) {
	                mayor = acumulados[i];
	                nombreMayor = nombres[i];
	            }
	        }

	        System.out.println("\nEmpleado con mayor ingreso acumulado:");
	        System.out.println(nombreMayor + " con un total de " + mayor);

	        sc.close();
	    }
	}
