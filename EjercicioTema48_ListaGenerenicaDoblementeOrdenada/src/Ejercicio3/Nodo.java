/*3. Implementa un navegador web simplificado utilizando una lista doblemente encadenada.

Cada nodo almacenará:
· URL.
· Título de la página.

El programa deberá permitir:
1. Visitar una nueva página.
2. Retroceder a la página anterior.
3. Avanzar a la página siguiente.
4. Mostrar la página actual.
5. Mostrar todo el historial de navegación.
Ejemplo
www.google.com www.wikipedia.org www.oracle.com www.github.com
El usuario podrá desplazarse hacia atrás y hacia delante como en un navegador real.*/

package Ejercicio3;
class Nodo<T> {
    T info;
    Nodo<T> sig, ant;

    public Nodo(T info) {
        this.info = info;
        this.sig = null;
        this.ant = null;
    }
}
