package ejercicios;

import java.util.Scanner;

class Empleado {
    String nombre;
    double sueldoBase;
    int antiguedad;

    public Empleado(String n, double s, int a) {
        nombre = n;
        sueldoBase = s;
        antiguedad = a;
    }

    public boolean tienePlus() {
        return antiguedad >= 5;
    }
}

public class Ejercicio9ClaseEmpleado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre: ");
        String n = sc.nextLine();

        System.out.print("Sueldo base: ");
        double s = sc.nextDouble();

        System.out.print("Antigüedad (años): ");
        int a = sc.nextInt();

        Empleado e = new Empleado(n, s, a);

        System.out.println("Empleado: " + e.nombre);
        System.out.println("Sueldo base: " + e.sueldoBase);
        System.out.println("Antigüedad: " + e.antiguedad);
        System.out.println("¿Tiene plus? " + (e.tienePlus() ? "Sí" : "No"));
        
        sc.close();
    }
}