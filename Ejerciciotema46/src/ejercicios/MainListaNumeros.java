package ejercicios;

import java.util.Scanner;

public class MainListaNumeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaNumeros lista = new ListaNumeros();

        // Cargar lista inicial
        System.out.println("Ingrese la cantidad de números a cargar:");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            int num = sc.nextInt();
            lista.insertarFinal(num);
        }

        // Mostrar lista inicial
        System.out.println("\nLista inicial:");
        lista.mostrar();

        // Pedir posiciones
        System.out.print("\nIngrese la primera posición a intercambiar: ");
        int pos1 = sc.nextInt();
        System.out.print("Ingrese la segunda posición a intercambiar: ");
        int pos2 = sc.nextInt();

        // Intercambiar valores
        lista.intercambiar(pos1, pos2);

        // Mostrar lista después del intercambio
        System.out.println("\nLista después del intercambio:");
        lista.mostrar();

        // Comprobar si está ordenada
        if (lista.estaOrdenada()) {
            System.out.println("La lista está ordenada de menor a mayor.");
        } else {
            System.out.println("La lista no está ordenada.");
        }

        sc.close();
    }
}

