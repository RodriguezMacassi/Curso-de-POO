package ejercicio2;
class NodoVigilante {
    String nombre;
    int id;
    NodoVigilante siguiente;
    NodoVigilante anterior;

    public NodoVigilante(String nombre, int id) {
        this.nombre = nombre;
        this.id = id;
        this.siguiente = this.anterior = null;
    }
}
