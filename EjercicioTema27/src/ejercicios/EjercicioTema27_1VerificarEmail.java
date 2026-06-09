/*Verificar Email */
package ejercicios;

public class EjercicioTema27_1VerificarEmail {
 

		    private String mail;

		    public  EjercicioTema27_1VerificarEmail(String mail) {
		        this.mail = mail;
		    }

		    public void contieneArroba() {
		        if (mail.contains("@")) {
		            System.out.println("El mail contiene '@'.");
		        } else {
		            System.out.println("El mail NO contiene '@'.");
		        }
		    }

		    public static void main(String[] args) {
		    	 EjercicioTema27_1VerificarEmail vm = new  EjercicioTema27_1VerificarEmail("usuario@gmail.com");
		        vm.contieneArroba();
		    }
		}