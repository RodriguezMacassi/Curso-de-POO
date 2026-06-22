package Ejercicio4;

public class Principal {
    public static void main(String[] args) {
        ListaSimple lista = new ListaSimple();

        // Insertar elementos
        lista.insertarInicio(3);
        lista.insertarInicio(7);
        lista.insertarInicio(10);
        lista.insertarInicio(5);

        // Mostrar lista
        lista.mostrarLista();

        // Calcular suma total
        System.out.println("Resultado: Suma total = " + lista.sumarValores());
    }
}
/*Salida esperada
Código
Lista: 5 → 10 → 7 → 3
Resultado: Suma total = 25
Cómo funciona
Cada nodo aporta su valor (dato) más la suma de los nodos siguientes.

Cuando llega al final (nodo == null), retorna 0.

La recursión acumula los valores hasta obtener la suma total.*/