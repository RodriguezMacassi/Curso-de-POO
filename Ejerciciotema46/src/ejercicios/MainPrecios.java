/*3. Desarrolla un programa que almacene precios enteros de productos en una lista genérica.
Debe permitir:
a) Insertar precios en cualquier posición.
b) Intercambiar dos precios indicando sus posiciones.
c)  Buscar si existe un precio determinado.
d) Mostrar el precio más alto.
e) Mostrar la lista completa después de cada operación.*/
package ejercicios;

import java.util.Scanner;
import java.util.Scanner;

public class MainPrecios {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaPrecios<Integer> lista = new ListaPrecios<>();
        int opcion;

        do {
            System.out.println("\n--- MENÚ DE PRECIOS ---");
            System.out.println("1. Insertar precio en posición");
            System.out.println("2. Intercambiar dos precios");
            System.out.println("3. Buscar si existe un precio");
            System.out.println("4. Mostrar el precio más alto");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Precio a insertar: ");
                    int precio = sc.nextInt();
                    System.out.print("Posición: ");
                    int pos = sc.nextInt();
                    lista.insertar(precio, pos);
                    break;
                case 2:
                    System.out.print("Primera posición: ");
                    int pos1 = sc.nextInt();
                    System.out.print("Segunda posición: ");
                    int pos2 = sc.nextInt();
                    lista.intercambiar(pos1, pos2);
                    break;
                case 3:
                    System.out.print("Precio a buscar: ");
                    precio = sc.nextInt();
                    lista.buscar(precio);
                    break;
                case 4:
                    lista.precioMasAlto();
                    break;
                case 5:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 5);

        sc.close();
    }
}
