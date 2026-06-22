package Ejercico5_2;

import java.util.Scanner;

public class AppAlumnos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaAlumnos lista = new ListaAlumnos();
        String archivo = "alumnos.txt";

        // Cargar datos al iniciar
        lista.cargarDesdeArchivo(archivo);

        int opcion;
        do {
            System.out.println("\n=== GESTIÓN DE ALUMNOS ===");
            System.out.println("1. Insertar alumno (orden alfabético)");
            System.out.println("2. Mostrar lista ascendente");
            System.out.println("3. Mostrar lista descendente");
            System.out.println("4. Buscar alumno por DNI");
            System.out.println("5. Eliminar alumno");
            System.out.println("6. Mostrar alumno con mejor nota");
            System.out.println("7. Guardar datos en archivo");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("DNI: ");
                    String dni = sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Nota media: ");
                    double nota = sc.nextDouble();
                    lista.insertarOrdenado(new Alumno(dni, nombre, nota));
                    break;
                case 2:
                    lista.mostrarAscendente();
                    break;
                case 3:
                    lista.mostrarDescendente();
                    break;
                case 4:
                    System.out.print("DNI del alumno a buscar: ");
                    String buscar = sc.nextLine();
                    Alumno encontrado = lista.buscarPorDni(buscar);
                    if (encontrado != null)
                        System.out.println("Encontrado: " + encontrado);
                    else
                        System.out.println("No se encontró el alumno.");
                    break;
                case 5:
                    System.out.print("DNI del alumno a eliminar: ");
                    String eliminar = sc.nextLine();
                    lista.eliminar(eliminar);
                    break;
                case 6:
                    lista.mejorNota();
                    break;
                case 7:
                    lista.guardarEnArchivo(archivo);
                    break;
                case 0:
                    lista.guardarEnArchivo(archivo);
                    System.out.println("Saliendo y guardando datos...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
