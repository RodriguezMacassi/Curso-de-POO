/*5.	Desarrolla una aplicación para gestionar clientes pendientes de atención.
Cada nodo contendrá:
•	Código de cliente. 
•	Nombre. 
El programa deberá:
•	Insertar clientes al final. 
•	Atender al cliente actual. 
•	Pasar automáticamente al siguiente cliente. 
•	Mostrar el cliente anterior. 
•	Mostrar cuántos clientes hay pendientes. 
•	Eliminar clientes que cancelen la cita. 
Objetivo: Simular una cola circular permanente.
*/
package ejercicio5;

class ListaClientes {
    NodoCliente actual;

    public ListaClientes() {
        actual = null;
    }

    // Insertar cliente al final
    public void insertarCliente(int codigo, String nombre) {
        NodoCliente nuevo = new NodoCliente(codigo, nombre);
        if (actual == null) {
            actual = nuevo;
            actual.siguiente = actual.anterior = actual;
        } else {
            NodoCliente ultimo = actual.anterior;
            nuevo.siguiente = actual;
            nuevo.anterior = ultimo;
            ultimo.siguiente = nuevo;
            actual.anterior = nuevo;
        }
    }

    // Mostrar cliente actual
    public void mostrarActual() {
        if (actual != null)
            System.out.println("Cliente actual: " + actual.nombre + " (Código: " + actual.codigo + ")");
        else
            System.out.println("No hay clientes pendientes.");
    }

    // Atender cliente actual y pasar al siguiente
    public void atenderCliente() {
        if (actual == null) {
            System.out.println("No hay clientes para atender.");
            return;
        }
        System.out.println("Atendiendo cliente: " + actual.nombre);
        actual = actual.siguiente;
        System.out.println("Siguiente cliente: " + actual.nombre);
    }

    // Mostrar cliente anterior
    public void clienteAnterior() {
        if (actual != null)
            System.out.println("Cliente anterior: " + actual.anterior.nombre);
    }

    // Eliminar cliente por código (cancelación)
    public void eliminarCliente(int codigo) {
        if (actual == null) return;

        NodoCliente temp = actual;
        do {
            if (temp.codigo == codigo) {
                if (temp.siguiente == temp) {
                    actual = null;
                } else {
                    temp.anterior.siguiente = temp.siguiente;
                    temp.siguiente.anterior = temp.anterior;
                    if (temp == actual) actual = temp.siguiente;
                }
                System.out.println("Cliente eliminado: " + temp.nombre);
                return;
            }
            temp = temp.siguiente;
        } while (temp != actual);

        System.out.println("No se encontró el cliente con código " + codigo);
    }

    // Mostrar cuántos clientes hay pendientes
    public void contarClientes() {
        if (actual == null) {
            System.out.println("No hay clientes pendientes.");
            return;
        }
        int contador = 0;
        NodoCliente temp = actual;
        do {
            contador++;
            temp = temp.siguiente;
        } while (temp != actual);
        System.out.println("Clientes pendientes: " + contador);
    }

    // Mostrar lista completa
    public void mostrarLista() {
        if (actual == null) {
            System.out.println("Lista vacía.");
            return;
        }
        NodoCliente temp = actual;
        System.out.println("Lista de clientes pendientes:");
        do {
            System.out.println("Código: " + temp.codigo + " | Nombre: " + temp.nombre);
            temp = temp.siguiente;
        } while (temp != actual);
    }
}
/*Contiene la lógica de inserción, atención, eliminación y conteo.*/

 
