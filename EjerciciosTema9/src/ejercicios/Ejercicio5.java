package ejercicios;

import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double sueldo;
        int antiguedad;

        System.out.print("Ingrese el sueldo del operario: ");
        sueldo = sc.nextDouble();

        System.out.print("Ingrese los años de antigüedad: ");
        antiguedad = sc.nextInt();

        if (sueldo < 500) {
            if (antiguedad >= 10) {
                sueldo = sueldo * 1.20; 
                System.out.println("Se otorga un aumento del 20%.");
            } else {
                sueldo = sueldo * 1.05; 
                System.out.println("Se otorga un aumento del 5%.");
            }
        } else {
            System.out.println("El sueldo es mayor o igual a 500. No hay aumento.");
        }

        System.out.println("Sueldo a pagar: " + sueldo);
    }
}


