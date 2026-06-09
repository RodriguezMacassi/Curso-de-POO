package Ejercicio_2;
  
public class Empleado extends Persona {
    private double sueldo;

    public void cargarSueldo() {
        System.out.print("Ingrese el sueldo: ");
        sueldo = new java.util.Scanner(System.in).nextDouble();
    }

    public void imprimirSueldo() {
        System.out.println("Sueldo actual: $" + sueldo);
    }

    // Nuevo método para calcular aumento según edad
    public void calcularAumento() {
        double aumento = 0;

        if (edad < 25) {
            aumento = sueldo * 0.05; // 5% de aumento
        } else if (edad <= 40) {
            aumento = sueldo * 0.10; // 10% de aumento
        } else {
            aumento = sueldo * 0.15; // 15% de aumento
        }

        sueldo += aumento;
        System.out.println("Aumento aplicado: $" + aumento);
        System.out.println("Sueldo actualizado: $" + sueldo);
    }
}

