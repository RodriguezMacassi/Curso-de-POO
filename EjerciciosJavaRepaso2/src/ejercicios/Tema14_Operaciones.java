/*5. Implementar la clase operaciones. Se deben cargar dos valores enteros, 
 * calcular su suma, resta, multiplicación y división, cada una en un método e imprimir dichos resultados
 * 
 * */
package ejercicios;
import java.util.Scanner;

public class Tema14_Operaciones {

		    private int valor1;
		    private int valor2;

		    // Método para cargar los valores
		    
		    public void cargarValores() {
		    	
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Ingrese el primer valor entero: ");
		        valor1 = sc.nextInt();

		        System.out.print("Ingrese el segundo valor entero: ");
		        valor2 = sc.nextInt();
		        
		        sc.close();
		    }

		    public void sumar() {
		        int suma = valor1 + valor2;
		        System.out.println("La suma es: " + suma);
		    }

		    public void restar() {
		        int resta = valor1 - valor2;
		        System.out.println("La resta es: " + resta);
		    }

		    public void multiplicar() {
		        int producto = valor1 * valor2;
		        System.out.println("La multiplicación es: " + producto);
		    }

		    public void dividir() {
		        if (valor2 != 0) {
		            int division = valor1 / valor2;
		            System.out.println("La división es: " + division);
		        } else {
		            System.out.println("No se puede dividir entre cero");
		            
		       
		            
		        }
		    }

		    // Método principal para probar la clase
		    
		    public static void main(String[] args) {
		    	Tema14_Operaciones op = new Tema14_Operaciones();
		        op.cargarValores();
		        op.sumar();
		        op.restar();
		        op.multiplicar();
		        op.dividir();
		       
		     
		        
		    }
		}
