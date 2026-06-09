package ejercicios;

import java.util.Scanner;

public class Operacion {
    protected int valor1;
    protected int valor2;
    protected int resultado;

    // Método para cargar el primer valor
    public void cargar1() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el primer valor: ");
        valor1 = sc.nextInt();
    }

    // Método para cargar el segundo valor
    public void cargar2() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el segundo valor: ");
        valor2 = sc.nextInt();
    }

    // Método para mostrar el resultado
    public void mostrarResultado() {
        System.out.println("El resultado es: " + resultado);
        
        
    }
}
