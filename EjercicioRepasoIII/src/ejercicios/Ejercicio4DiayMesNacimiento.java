package ejercicios;
import java.util.Scanner;

public class Ejercicio4DiayMesNacimiento {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
 
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Día: ");
		        int dia = sc.nextInt();

		        System.out.print("Mes: ");
		        int mes = sc.nextInt();

		        if (mes <= 6)
		            System.out.println("Primer semestre");
		        else
		            System.out.println("Segundo semestre");

		        if (dia >= 1 && dia <= 15)
		            System.out.println("Día entre 1 y 15");
		        else
		            System.out.println("Día mayor de 15");
		        sc.close();
		    }
		}
