/*3. Implementa un árbol binario ordenado que almacene nombres de empleados.

El programa deberá:

· Insertar los nombres.

· Mostrar los empleados en orden alfabético utilizando recorrido entreorden.

Ejemplo

Entradas:

Luis Ana Pedro Carlos Marta

Salida:

Ana Carlos Luis Marta Pedro*/

package Ejercicios_3;
public class Nodo {
    String nombre;
    Nodo izquierda, derecha;

    // Constructor
    public Nodo(String nombre) {
        this.nombre = nombre;
        izquierda = derecha = null;
    }

    // Insertar un nombre en el árbol
    public Nodo insertar(Nodo raiz, String nombre) {
        if (raiz == null) {
            raiz = new Nodo(nombre);
        } else if (nombre.compareToIgnoreCase(raiz.nombre) < 0) {
            raiz.izquierda = insertar(raiz.izquierda, nombre);
        } else if (nombre.compareToIgnoreCase(raiz.nombre) > 0) {
            raiz.derecha = insertar(raiz.derecha, nombre);
        }
        return raiz;
    }

    // Recorrido entreorden (inorden)
    public void entreorden(Nodo raiz) {
        if (raiz != null) {
            entreorden(raiz.izquierda);
            System.out.print(raiz.nombre + " ");
            entreorden(raiz.derecha);
        }
    }

    // Mostrar el árbol con ramas
    public void mostrar(Nodo raiz, String prefijo) {
        if (raiz != null) {
            System.out.println(prefijo + raiz.nombre);
            if (raiz.izquierda != null)
                mostrar(raiz.izquierda, prefijo + "├── ");
            if (raiz.derecha != null)
                mostrar(raiz.derecha, prefijo + "└── ");
        }
    }

    // Método principal
    public static void main(String[] args) {
        Nodo arbol = new Nodo("");
        Nodo raiz = null;

        String[] empleados = {"Luis", "Ana", "Pedro", "Carlos", "Marta"};
        System.out.print("Entradas: ");
        for (String e : empleados) {
            System.out.print(e + " ");
            raiz = arbol.insertar(raiz, e);
        }
        System.out.println("\n\nÁrbol:");
        arbol.mostrar(raiz, "");

        System.out.print("\nSalida entreorden (alfabético): ");
        arbol.entreorden(raiz);
    }
}

/*Salida esperada
Código
Entradas: Luis Ana Pedro Carlos Marta
Salida entreorden: Ana Carlos Luis Marta Pedro

Paso a paso del árbol
Luis → raíz del árbol.

Ana → va a la izquierda (porque “Ana” < “Luis”).

Pedro → va a la derecha (porque “Pedro” > “Luis”).

Carlos → menor que “Luis” pero mayor que “Ana” → derecha de “Ana”.

Marta → mayor que “Luis” pero menor que “Pedro” → izquierda de “Pedro”.

El árbol queda así:

Código

        Luis
       /    \
     Ana    Pedro
       \     /
      Carlos Marta
Recorrido entreorden (alfabético)
Izquierda → Nodo → Derecha  
→ Ana → Carlos → Luis → Marta → Pedro*/