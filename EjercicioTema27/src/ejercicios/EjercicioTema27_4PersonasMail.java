package ejercicios;
import java.util.Scanner;

public class EjercicioTema27_4PersonasMail {
	

		    private String[] nombres = new String[5];
		    private String[] mails = new String[5];

		    public void cargar() {
		        Scanner sc = new Scanner(System.in);

		        for (int i = 0; i < 5; i++) {
		            System.out.print("Ingrese nombre " + (i + 1) + ": ");
		            nombres[i] = sc.nextLine();

		            System.out.print("Ingrese mail de " + nombres[i] + ": ");
		            mails[i] = sc.nextLine();
		            
		            sc.close();
		           
		        }
		    }

		    public void mostrarDatos() {
		        System.out.println("\n--- Datos cargados ---");
		        for (int i = 0; i < 5; i++) {
		            System.out.println(nombres[i] + " - " + mails[i]);
		        }
		    }

		    public void consultarMailPorNombre() {
		        Scanner sc = new Scanner(System.in);
		        
		        System.out.print("\nIngrese nombre a buscar: ");
		        String nombreBuscado = sc.nextLine();

		        for (int i = 0; i < 5; i++) {
		            if (nombres[i].equalsIgnoreCase(nombreBuscado)) {
		                System.out.println("Mail: " + mails[i]);
		                return;
		                
		               
		            }
		        }

		        System.out.println("Nombre no encontrado.");
		    }

		    public void mailsSinArroba() {
		        System.out.println("\n--- Mails sin '@' ---");
		        for (int i = 0; i < 5; i++) {
		            if (!mails[i].contains("@")) {
		                System.out.println(nombres[i] + ": " + mails[i]);
		            }
		        }
		    }

		    public static void main(String[] args) {
		    	EjercicioTema27_4PersonasMail p = new  EjercicioTema27_4PersonasMail();
		        p.cargar();
		        p.mostrarDatos();
		        p.consultarMailPorNombre();
		        p.mailsSinArroba();
		    }
		}