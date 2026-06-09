 package ejercicios;

class ColaImpresion {
    private NodoDocumento frente, fin;

    public void encolar(String nombre, int paginas) {
        NodoDocumento nuevo = new NodoDocumento(nombre, paginas);
        if (fin == null) frente = fin = nuevo;
        else {
            fin.sig = nuevo;
            fin = nuevo;
        }
    }

    public NodoDocumento imprimir() {
        if (frente == null) return null;
        NodoDocumento doc = frente;
        frente = frente.sig;
        if (frente == null) fin = null;
        return doc;
    }

    public void mostrar() {
        NodoDocumento aux = frente;
        while (aux != null) {
            System.out.println(aux.nombre + " (" + aux.paginas + " páginas)");
            aux = aux.sig;
        }
    }

    public int totalPaginas() {
        int total = 0;
        NodoDocumento aux = frente;
        while (aux != null) {
            total += aux.paginas;
            aux = aux.sig;
        }
        return total;
    }
}
