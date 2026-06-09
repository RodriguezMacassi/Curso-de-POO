package ejercicios;
import java.util.Scanner;

public class EjercicioTema26_1SueldoOperarios {
 
		  

		    private int[] sueldos;  // Vector de 5 sueldos

		    // Constructor: crea y carga el vector
		    public  EjercicioTema26_1SueldoOperarios() {
		        sueldos = new int[5];
		        Scanner sc = new Scanner(System.in);

		        System.out.println("Cargando sueldos de los 5 operarios:");

		        for (int i = 0; i < sueldos.length; i++) {
		            System.out.print("Ingrese sueldo del operario " + (i + 1) + ": ");
		            sueldos[i] = sc.nextInt();
		            
		            sc.close();
		        }
		    }

		    // Método para imprimir los sueldos
		    public void imprimir() {
		        System.out.println("\nSueldos ingresados:");
		        for (int i = 0; i < sueldos.length; i++) {
		            System.out.println("Operario " + (i + 1) + ": " + sueldos[i]);
		        }
		    }

		    // Método main para probar la clase
		    public static void main(String[] args) {
		    	EjercicioTema26_1SueldoOperarios obj = new  EjercicioTema26_1SueldoOperarios();
		        obj.imprimir();
		        
		       
		    }
		}