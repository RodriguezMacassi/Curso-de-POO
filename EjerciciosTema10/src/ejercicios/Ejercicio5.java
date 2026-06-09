
//5. Mostrar los múltiplos de 8 hasta el valor 500. Debe aparecer en pantalla 8 - 16 - 24, etc.
package ejercicios;

public class Ejercicio5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int valor = 8;

        while (valor <= 500) {
            System.out.println(valor);
            valor += 8;
        }
    }
}
