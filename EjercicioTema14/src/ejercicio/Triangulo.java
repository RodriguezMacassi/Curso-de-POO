package ejercicio;

import java.util.Scanner;
 
public class Triangulo {
    private int lado1, lado2, lado3;

    public void inicializar() {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Medida lado 1: ");
        lado1 = teclado.nextInt();
        System.out.print("Medida lado 2: ");
        lado2 = teclado.nextInt();
        System.out.print("Medida lado 3: ");
        lado3 = teclado.nextInt();
        teclado.close();
    }

    public void ladoMayor() {
        int mayor = lado1;
        if (lado2 > mayor) mayor = lado2;
        if (lado3 > mayor) mayor = lado3;
        System.out.println("Lado mayor: " + mayor);
    }

    public void esEquilatero() {
        if (lado1 == lado2 && lado1 == lado3) {
            System.out.println("Es un triángulo equilátero.");
        } else {
            System.out.println("No es un triángulo equilátero.");
        }
    }

    public static void main(String[] args) {
        Triangulo triangulo1 = new Triangulo();
        triangulo1.inicializar();
        triangulo1.ladoMayor();
        triangulo1.esEquilatero();
    }
}
