/*5. Desarrolla una aplicación para gestionar alumnos mediante una lista doblemente encadenada.

Cada alumno tendrá:

· DNI.

· Nombre.

· Nota media.

El programa deberá:

1. Insertar alumnos manteniendo el orden alfabético por nombre.

2. Mostrar la lista en orden ascendente.

3. Mostrar la lista en orden descendente.

4. Buscar alumnos por DNI.

5. Eliminar alumnos.

6. Mostrar el alumno con la mejor nota.

Ejemplo

Ana Carlos María Pedro

La lista deberá mantenerse siempre ordenada.*/
package Ejercicio5;
class Nodo<T> {
    T info;
    Nodo<T> sig, ant;

    public Nodo(T info) {
        this.info = info;
        this.sig = null;
        this.ant = null;
    }
}
