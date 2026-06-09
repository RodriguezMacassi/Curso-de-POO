package ejercicios;

import java.util.Scanner;

public class MainNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaNotas<Integer> lista = new ListaNotas<>();
        int opcion;

        do {
            System.out.println("\n--- MENÚ DE NOTAS ---");
            System.out.println("1. Insertar nota en posición");
            System.out.println("2. Borrar nota por posición");
            System.out.println("3. Mostrar todas las notas");
            System.out.println("4. Calcular nota mayor");
            System.out.println("5. Mostrar posición de la nota mayor");
            System.out.println("6. Comprobar si las notas están ordenadas");
            System.out.println("7. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Nota a insertar: ");
                    int nota = sc.nextInt();
                    System.out.print("Posición: ");
                    int pos = sc.nextInt();
                    lista.insertar(nota, pos);
                    break;
                case 2:
                    System.out.print("Posición a borrar: ");
                    pos = sc.nextInt();
                    lista.borrar(pos);
                    break;
                case 3:
                    lista.mostrar();
                    break;
                case 4:
                    Integer mayor = lista.notaMayor();
                    if (mayor != null)
                        System.out.println("La nota mayor es: " + mayor);
                    else
                        System.out.println("No hay notas registradas.");
                    break;
                case 5:
                    int posMayor = lista.posicionNotaMayor();
                    if (posMayor != -1)
                        System.out.println("La nota mayor está en la posición: " + posMayor);
                    else
                        System.out.println("No hay notas registradas.");
                    break;
                case 6:
                    System.out.println(lista.estaOrdenada() ? "Las notas están ordenadas de menor a mayor." : "Las notas no están ordenadas.");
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
