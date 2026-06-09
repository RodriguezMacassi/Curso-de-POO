package ejercicios;
import java.util.Scanner;


public class EjercicioTema26_Alumnos {
 

	    private String nombre;
	    private int edad;

	    // Constructor: carga los datos
	    public EjercicioTema26_Alumnos() {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Ingrese el nombre del alumno: ");
	        nombre = sc.nextLine();

	        System.out.print("Ingrese la edad del alumno: ");
	        edad = sc.nextInt();
	        
	        sc.close();
	    }

	    // Método para imprimir los datos
	    public void imprimir() {
	        System.out.println("\nDatos del alumno:");
	        System.out.println("Nombre: " + nombre);
	        System.out.println("Edad: " + edad);
	    }

	    // Método para indicar si es mayor de edad
	    public void esMayorDeEdad() {
	        if (edad >= 18) {
	            System.out.println(nombre + " es mayor de edad.");
	        } else {
	            System.out.println(nombre + " es menor de edad.");
	        }
	    }

	    // Método main para probar la clase
	    public static void main(String[] args) {
	    	EjercicioTema26_Alumnos  alumno1 = new EjercicioTema26_Alumnos();
	        alumno1.imprimir();
	        alumno1.esMayorDeEdad();
	    }
	}