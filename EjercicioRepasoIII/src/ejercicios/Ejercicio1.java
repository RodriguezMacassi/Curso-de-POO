package ejercicios;

import java.util.Scanner;

public class Ejercicio1 {
 
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Base: ");
        double base = sc.nextDouble();

        System.out.print("Altura: ");
        double altura = sc.nextDouble();

        double area = base * altura;
        double perimetro = 2 * (base + altura);

        System.out.println("Área: " + area);
        System.out.println("Perímetro: " + perimetro);
        System.out.println("Doble del área: " + (2 * area));
        
        sc.close();
    }
}
