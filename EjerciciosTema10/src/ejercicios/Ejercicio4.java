//4. Realizar un programa que imprima 25 términos de la serie 11 - 22 - 33 - 44, etc. (No se ingresan valores por teclado)
package ejercicios;

public class Ejercicio4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int contador = 1;
	        int valor = 11;

	        while (contador <= 25) {
	            System.out.println(valor);
	            valor += 11;
	            contador++;
	        }


	}

}
