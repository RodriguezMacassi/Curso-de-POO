package ejercicios;

import java.util.Scanner;

public class Banco2 {
    private Cliente2[] clientes;

    // Constructor: crea el arreglo de clientes según cantidad elegida
    public Banco2(int cantidad) {
        clientes = new Cliente2[cantidad];
    }

    // Método para operar (ingresar datos y realizar depósitos)
    public void operar() {
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < clientes.length; i++) {
            System.out.print("Ingrese el nombre del cliente " + (i + 1) + ": ");
            String nombre = sc.nextLine();
            clientes[i] = new Cliente2(nombre);

            System.out.print("Ingrese el monto a depositar para " + nombre + ": ");
            double monto = sc.nextDouble();
            sc.nextLine(); // limpiar buffer
            clientes[i].depositar(monto);
        }

        System.out.println("\n--- Información de clientes ---");
        for (Cliente2 c : clientes) {
            c.mostrarInfo();
        }

        depositosTotales();
        sc.close();
    }

    // Método para calcular el total de depósitos
    public void depositosTotales() {
        double total = 0;
        for (Cliente2 c : clientes) {
            total += c.retornarMonto();
        }
        System.out.println("\nEl total depositado en el banco es: $" + total);
    }

    // Método principal
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿Cuántos clientes tiene el banco? ");
        int cantidad = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        Banco2 banco = new Banco2(cantidad);
        banco.operar();

        sc.close();
    }
}

