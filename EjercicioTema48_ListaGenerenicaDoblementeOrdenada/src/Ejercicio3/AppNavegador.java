package Ejercicio3;
import java.util.Scanner;

public class AppNavegador {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        NavegadorWeb navegador = new NavegadorWeb();
        int opcion;

        do {
            System.out.println("\n=== NAVEGADOR WEB SIMPLIFICADO ===");
            System.out.println("1. Visitar nueva página");
            System.out.println("2. Retroceder");
            System.out.println("3. Avanzar");
            System.out.println("4. Mostrar página actual");
            System.out.println("5. Mostrar historial");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese URL: ");
                    String url = sc.nextLine();
                    System.out.print("Ingrese título: ");
                    String titulo = sc.nextLine();
                    navegador.visitar(url, titulo);
                    break;
                case 2:
                    navegador.retroceder();
                    break;
                case 3:
                    navegador.avanzar();
                    break;
                case 4:
                    navegador.mostrarActual();
                    break;
                case 5:
                    navegador.mostrarHistorial();
                    break;
                case 0:
                    System.out.println("Cerrando navegador...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
/*Visitando: Google (www.google.com)
Visitando: Wikipedia (www.wikipedia.org)
Visitando: Oracle (www.oracle.com)
Retrocediendo a: Wikipedia [www.wikipedia.org]
Avanzando a: Oracle [www.oracle.com]
Página actual: Oracle [www.oracle.com]
Historial de navegación:
 - Google [www.google.com]
 - Wikipedia [www.wikipedia.org]
 - Oracle [www.oracle.com]
*/

