 package ejercicios;

class ColaPersona {
    private NodoPersona frente, fin;

    public void encolar(String nombre) {
        NodoPersona nuevo = new NodoPersona(nombre);
        if (fin == null) frente = fin = nuevo;
        else {
            fin.sig = nuevo;
            fin = nuevo;
        }
    }

    public String atender() {
        if (frente == null) return null;
        String n = frente.nombre;
        frente = frente.sig;
        if (frente == null) fin = null;
        return n;
    }

    public void mostrar() {
        NodoPersona aux = frente;
        while (aux != null) {
            System.out.println(aux.nombre);
            aux = aux.sig;
        }
    }

    public boolean vacia() {
        return frente == null;
    }
}
