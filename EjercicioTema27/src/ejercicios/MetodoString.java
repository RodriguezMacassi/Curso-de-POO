package ejercicios;
import java.util.Scanner;

public class MetodoString {

 
 
	    private String cadena1;
	    private String cadena2;

	    // Constructor: carga las dos cadenas
	    public MetodoString() {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Ingrese el primer String: ");
	        cadena1 = sc.nextLine();

	        System.out.print("Ingrese el segundo String: ");
	        cadena2 = sc.nextLine();
	        
	        sc.close();
	    }
	    

	    // Método que muestra los métodos más comunes de String
	    public void mostrarOperaciones() {

	        System.out.println("\n--- Métodos comunes de String ---");

	        // length()
	        System.out.println("Longitud de cadena1: " + cadena1.length());
	        System.out.println("Longitud de cadena2: " + cadena2.length());

	        // equals()
	        System.out.println("¿Son iguales?: " + cadena1.equals(cadena2));

	        // equalsIgnoreCase()
	        System.out.println("¿Son iguales ignorando mayúsculas?: " + cadena1.equalsIgnoreCase(cadena2));

	        // compareTo()
	        System.out.println("Comparación lexicográfica: " + cadena1.compareTo(cadena2));

	        // toUpperCase() y toLowerCase()
	        System.out.println("cadena1 en mayúsculas: " + cadena1.toUpperCase());
	        System.out.println("cadena2 en minúsculas: " + cadena2.toLowerCase());

	        // charAt()
	        if (cadena1.length() > 0) {
	            System.out.println("Primer carácter de cadena1: " + cadena1.charAt(0));
	        }

	        // substring()
	        if (cadena2.length() >= 3) {
	            System.out.println("Primeros 3 caracteres de cadena2: " + cadena2.substring(0, 3));
	        }

	        // contains()
	        System.out.println("cadena1 contiene 'a'?: " + cadena1.contains("a"));

	        // startsWith() y endsWith()
	        System.out.println("cadena2 empieza con 'H'?: " + cadena2.startsWith("H"));
	        System.out.println("cadena2 termina con 'o'?: " + cadena2.endsWith("o"));

	        // concat()
	        System.out.println("Concatenación: " + cadena1.concat(" ").concat(cadena2));

	        // replace()
	        System.out.println("cadena1 reemplazando 'a' por '*': " + cadena1.replace("a", "*"));
	    }

	    public static void main(String[] args) {
	        MetodoString obj = new MetodoString();
	        obj.mostrarOperaciones();
	    }
	}