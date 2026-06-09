 package ejercicios;

class PilaChar {
    private NodoChar cima;

    public void push(char c) {
        NodoChar nuevo = new NodoChar(c);
        nuevo.sig = cima;
        cima = nuevo;
    }

    public Character pop() {
        if (cima == null) return null;
        char c = cima.dato;
        cima = cima.sig;
        return c;
    }

    public boolean vacia() {
        return cima == null;
    }
}

