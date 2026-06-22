package Ejercicio6;

import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        int opcion;

        do {
            System.out.println("\n=== BIBLIOTECA ===");
            System.out.println("1. Añadir libro");
            System.out.println("2. Eliminar libro por ISBN");
            System.out.println("3. Buscar libro por título");
            System.out.println("4. Mostrar libros (primero → último)");
            System.out.println("5. Mostrar libros (último → primero)");
            System.out.println("6. Mostrar libros publicados desde un año");
            System.out.println("7. Contar libros");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("ISBN: ");
                    String isbn = sc.nextLine();
                    System.out.print("Título: ");
                    String titulo = sc.nextLine();
                    System.out.print("Autor: ");
                    String autor = sc.nextLine();
                    System.out.print("Año de publicación: ");
                    int anio = sc.nextInt();
                    biblioteca.agregarLibro(new Libro(isbn, titulo, autor, anio));
                    break;
                case 2:
                    System.out.print("ISBN del libro a eliminar: ");
                    String eliminar = sc.nextLine();
                    biblioteca.eliminarPorIsbn(eliminar);
                    break;
                case 3:
                    System.out.print("Título del libro a buscar: ");
                    String buscar = sc.nextLine();
                    biblioteca.buscarPorTitulo(buscar);
                    break;
                case 4:
                    biblioteca.mostrarAscendente();
                    break;
                case 5:
                    biblioteca.mostrarDescendente();
                    break;
                case 6:
                    System.out.print("Año mínimo de publicación: ");
                    int desde = sc.nextInt();
                    biblioteca.mostrarDesdeAnio(desde);
                    break;
                case 7:
                    biblioteca.contarLibros();
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
/*ISBN: 001
Título: El Quijote
Autor: Cervantes
Año: 1605
Libro añadido: "El Quijote" - Cervantes (1605), ISBN: 001

ISBN: 002
Título: Cien años de soledad
Autor: García Márquez
Año: 1967
Libro añadido: "Cien años de soledad" - García Márquez (1967), ISBN: 002

Recorrido ascendente:
 - "El Quijote" - Cervantes (1605), ISBN: 001
 - "Cien años de soledad" - García Márquez (1967), ISBN: 002

Libros publicados desde el año 1900:
 - "Cien años de soledad" - García Márquez (1967), ISBN: 002

Total de libros en la biblioteca: 2
*/