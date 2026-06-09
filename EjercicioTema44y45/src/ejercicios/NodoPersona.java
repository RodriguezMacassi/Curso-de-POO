/*2. Simulación de cola de espera
Desarrolla un programa que simule una cola de personas esperando turno.
Cada nodo almacenará el nombre de una persona.
El programa deberá:
Añadir personas al final de la cola. 
Atender a la primera persona de la cola. 
Mostrar todas las personas pendientes. 
Avisar si no queda nadie esperando. S*/
package ejercicios;

class NodoPersona {
    String nombre;
    NodoPersona sig;

    public NodoPersona(String n) {
        nombre = n;
        sig = null;
    }

 
	}

