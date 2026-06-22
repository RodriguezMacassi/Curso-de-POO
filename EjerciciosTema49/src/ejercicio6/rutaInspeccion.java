
/*6.	Crea una lista circular doblemente encadenada de puntos de inspección de una fábrica.
Cada nodo almacenará:
•	Código del punto. 
•	Descripción. 
El programa deberá:
•	Insertar puntos de inspección. 
•	Mostrar la ruta completa. 
•	Comenzar una inspección desde cualquier nodo. 
•	Avanzar un número determinado de posiciones. 
•	Retroceder un número determinado de posiciones. 
•	Determinar cuántos pasos son necesarios para regresar al punto inicial. 
Ampliación: Mostrar visualmente el recorrido realizado indicando los puntos visitados.
 * Contiene la lógica de inserción, recorrido y desplazamiento.*/

package ejercicio6;

class RutaInspeccion {
    NodoInspeccion actual;

    public RutaInspeccion() {
        actual = null;
    }

    // Insertar punto de inspección
    public void insertarPunto(int codigo, String descripcion) {
        NodoInspeccion nuevo = new NodoInspeccion(codigo, descripcion);
        if (actual == null) {
            actual = nuevo;
            actual.siguiente = actual.anterior = actual;
        } else {
            NodoInspeccion ultimo = actual.anterior;
            nuevo.siguiente = actual;
            nuevo.anterior = ultimo;
            ultimo.siguiente = nuevo;
            actual.anterior = nuevo;
        }
    }

    // Mostrar ruta completa
    public void mostrarRuta() {
        if (actual == null) {
            System.out.println("No hay puntos de inspección.");
            return;
        }
        NodoInspeccion temp = actual;
        System.out.println("Ruta completa de inspección:");
        do {
            System.out.println("Código: " + temp.codigo + " | Descripción: " + temp.descripcion);
            temp = temp.siguiente;
        } while (temp != actual);
    }

    // Comenzar inspección desde cualquier nodo
    public void comenzarDesde(int codigo) {
        if (actual == null) return;
        NodoInspeccion temp = actual;
        do {
            if (temp.codigo == codigo) {
                actual = temp;
                System.out.println("Comenzando inspección desde: " + actual.descripcion);
                return;
            }
            temp = temp.siguiente;
        } while (temp != actual);
        System.out.println("No se encontró el punto con código " + codigo);
    }

    // Avanzar n posiciones
    public void avanzar(int pasos) {
        if (actual == null) return;
        for (int i = 0; i < pasos; i++) actual = actual.siguiente;
        System.out.println("Avanzado " + pasos + " posiciones. Punto actual: " + actual.descripcion);
    }

    // Retroceder n posiciones
    public void retroceder(int pasos) {
        if (actual == null) return;
        for (int i = 0; i < pasos; i++) actual = actual.anterior;
        System.out.println("Retrocedido " + pasos + " posiciones. Punto actual: " + actual.descripcion);
    }

    // Determinar cuántos pasos son necesarios para regresar al punto inicial
    public void pasosParaRegresar() {
        if (actual == null) {
            System.out.println("No hay puntos definidos.");
            return;
        }
        int contador = 0;
        NodoInspeccion temp = actual.siguiente;
        while (temp != actual) {
            contador++;
            temp = temp.siguiente;
        }
        System.out.println("Pasos necesarios para regresar al punto inicial: " + contador);
    }
}

