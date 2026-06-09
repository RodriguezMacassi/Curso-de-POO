package ejercicios;
import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);
		        int equ = 0, iso = 0, esc = 0;
		        System.out.print("¿Cuántos triángulos desea procesar?: ");
		        int n = sc.nextInt();

		        for (int i = 0; i < n; i++) {
		            System.out.print("Ingrese lado 1: ");
		            int l1 = sc.nextInt();
		            System.out.print("Ingrese lado 2: ");
		            int l2 = sc.nextInt();
		            System.out.print("Ingrese lado 3: ");
		            int l3 = sc.nextInt();

		            if (l1 == l2 && l2 == l3) {
		                System.out.println("Es Equilátero");
		                equ++;
		            } else if (l1 == l2 || l1 == l3 || l2 == l3) {
		                System.out.println("Es Isósceles");
		                iso++;
		            } else {
		                System.out.println("Es Escaleno");
		                esc++;
		            }
		        }
		        System.out.println("Equiláteros: " + equ + ", Isósceles: " + iso + ", Escalenos: " + esc);
		        // Lógica para hallar el menor (puedes usar if anidados para comparar equ, iso y esc)
		        sc.close();
		   
	}

}
