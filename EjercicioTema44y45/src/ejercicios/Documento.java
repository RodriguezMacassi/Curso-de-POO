/*3. Cola de impresión
Crea una cola enlazada para gestionar trabajos de impresión.
Cada nodo almacenará:
Nombre del documento. 
Número de páginas. 
El programa deberá permitir:
Añadir un documento a la cola. 
Imprimir el primer documento. 
Mostrar todos los documentos pendientes. 
Calcular el total de páginas pendientes. */
 package ejercicios;

class NodoDocumento {
    String nombre;
    int paginas;
    NodoDocumento sig;

    public NodoDocumento(String n, int p) {
        nombre = n;
        paginas = p;
        sig = null;
    }
}