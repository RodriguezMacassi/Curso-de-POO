/*Lista enlazada: imprimir impares en bajada y pares en subida*/
package Ejercicio5;
class Nodo {
    int dato;
    Nodo sig;

    public Nodo(int d) {
        dato = d;
        sig = null;
    }
}

public class Ejercicio5 {
    Nodo inicio = null;

    public void insertarInicio(int d) {
        Nodo nuevo = new Nodo(d);
        nuevo.sig = inicio;
        inicio = nuevo;
    }

    public void imprimirRec(Nodo n, int pos) {
        if (n == null) return;

        if (pos % 2 != 0) System.out.println("Impar: " + n.dato);

        imprimirRec(n.sig, pos + 1);

        if (pos % 2 == 0) System.out.println("Par: " + n.dato);
    }

    public static void main(String[] args) {
        Ejercicio5 lista = new Ejercicio5();
        lista.insertarInicio(5);
        lista.insertarInicio(10);
        lista.insertarInicio(15);
        lista.insertarInicio(20);

        lista.imprimirRec(lista.inicio, 1);
    }
}

