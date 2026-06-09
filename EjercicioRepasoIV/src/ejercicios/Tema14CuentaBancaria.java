package ejercicios;

import java.util.Scanner;

public class Tema14CuentaBancaria {

    private String titular;
    private double saldo;
    private String numeroCuenta;

    public Tema14CuentaBancaria(String titular, String numeroCuenta) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = 0;
    }

    public void ingresar(double cantidad) {
        saldo += cantidad;
    }

    public void retirar(double cantidad) {
        if (cantidad > saldo) {
            System.out.println("ERROR: saldo insuficiente");
        } else {
            saldo -= cantidad;
        }
    }

    public void mostrarEstado() {
        System.out.println("Titular: " + titular);
        System.out.println("Cuenta: " + numeroCuenta);
        System.out.println("Saldo : " + saldo + "Euros");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce el titular: ");
        String titular = sc.nextLine();

        System.out.print("Introduce el número de cuenta: ");
        String cuenta = sc.nextLine();

        Tema14CuentaBancaria c = new Tema14CuentaBancaria(titular, cuenta);

        System.out.print("Cantidad a ingresar Euros: " );
        double ing = sc.nextDouble();
        c.ingresar(ing);

        System.out.print("Cantidad a retirar Euros: " );
        double ret = sc.nextDouble();
        c.retirar(ret);

        System.out.println("\n--- ESTADO FINAL DE LA OPERACION REALIZADA---");
        c.mostrarEstado();
        
        sc.close();
    }
}

