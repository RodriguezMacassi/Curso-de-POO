package Ejercicio1;

public class Ejercicio1 {
    public static void main(String[] args) {
        ListaDoblementeEnlazada<Integer> lista = new ListaDoblementeEnlazada<>();

        lista.insertarInicio(10);
        lista.insertarFinal(20);
        lista.insertarFinal(30);
        lista.insertarSegundo(15);
        lista.insertarAnteultimo(25);

        lista.mostrar();
        System.out.println("Cantidad de nodos: " + lista.cantidad());

        lista.borrarSegundo();
        lista.borrarMayor();
        lista.mostrar();

        System.out.println("¿Está vacía? " + lista.vacia());
        System.out.println("¿Contiene el número 20? " + lista.buscar(20));
    }
}

