package Ejercico5_2;

import java.io.*;
import java.util.*;

public class ListaAlumnos {
    private Nodo<Alumno> inicio;
    private Nodo<Alumno> fin;

    public ListaAlumnos() {
        inicio = fin = null;
    }

    // 1. Insertar ordenado alfabéticamente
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

    // 2. Mostrar ascendente
    public void mostrarAscendente() {
        Nodo<Alumno> aux = inicio;
        System.out.println("\nLista ascendente:");
        while (aux != null) {
            System.out.println(" - " + aux.info);
            aux = aux.sig;
        }
    }

    // 3. Mostrar descendente
    public void mostrarDescendente() {
        Nodo<Alumno> aux = fin;
        System.out.println("\nLista descendente:");
        while (aux != null) {
            System.out.println(" - " + aux.info);
            aux = aux.ant;
        }
    }

    // 4. Buscar por DNI
    public Alumno buscarPorDni(String dni) {
        Nodo<Alumno> aux = inicio;
        while (aux != null) {
            if (aux.info.getDni().equalsIgnoreCase(dni)) return aux.info;
            aux = aux.sig;
        }
        return null;
    }

    // 5. Eliminar por DNI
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

    // 6. Mejor nota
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

    // 7. Guardar en archivo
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

    // 7. Cargar desde archivo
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
