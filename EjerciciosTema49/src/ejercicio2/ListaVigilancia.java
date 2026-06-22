/*2.	Una empresa organiza vigilancias nocturnas mediante turnos rotativos.
Implementa una lista circular doblemente encadenada donde cada nodo almacene:
•	Nombre del vigilante. 
•	Número de identificación. 
El programa deberá:
•	Añadir vigilantes al final. 
•	Eliminar vigilantes dados de baja. 
•	Mostrar el siguiente vigilante de guardia. 
•	Mostrar el vigilante anterior. 
•	Realizar una rotación completa de los turnos. 
Ejemplo:
Juan → Ana → Pedro → Marta
Después de Marta vuelve Juan automáticamente.
*/
package ejercicio2;

class ListaVigilancia {
    NodoVigilante actual;

    public ListaVigilancia() {
        actual = null;
    }

    // Añadir vigilante al final
    public void agregarVigilante(String nombre, int id) {
        NodoVigilante nuevo = new NodoVigilante(nombre, id);
        if (actual == null) {
            actual = nuevo;
            actual.siguiente = actual.anterior = actual;
        } else {
            NodoVigilante ultimo = actual.anterior;
            nuevo.siguiente = actual;
            nuevo.anterior = ultimo;
            ultimo.siguiente = nuevo;
            actual.anterior = nuevo;
        }
    }

    // Eliminar vigilante por ID
    public void eliminarVigilante(int id) {
        if (actual == null) return;

        NodoVigilante temp = actual;
        do {
            if (temp.id == id) {
                if (temp.siguiente == temp) {
                    actual = null; // solo un nodo
                } else {
                    temp.anterior.siguiente = temp.siguiente;
                    temp.siguiente.anterior = temp.anterior;
                    if (temp == actual) actual = temp.siguiente;
                }
                System.out.println("Vigilante eliminado: " + temp.nombre);
                return;
            }
            temp = temp.siguiente;
        } while (temp != actual);

        System.out.println("No se encontró el vigilante con ID " + id);
    }

    // Mostrar lista completa
    public void mostrarLista() {
        if (actual == null) {
            System.out.println("No hay vigilantes registrados.");
            return;
        }
        NodoVigilante temp = actual;
        do {
            System.out.println("Nombre: " + temp.nombre + " | ID: " + temp.id);
            temp = temp.siguiente;
        } while (temp != actual);
    }

    // Mostrar siguiente vigilante
    public void siguienteTurno() {
        if (actual != null) {
            actual = actual.siguiente;
            System.out.println("Siguiente turno: " + actual.nombre);
        }
    }

    // Mostrar vigilante anterior
    public void turnoAnterior() {
        if (actual != null) {
            actual = actual.anterior;
            System.out.println("Turno anterior: " + actual.nombre);
        }
    }

    // Rotación completa
    public void rotacionCompleta() {
        if (actual == null) return;
        NodoVigilante temp = actual;
        System.out.println("Rotación completa de turnos:");
        do {
            System.out.println("Guardia: " + temp.nombre);
            temp = temp.siguiente;
        } while (temp != actual);
    }
}
