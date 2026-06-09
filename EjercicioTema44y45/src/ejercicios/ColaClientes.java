 package ejercicios;

class ColaClientes {
    private NodoCliente frente, fin;
    private int tamaño;

    public void encolar(int tiempoServicio) {
        NodoCliente nuevo = new NodoCliente(tiempoServicio);
        if (fin == null) frente = fin = nuevo;
        else {
            fin.sig = nuevo;
            fin = nuevo;
        }
        tamaño++;
    }

    public Integer desencolar() {
        if (frente == null) return null;
        int t = frente.tiempoServicio;
        frente = frente.sig;
        if (frente == null) fin = null;
        tamaño--;
        return t;
    }

    public int tamaño() {
        return tamaño;
    }

    public boolean vacia() {
        return frente == null;
    }
}