package ejercicios;

public class Tema15Primos {
 

	    public static boolean esPrimo(int n) {
	        if (n <= 1) return false;
	        for (int i = 2; i <= Math.sqrt(n); i++) {
	            if (n % i == 0) return false;
	        }
	        return true;
	    }

	    public static void main(String[] args) {
	        java.util.Scanner sc = new java.util.Scanner(System.in);
	        int num;

	        do {
	            System.out.print("Introduce un número (0 para salir): ");
	            num = sc.nextInt();

	            if (num != 0) {
	                System.out.println(esPrimo(num) ? "Es primo" : "No es primo");
	            }
	            	
	            sc.close();
	        } while (num != 0);
	    }
	}
