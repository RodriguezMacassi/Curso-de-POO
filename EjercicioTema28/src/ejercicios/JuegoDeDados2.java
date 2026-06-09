package ejercicios;

import java.util.Scanner;

public class JuegoDeDados2 {
    private Dado[] dados;

    // Constructor: crea el arreglo de dados según cantidad elegida
    public JuegoDeDados2(int cantidad) {
        dados = new Dado[cantidad];
        for (int i = 0; i < cantidad; i++) {
            dados[i] = new Dado();
        }
    }

    // Método para jugar
    public void jugar() {
        for (Dado d : dados) {
            d.tirar();
            d.imprimir();
        }

        // Verificar si todos los dados tienen el mismo valor
        int primerValor = dados[0].retornarValor();
        boolean gano = true;

        for (int i = 1; i < dados.length; i++) {
            if (dados[i].retornarValor() != primerValor) {
                gano = false;
                break;
            }
        }

        if (gano) {
            System.out.println("🎉 ¡Ganó!");
        } else {
            System.out.println("😢 Perdió.");
        }
    }

    // Método principal
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿Cuántos dados desea tirar? ");
        int cantidad = sc.nextInt();

        JuegoDeDados2 juego = new JuegoDeDados2(cantidad);
        juego.jugar();

        sc.close();
    }
}
