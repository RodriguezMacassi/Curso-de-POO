package ejercicios;

import java.util.Scanner;

public class EjercicioTema26_1Empleado {

    private String nombre;
    private double sueldo;

    // Constructor: carga los datos
    public EjercicioTema26_1Empleado() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese nombre del empleado: ");
        nombre = sc.nextLine();

        System.out.print("Ingrese sueldo del empleado: ");
        sueldo = sc.nextDouble();
        
        sc.close();
        
    }

    // Método para imprimir los datos
    public void imprimir() {
        System.out.println("\nDatos del empleado:");
        System.out.println("Nombre: " + nombre);
        System.out.println("Sueldo: " + sueldo);
    }

    // Método para indicar si paga impuestos
    public void pagaImpuestos() {
        if (sueldo > 3000) {
            System.out.println(nombre + " debe pagar impuestos.");
        } else {
            System.out.println(nombre + " no debe pagar impuestos.");
        }
    }

    // Main para probar la clase
    public static void main(String[] args) {
    	EjercicioTema26_1Empleado emp = new EjercicioTema26_1Empleado();
        emp.imprimir();
        emp.pagaImpuestos();
    }
}
