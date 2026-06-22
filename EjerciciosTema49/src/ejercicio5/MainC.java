package ejercicio5;

public class MainC {

	public class Main {
	    public static void main(String[] args) {
	        ListaClientes cola = new ListaClientes();

	        cola.insertarCliente(1, "Laura");
	        cola.insertarCliente(2, "José");
	        cola.insertarCliente(3, "María");

	        cola.mostrarLista();
	        cola.mostrarActual();
	        cola.atenderCliente();
	        cola.clienteAnterior();
	        cola.eliminarCliente(2);
	        cola.contarClientes();
	        cola.mostrarLista();
	    }
	}

}
/*Sustentación técnica
Circularidad: el último cliente enlaza con el primero, simulando una cola que nunca termina.

Doble enlace: permite moverse hacia adelante o atrás sin reiniciar la lista.

Ventaja: simula atención continua sin estructuras adicionales.

Complejidad: inserción y eliminación son O(1) si se conoce el nodo, y O(n) si se busca por código.

Aplicación práctica: gestión de colas en sistemas de atención, turnos o procesos automáticos.*/