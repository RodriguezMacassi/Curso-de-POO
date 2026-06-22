package Ejercicio5_3;

import java.io.*;
import java.util.Scanner;

// Clase Alumno
class Alumno {
    private String dni;
    private String nombre;
    private double notaMedia;

    public Alumno(String dni, String nombre, double notaMedia) {
        this.dni = dni;
        this.nombre = nombre;
        this.notaMedia = notaMedia;
    }

    public String getDni() { return dni; }
    public String getNombre() { return nombre; }
    public double getNotaMedia() { return notaMedia; }

    @Override
    public String toString() {
        return nombre + " (DNI: " + dni + ", Nota media: " + notaMedia + ")";
    }

    public String toFileString() {
        return dni + ";" + nombre + ";" + notaMedia;
    }

    public static Alumno fromFileString(String linea) {
        String[] partes = linea.split(";");
        if (partes.length == 3) {
            return new Alumno(partes[0], partes[1], Double.parseDouble(partes[2]));
        }
        return null;
    }
}

// Clase Nodo
class Nodo<T> {
    T info;
    Nodo<T> sig, ant;

    public Nodo(T info) {
        this.info = info;
        this.sig = null;
        this.ant = null;
    }
}

// Clase ListaAlumnos
class ListaAlumnos {
    private Nodo<Alumno> inicio;
    private Nodo<Alumno> fin;

    public ListaAlumnos() {
        inicio = fin = null;
    }

    // Insertar ordenado por nombre
    public void insertarOrdenado(Alumno a) {
        Nodo<Alumno> nuevo = new Nodo<>(a);
        if (inicio == null) {
            inicio = fin = nuevo;
            return;
        }

        Nodo<Alumno> actual = inicio;
        while (actual != null && actual.info.getNombre().compareToIgnoreCase(a.getNombre()) < 0) {
            actual = actual.sig;
        }

        if (actual == inicio) {
            nuevo.sig = inicio;
            inicio.ant = nuevo;
            inicio = nuevo;
        } else if (actual == null) {
            fin.sig = nuevo;
            nuevo.ant = fin;
            fin = nuevo;
        } else {
            nuevo.sig = actual;
            nuevo.ant = actual.ant;
            actual.ant.sig = nuevo;
            actual.ant = nuevo;
        }
    }

    public void mostrarAscendente() {
        Nodo<Alumno> aux = inicio;
        System.out.println("\nLista ascendente:");
        while (aux != null) {
            System.out.println(" - " + aux.info);
            aux = aux.sig;
        }
    }

    public void mostrarDescendente() {
        Nodo<Alumno> aux = fin;
        System.out.println("\nLista descendente:");
        while (aux != null) {
            System.out.println(" - " + aux.info);
            aux = aux.ant;
        }
    }

    public Alumno buscarPorDni(String dni) {
        Nodo<Alumno> aux = inicio;
        while (aux != null) {
            if (aux.info.getDni().equalsIgnoreCase(dni)) return aux.info;
            aux = aux.sig;
        }
        return null;
    }

    public void eliminar(String dni) {
        Nodo<Alumno> aux = inicio;
        while (aux != null) {
            if (aux.info.getDni().equalsIgnoreCase(dni)) {
                if (aux.ant != null) aux.ant.sig = aux.sig;
                else inicio = aux.sig;
                if (aux.sig != null) aux.sig.ant = aux.ant;
                else fin = aux.ant;
                System.out.println("Alumno eliminado: " + dni);
                return;
            }
            aux = aux.sig;
        }
        System.out.println("No se encontró el alumno con DNI: " + dni);
    }

    public void mejorNota() {
        if (inicio == null) {
            System.out.println("Lista vacía.");
            return;
        }
        Nodo<Alumno> aux = inicio;
        Alumno mejor = aux.info;
        while (aux != null) {
            if (aux.info.getNotaMedia() > mejor.getNotaMedia()) mejor = aux.info;
            aux = aux.sig;
        }
        System.out.println("\nAlumno con mejor nota: " + mejor);
    }

    public void guardarEnArchivo(String nombreArchivo) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(nombreArchivo))) {
            Nodo<Alumno> aux = inicio;
            while (aux != null) {
                pw.println(aux.info.toFileString());
                aux = aux.sig;
            }
            System.out.println("Datos guardados en " + nombreArchivo);
        } catch (IOException e) {
            System.out.println("Error al guardar archivo: " + e.getMessage());
        }
    }

    public void cargarDesdeArchivo(String nombreArchivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                Alumno a = Alumno.fromFileString(linea);
                if (a != null) insertarOrdenado(a);
            }
            System.out.println("Datos cargados desde " + nombreArchivo);
        } catch (IOException e) {
            System.out.println("No se pudo cargar el archivo (puede no existir aún).");
        }
    }
}

// Clase principal
public class Ejercicio5_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaAlumnos lista = new ListaAlumnos();
        String archivo = "alumnos.txt";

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

