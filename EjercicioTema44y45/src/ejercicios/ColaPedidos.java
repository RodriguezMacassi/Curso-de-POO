 package ejercicios;

class ColaPedidos {
    private NodoPedido frente, fin;
    private int contador;

    public void encolar(String codigo, String cliente, double importe) {
        NodoPedido nuevo = new NodoPedido(codigo, cliente, importe);
        if (fin == null) frente = fin = nuevo;
        else {
            fin.sig = nuevo;
            fin = nuevo;
        }
        contador++;
    }

    public NodoPedido procesar() {
        if (frente == null) return null;
        NodoPedido p = frente;
        frente = frente.sig;
        if (frente == null) fin = null;
        contador--;
        return p;
    }

    public void mostrar() {
        NodoPedido aux = frente;
        while (aux != null) {
            System.out.println(aux.codigo + " - " + aux.cliente + " - " + aux.importe);
            aux = aux.sig;
        }
    }

    public int pendientes() {
        return contador;
    }

    public boolean vacia() {
        return frente == null;
    }
}