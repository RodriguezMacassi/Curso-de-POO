package ejercicios;

class Cola {
    private Nodo frente;
    private Nodo fin;

    public Cola() {
        frente = fin = null;
    }

    public void encolar(int dato) {
        Nodo nuevo = new Nodo(dato);
        if (fin == null) {
            frente = fin = nuevo;
        } else {
            fin.siguiente = nuevo;
            fin = nuevo;
        }
    }

    public Integer desencolar() {
        if (frente == null) return null;
        int valor = frente.dato;
        frente = frente.siguiente;
        if (frente == null) fin = null;
        return valor;
    }

    public boolean vacia() {
        return frente == null;
    }

    public void imprimir() {
        Nodo aux = frente;
        while (aux != null) {
            System.out.println(aux.dato);
            aux = aux.siguiente;
        }
    }
}
