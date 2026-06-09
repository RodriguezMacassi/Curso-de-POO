package ejercicios;
import java.util.Scanner;

public class EjercicioTeama26_2Operaciones {
 
		    private int valor1;
		    private int valor2;

		    // Constructor: carga los valores
		    public EjercicioTeama26_2Operaciones() {
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Ingrese el primer valor: ");
		        valor1 = sc.nextInt();

		        System.out.print("Ingrese el segundo valor: ");
		        valor2 = sc.nextInt();
		    }

		    public void sumar() {
		        System.out.println("Suma: " + (valor1 + valor2));
		    }

		    public void restar() {
		        System.out.println("Resta: " + (valor1 - valor2));
		    }

		    public void multiplicar() {
		        System.out.println("Multiplicación: " + (valor1 * valor2));
		    }

		    public void dividir() {
		        if (valor2 != 0) {
		            System.out.println("División: " + (valor1 / valor2));
		        } else {
		            System.out.println("No se puede dividir por cero.");
		        }
		    }

		    // Main para probar la clase
		    public static void main(String[] args) {
		       
		    	EjercicioTeama26_2Operaciones op = new  EjercicioTeama26_2Operaciones();
		        op.sumar();
		        op.restar();
		        op.multiplicar();
		        op.dividir();
		    }
		}