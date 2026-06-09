 package ejercicios;

class NodoCliente {
    int tiempoServicio;
    NodoCliente sig;

    public NodoCliente(int tiempoServicio) {
        this.tiempoServicio = tiempoServicio;
        this.sig = null;
    }
}
