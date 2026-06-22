 /*1.	Desarrolla una aplicación que simule una lista de reproducción musical utilizando una lista circular doblemente encadenada.
Cada nodo almacenará:
•	Código de canción. 
•	Duración en segundos. 
El programa deberá permitir:
•	Insertar canciones al principio. 
•	Insertar canciones al final. 
•	Mostrar la lista completa. 
•	Reproducir la canción siguiente. 
•	Reproducir la canción anterior. 
•	Mostrar la canción actual. 
Objetivo: Aprovechar la ventaja de recorrer la lista indefinidamente en ambos sentidos.
*/
package ejercicio1;

class NodoCancion {
    int codigo;
    int duracion;
    NodoCancion siguiente;
    NodoCancion anterior;

    public NodoCancion(int codigo, int duracion) {
        this.codigo = codigo;
        this.duracion = duracion;
        this.siguiente = this.anterior = null;
    }
}

/*Sustentación técnica
Estructura circular: el último nodo apunta al primero y viceversa, permitiendo recorrer indefinidamente.

Doble enlace: facilita moverse hacia adelante o atrás sin reiniciar la lista.

Ventaja: simula perfectamente una lista de reproducción continua.*/