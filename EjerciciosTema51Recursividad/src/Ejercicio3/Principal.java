package Ejercicio3;

public class Principal {
    public static void main(String[] args) {
        ListaSimple lista = new ListaSimple();

        // Insertar elementos
        lista.insertarInicio(18);
        lista.insertarInicio(9);
        lista.insertarInicio(4);
        lista.insertarInicio(7);
        lista.insertarInicio(12);

        // Mostrar lista
        lista.mostrarLista();

        // Mostrar cantidad total de nodos
        System.out.println("Resultado: La lista contiene " + lista.contarNodos() + " nodos.");
    }
}
/*Salida esperada
Código
Lista: 12 → 7 → 4 → 9 → 18
Resultado: La lista contiene 5 nodos.
Cómo funciona
Cada vez que se inserta un nodo, se coloca al principio de la lista.

El método contarRecursivo() se llama con el primer nodo (cabeza).

Por cada nodo, suma 1 y llama al siguiente.

Cuando llega a null, retorna 0 y la recursión se resuelve acumulando el total.*/