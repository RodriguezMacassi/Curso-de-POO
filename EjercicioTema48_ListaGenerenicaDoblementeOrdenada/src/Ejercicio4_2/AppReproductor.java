package Ejercicio4_2;

import java.util.Scanner;

public class AppReproductor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ReproductorMusical reproductor = new ReproductorMusical();
        int opcion;

        do {
            System.out.println("\n=== REPRODUCTOR MUSICAL ===");
            System.out.println("1. Añadir canción");
            System.out.println("2. Eliminar canción");
            System.out.println("3. Reproducir siguiente");
            System.out.println("4. Reproducir anterior");
            System.out.println("5. Mostrar lista completa");
            System.out.println("6. Buscar canciones por artista");
            System.out.println("7. Mostrar canción actual");
            System.out.println("8. Reproducción automática");
            System.out.println("9. Modo aleatorio (shuffle)");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Título: ");
                    String titulo = sc.nextLine();
                    System.out.print("Artista: ");
                    String artista = sc.nextLine();
                    System.out.print("Duración (minutos): ");
                    double duracion = sc.nextDouble();
                    reproductor.agregarCancion(new Cancion(titulo, artista, duracion));
                    break;
                case 2:
                    System.out.print("Título de la canción a eliminar: ");
                    String eliminar = sc.nextLine();
                    reproductor.eliminarCancion(eliminar);
                    break;
                case 3:
                    reproductor.siguiente();
                    break;
                case 4:
                    reproductor.anterior();
                    break;
                case 5:
                    reproductor.mostrarLista();
                    break;
                case 6:
                    System.out.print("Nombre del artista: ");
                    String buscar = sc.nextLine();
                    reproductor.buscarPorArtista(buscar);
                    break;
                case 7:
                    reproductor.mostrarActual();
                    break;
                case 8:
                    reproductor.reproducirAutomatico();
                    break;
                case 9:
                    reproductor.modoAleatorio();
                    break;
                case 0:
                    System.out.println("Cerrando reproductor...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
