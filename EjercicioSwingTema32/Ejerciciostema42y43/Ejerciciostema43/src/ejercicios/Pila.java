 package ejercicios;

class Pila {
    private Nodo cima;
    private int contador;

    public Pila() {
        cima = null;
        contador = 0;
    }

    public void insertar(int dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = cima;  // el nuevo apunta al que era la cima
        cima = nuevo;            // ahora la cima es el nuevo
        contador++;
    }

    public Integer extraer() {
        if (cima == null) {
            return null;         // pila vacía
        }
        int valor = cima.dato;
        cima = cima.siguiente;   // movemos la cima al siguiente
        contador--;
        return valor;
    }

    public void mostrar() {
        if (cima == null) {
            System.out.println("La pila está vacía.");
            return;
        }
        System.out.println("Contenido de la pila (cima → fondo):");
        Nodo aux = cima;
        while (aux != null) {
            System.out.println(aux.dato);
            aux = aux.siguiente;
        }
    }

    public int cantidad() {
        return contador;
    }

    public boolean estaVacia() {
        return cima == null;
    }
}

/*Puntos clave:

Aquí no hay lógica de pila, solo menú y llamadas a pila.

Pila pila = new Pila(); es la línea que crea la estructura enlazada.

Cada opción del menú llama a un método de Pila.*/