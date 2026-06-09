package ejercicios;
import java.util.Scanner;

public class EjercicioTema27_3Clave {

		    private String claveIngresada;

		    public void cargarClave() {
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Ingrese la clave: ");
		        claveIngresada = sc.nextLine();
		        
		        sc.close();
		    }

		    public void verificar() {
		        if (claveIngresada.equals("123abc")) {
		            System.out.println("Clave correcta.");
		        } else {
		            System.out.println("Clave incorrecta.");
		        }
		    }

		    public static void main(String[] args) {
		    	EjercicioTema27_3Clave c = new EjercicioTema27_3Clave();
		        c.cargarClave();
		        c.verificar();
		        
		        
		    }
		}
