 package ejercicios;

import java.util.Scanner;

public class ColaMenuMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cola cola = new Cola();
        int opcion;

        do {
            System.out.println("\n--- MENÚ COLA ---");
            System.out.println("1. Insertar número");
            System.out.println("2. Extraer número");
            System.out.println("3. Imprimir cola");
            System.out.println("4. ¿Está vacía?");
            System.out.println("5. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Número: ");
                    cola.encolar(sc.nextInt());
                    break;

                case 2:
                    Integer x = cola.desencolar();
                    System.out.println(x == null ? "Cola vacía" : "Extraído: " + x);
                    break;

                case 3:
                    cola.imprimir();
                    break;

                case 4:
                    System.out.println(cola.vacia() ? "Vacía" : "Con elementos");
                    break;
            }
        } while (opcion != 5);
        
        sc.close();
    }
}

