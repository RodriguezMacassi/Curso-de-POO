/*Contiene la lógica de inserción, eliminación y recorrido.*/
package ejercicio4;

class LineaMetro {
    NodoEstacion actual;

    public LineaMetro() {
        actual = null;
    }

    // Añadir estación al final
    public void agregarEstacion(String nombre, int tiempo) {
        NodoEstacion nueva = new NodoEstacion(nombre, tiempo);
        if (actual == null) {
            actual = nueva;
            actual.siguiente = actual.anterior = actual;
        } else {
            NodoEstacion ultima = actual.anterior;
            nueva.siguiente = actual;
            nueva.anterior = ultima;
            ultima.siguiente = nueva;
            actual.anterior = nueva;
        }
    }

    // Eliminar estación por nombre
    public void eliminarEstacion(String nombre) {
        if (actual == null) return;

        NodoEstacion temp = actual;
        do {
            if (temp.nombre.equalsIgnoreCase(nombre)) {
                if (temp.siguiente == temp) {
                    actual = null;
                } else {
                    temp.anterior.siguiente = temp.siguiente;
                    temp.siguiente.anterior = temp.anterior;
                    if (temp == actual) actual = temp.siguiente;
                }
                System.out.println("Estación eliminada: " + temp.nombre);
                return;
            }
            temp = temp.siguiente;
        } while (temp != actual);

        System.out.println("No se encontró la estación: " + nombre);
    }

    // Recorrer en sentido horario
    public void recorrerHorario() {
        if (actual == null) {
            System.out.println("No hay estaciones en la línea.");
            return;
        }
        NodoEstacion temp = actual;
        System.out.println("Recorrido horario:");
        do {
            System.out.println("Estación: " + temp.nombre + " → Tiempo siguiente: " + temp.tiempo + " min");
            temp = temp.siguiente;
        } while (temp != actual);
    }

    // Recorrer en sentido antihorario
    public void recorrerAntihorario() {
        if (actual == null) {
            System.out.println("No hay estaciones en la línea.");
            return;
        }
        NodoEstacion temp = actual;
        System.out.println("Recorrido antihorario:");
        do {
            System.out.println("Estación: " + temp.nombre + " → Tiempo anterior: " + temp.anterior.tiempo + " min");
            temp = temp.anterior;
        } while (temp != actual);
    }

    // Calcular tiempo total de una vuelta completa
    public void tiempoTotal() {
        if (actual == null) {
            System.out.println("No hay estaciones.");
            return;
        }
        int total = 0;
        NodoEstacion temp = actual;
        do {
            total += temp.tiempo;
            temp = temp.siguiente;
        } while (temp != actual);

        System.out.println("Tiempo total de una vuelta completa: " + total + " minutos");
    }
}

