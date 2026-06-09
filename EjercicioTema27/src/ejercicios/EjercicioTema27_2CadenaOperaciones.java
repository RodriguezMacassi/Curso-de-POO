package ejercicios;
import java.util.Scanner;

public class EjercicioTema27_2CadenaOperaciones {
	 
 

	    private String cadena;

	    public void cargar() {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Ingrese una cadena: ");
	        cadena = sc.nextLine();
	        
	        sc.close();
	    }

	    public void primeraMitad() {
	        System.out.println("Primera mitad: " + cadena.substring(0, cadena.length() / 2));
	    }

	    public void ultimoCaracter() {
	        System.out.println("Último carácter: " + cadena.charAt(cadena.length() - 1));
	    }

	    public void inversa() {
	        System.out.print("Cadena invertida: ");
	        for (int i = cadena.length() - 1; i >= 0; i--) {
	            System.out.print(cadena.charAt(i));
	        }
	        System.out.println();
	    }

	    public void caracteresConGuion() {
	        System.out.print("Caracteres separados por guion: ");
	        for (int i = 0; i < cadena.length(); i++) {
	            System.out.print(cadena.charAt(i));
	            if (i < cadena.length() - 1) System.out.print("-");
	        }
	        System.out.println();
	    }

	    public void contarVocales() {
	        int contador = 0;
	        String vocales = "aeiouAEIOU";

	        for (int i = 0; i < cadena.length(); i++) {
	            if (vocales.indexOf(cadena.charAt(i)) != -1) {
	                contador++;
	            }
	        }

	        System.out.println("Cantidad de vocales: " + contador);
	    }

	    public void esPalindromo() {
	        String invertida = new StringBuilder(cadena).reverse().toString();

	        if (cadena.equalsIgnoreCase(invertida)) {
	            System.out.println("La cadena es palíndroma.");
	        } else {
	            System.out.println("La cadena NO es palíndroma.");
	        }
	    }

	    public static void main(String[] args) {
	    	EjercicioTema27_2CadenaOperaciones c = new EjercicioTema27_2CadenaOperaciones();
	        c.cargar();
	        c.primeraMitad();
	        c.ultimoCaracter();
	        c.inversa();
	        c.caracteresConGuion();
	        c.contarVocales();
	        c.esPalindromo();
	    }
	}
