/*Contiene la lógica de inserción, eliminación, recorrido y búsqueda del máximo java*/
package ejercicio3;

class ListaJugadores {
    NodoJugador actual;

    public ListaJugadores() {
        actual = null;
    }

    // Insertar jugador al final
    public void insertarJugador(String nombre, int puntuacion) {
        NodoJugador nuevo = new NodoJugador(nombre, puntuacion);
        if (actual == null) {
            actual = nuevo;
            actual.siguiente = actual.anterior = actual;
        } else {
            NodoJugador ultimo = actual.anterior;
            nuevo.siguiente = actual;
            nuevo.anterior = ultimo;
            ultimo.siguiente = nuevo;
            actual.anterior = nuevo;
        }
    }

    // Mostrar todos los jugadores
    public void mostrarJugadores() {
        if (actual == null) {
            System.out.println("No hay jugadores en la partida.");
            return;
        }
        NodoJugador temp = actual;
        System.out.println("Lista de jugadores:");
        do {
            System.out.println("Nombre: " + temp.nombre + " | Puntuación: " + temp.puntuacion);
            temp = temp.siguiente;
        } while (temp != actual);
    }

    // Avanzar al siguiente jugador
    public void siguienteJugador() {
        if (actual != null) {
            actual = actual.siguiente;
            System.out.println("Turno de: " + actual.nombre);
        }
    }

    // Retroceder al jugador anterior
    public void jugadorAnterior() {
        if (actual != null) {
            actual = actual.anterior;
            System.out.println("Turno de: " + actual.nombre);
        }
    }

    // Eliminar jugador por nombre
    public void eliminarJugador(String nombre) {
        if (actual == null) return;

        NodoJugador temp = actual;
        do {
            if (temp.nombre.equalsIgnoreCase(nombre)) {
                if (temp.siguiente == temp) {
                    actual = null; // solo un jugador
                } else {
                    temp.anterior.siguiente = temp.siguiente;
                    temp.siguiente.anterior = temp.anterior;
                    if (temp == actual) actual = temp.siguiente;
                }
                System.out.println("Jugador eliminado: " + temp.nombre);
                return;
            }
            temp = temp.siguiente;
        } while (temp != actual);

        System.out.println("No se encontró el jugador: " + nombre);
    }

    // Mostrar quién tiene la mayor puntuación
    public void mostrarMayorPuntuacion() {
        if (actual == null) {
            System.out.println("No hay jugadores.");
            return;
        }
        NodoJugador temp = actual;
        NodoJugador mayor = actual;
        do {
            if (temp.puntuacion > mayor.puntuacion) mayor = temp;
            temp = temp.siguiente;
        } while (temp != actual);

        System.out.println("Jugador con mayor puntuación: " + mayor.nombre + " (" + mayor.puntuacion + ")");
    }
}

