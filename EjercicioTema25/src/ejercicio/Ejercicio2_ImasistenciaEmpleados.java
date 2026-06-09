package ejercicio;
import java.util.Scanner;

public class  Ejercicio2_ImasistenciaEmpleados {
	  
		    private String[] nombres;
		    private int[][] diasFaltados;

		    public Ejercicio2_ImasistenciaEmpleados () {
		        nombres = new String[3];
		        diasFaltados = new int[3][];
		    }

		    public void cargar() {
		        Scanner sc = new Scanner(System.in);

		        System.out.println("Cargar empleados y sus días de inasistencia:");

		        for (int i = 0; i < 3; i++) {
		            System.out.print("\nNombre del empleado " + (i + 1) + ": ");
		            nombres[i] = sc.next();

		            System.out.print("¿Cuántos días faltó " + nombres[i] + "?: ");
		            int cantidad = sc.nextInt();

		            diasFaltados[i] = new int[cantidad];

		            for (int j = 0; j < cantidad; j++) {
		                System.out.print("Ingrese día faltado #" + (j + 1) + ": ");
		                diasFaltados[i][j] = sc.nextInt();
		                
		                sc.close();
		            }
		        }
		    }

		    public void mostrarInasistencias() {
		        System.out.println("\n--- Inasistencias por empleado ---");

		        for (int i = 0; i < 3; i++) {
		            System.out.print(nombres[i] + " faltó " + diasFaltados[i].length + " días: ");
		            for (int dia : diasFaltados[i]) {
		                System.out.print(dia + " ");
		            }
		            System.out.println();
		        }
		    }

		    public void empleadoConMenosFaltas() {
		        int min = diasFaltados[0].length;
		        String nombreMin = nombres[0];

		        for (int i = 1; i < 3; i++) {
		            if (diasFaltados[i].length < min) {
		                min = diasFaltados[i].length;
		                nombreMin = nombres[i];
		            }
		        }

		        System.out.println("\nEmpleado con menos faltas: " + nombreMin + " (" + min + " días)");
		    }

		    public static void main(String[] args) {
		    	Ejercicio2_ImasistenciaEmpleados obj = new  Ejercicio2_ImasistenciaEmpleados ();
		        obj.cargar();
		        obj.mostrarInasistencias();
		        obj.empleadoConMenosFaltas();
		        
		        
		    }
		}
