package ejercicio1;
public class MainCanciones {
    public static void main(String[] args) {

        ListaReproduccion lista = new ListaReproduccion();

        lista.insertarInicio(101, 180);
        lista.insertarFinal(202, 210);
        lista.insertarFinal(303, 150);

        System.out.println("Lista completa:");
        lista.mostrarLista();

        System.out.println("\nCanción actual:");
        lista.mostrarActual();

        System.out.println("\nSiguiente canción:");
        lista.siguienteCancion();
        lista.mostrarActual();

        System.out.println("\nAnterior canción:");
        lista.anteriorCancion();
        lista.mostrarActual();
    }
}

