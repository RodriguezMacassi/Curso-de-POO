package Ejercicio2;

public class Principal {
    public static void main(String[] args) {
        ListaSimple lista = new ListaSimple();

        // Insertar nodos al principio
        lista.insertarInicio(20);
        lista.insertarInicio(15);
        lista.insertarInicio(3);
        lista.insertarInicio(8);

        // Mostrar lista en orden normal
        lista.mostrarNormal();

        // Mostrar lista en orden inverso (recursivo)
        lista.mostrarInverso();
    }
}

/*Cómo funciona
Cada vez que insertas un nodo, se coloca al principio de la lista.

mostrarNormal() recorre la lista de principio a fin.

mostrarInverso() llama recursivamente a mostrarInversoRecursivo() para imprimir desde el último nodo hacia atrás.*/