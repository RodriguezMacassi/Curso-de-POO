package Ejercicio2;
public class LineaMetro {
    private Nodo<Estacion> inicio;
    private Nodo<Estacion> fin;

    public LineaMetro() {
        inicio = null;
        fin = null;
    }

    // 1. Añadir estación al principio
    public void agregarInicio(Estacion e) {
        Nodo<Estacion> nuevo = new Nodo<>(e);
        if (inicio == null) {
            inicio = fin = nuevo;
        } else {
            nuevo.sig = inicio;
            inicio.ant = nuevo;
            inicio = nuevo;
        }
    }

    // 1. Añadir estación al final
    public void agregarFinal(Estacion e) {
        Nodo<Estacion> nuevo = new Nodo<>(e);
        if (fin == null) {
            inicio = fin = nuevo;
        } else {
            fin.sig = nuevo;
            nuevo.ant = fin;
            fin = nuevo;
        }
    }

    // 2. Mostrar estaciones de primera a última
    public void mostrarDirecto() {
        Nodo<Estacion> actual = inicio;
        System.out.println("Recorrido directo:");
        while (actual != null) {
            System.out.print(actual.info + " -> ");
            actual = actual.sig;
        }
        System.out.println("FIN");
    }

    // 3. Mostrar estaciones de última a primera
    public void mostrarInverso() {
        Nodo<Estacion> actual = fin;
        System.out.println("Recorrido inverso:");
        while (actual != null) {
            System.out.print(actual.info + " -> ");
            actual = actual.ant;
        }
        System.out.println("INICIO");
    }

    // 4. Buscar estación por nombre
    public Estacion buscar(String nombre) {
        Nodo<Estacion> actual = inicio;
        while (actual != null) {
            if (actual.info.getNombre().equalsIgnoreCase(nombre)) {
                return actual.info;
            }
            actual = actual.sig;
        }
        return null;
    }

    // 5. Eliminar estación por nombre
    public void eliminar(String nombre) {
        Nodo<Estacion> actual = inicio;
        while (actual != null) {
            if (actual.info.getNombre().equalsIgnoreCase(nombre)) {
                if (actual.ant != null) actual.ant.sig = actual.sig;
                else inicio = actual.sig;
                if (actual.sig != null) actual.sig.ant = actual.ant;
                else fin = actual.ant;
                System.out.println("Estación eliminada: " + nombre);
                return;
            }
            actual = actual.sig;
        }
        System.out.println("No se encontró la estación: " + nombre);
    }

    // 6. Mostrar número total de estaciones
    public int totalEstaciones() {
        int contador = 0;
        Nodo<Estacion> actual = inicio;
        while (actual != null) {
            contador++;
            actual = actual.sig;
        }
        return contador;
    }
}

 
