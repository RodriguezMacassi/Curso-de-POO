package ejercicios;

import java.util.Scanner;


public class VectorNombres {
 
    private String[] nombres;
    private Scanner teclado;

    public VectorNombres() {
        teclado = new Scanner(System.in);
        System.out.print("¿Cuántos nombres desea ingresar? ");
        int n = teclado.nextInt();
        teclado.nextLine(); // limpiar buffer
        nombres = new String[n];
    }

    public void cargar() {
        for (int i = 0; i < nombres.length; i++) {
            System.out.print("Ingrese el nombre " + (i + 1) + ": ");
            nombres[i] = teclado.nextLine();
        }
    }

    public boolean buscar(String nombre) {
        for (String n : nombres) {
            if (n.equalsIgnoreCase(nombre)) {
                return true;
            }
        }
        return false;
    }

    @SuppressWarnings("resource")
	public static void main(String[] args) {
        VectorNombres vn = new VectorNombres();
        vn.cargar();

        Scanner teclado = new Scanner(System.in);
        System.out.print("Ingrese un nombre a buscar: ");
        String buscado = teclado.nextLine();

        System.out.println("¿El nombre está en el vector? " + vn.buscar(buscado));
    }
}
