package ejercicios;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaEnlazada<Integer> lista = new ListaEnlazada<>();
        int opcion;

        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Insertar número en posición");
            System.out.println("2. Extraer número de posición");
            System.out.println("3. Borrar nodo de posición");
            System.out.println("4. Imprimir lista completa");
            System.out.println("5. Mostrar cantidad de nodos");
            System.out.println("6. Comprobar si la lista está vacía");
            System.out.println("7. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Número a insertar: ");
                    int num = sc.nextInt();
                    System.out.print("Posición: ");
                    int pos = sc.nextInt();
                    lista.insertar(num, pos);
                    break;
                case 2:
                    System.out.print("Posición a extraer: ");
                    pos = sc.nextInt();
                    Integer valor = lista.extraer(pos);
                    if (valor != null)
                        System.out.println("Valor extraído: " + valor);
                    break;
                case 3:
                    System.out.print("Posición a borrar: ");
                    pos = sc.nextInt();
                    lista.borrar(pos);
                    break;
                case 4:
                    lista.imprimir();
                    break;
                case 5:
                    System.out.println("Cantidad de nodos: " + lista.cantidad());
                    break;
                case 6:
                    System.out.println(lista.estaVacia() ? "La lista está vacía." : "La lista tiene elementos.");
                    break;
                case 7:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 7);

        sc.close();
    }
}
