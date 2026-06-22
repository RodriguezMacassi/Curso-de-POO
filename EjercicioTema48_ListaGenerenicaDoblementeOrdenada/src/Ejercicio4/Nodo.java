/*4. Crea un reproductor musical basado en una lista doblemente encadenada.

Cada canción contendrá:

· Título.

· Artista.

· Duración.

El sistema permitirá:

1. Añadir canciones a la lista.

2. Eliminar canciones.

3. Reproducir la siguiente canción.

4. Reproducir la canción anterior.

5. Mostrar la lista completa.

6. Buscar canciones por artista.

Ejemplo

Imagine Bohemian Rhapsody Hotel California Yesterday

El usuario podrá moverse libremente entre canciones.*/
package Ejercicio4;

class Nodo<T> {
    T info;
    Nodo<T> sig, ant;

    public Nodo(T info) {
        this.info = info;
        this.sig = null;
        this.ant = null;
    }
}

