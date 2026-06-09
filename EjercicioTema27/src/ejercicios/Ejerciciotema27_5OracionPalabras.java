package ejercicios;
import java.util.Scanner;

public class Ejerciciotema27_5OracionPalabras {
 

		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Ingrese una oración: ");
		        String oracion = sc.nextLine();

		        String[] palabras = oracion.split(" ");

		        System.out.println("\n--- Palabras ---");
		        for (String p : palabras) {
		            System.out.println(p);
		            
		            sc.close();
		        }
		    }
		}
