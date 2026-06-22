/*Codigo Java(De una sola Clase)
 * 2. Diseña un programa que almacene códigos numéricos de productos en un árbol binario ordenado.

El usuario podrá:

· Insertar productos.

· Buscar un código concreto.

· Indicar si el producto existe o no.

Ejemplo

Árbol:

500 ├── 300 └── 800

Búsqueda: 800

Resultado: Producto encontrado.*/
package Ejercicios_2;

public class Nodo {
    int codigo;
    Nodo izquierda, derecha;

    // Constructor
    public Nodo(int codigo) {
        this.codigo = codigo;
        izquierda = derecha = null;
    }

    // Insertar un producto en el árbol
    public Nodo insertar(Nodo raiz, int codigo) {
        if (raiz == null) {
            raiz = new Nodo(codigo);
        } else if (codigo < raiz.codigo) {
            raiz.izquierda = insertar(raiz.izquierda, codigo);
        } else if (codigo > raiz.codigo) {
            raiz.derecha = insertar(raiz.derecha, codigo);
        }
        return raiz;
    }

    // Buscar un código concreto
    public boolean buscar(Nodo raiz, int codigo) {
        if (raiz == null) {
            return false;
        } else if (codigo == raiz.codigo) {
            return true;
        } else if (codigo < raiz.codigo) {
            return buscar(raiz.izquierda, codigo);
        } else {
            return buscar(raiz.derecha, codigo);
        }
    }

    // Mostrar el árbol en forma simple
    public void mostrar(Nodo raiz, String prefijo) {
        if (raiz != null) {
            System.out.println(prefijo + raiz.codigo);
            if (raiz.izquierda != null)
                mostrar(raiz.izquierda, prefijo + "├── ");
            if (raiz.derecha != null)
                mostrar(raiz.derecha, prefijo + "└── ");
        }
    }

    // Método principal
    public static void main(String[] args) {
        Nodo arbol = new Nodo(0);
        Nodo raiz = null;

        int[] codigos = {500, 300, 800};
        System.out.println("Árbol:");
        for (int c : codigos) {
            raiz = arbol.insertar(raiz, c);
        }
        arbol.mostrar(raiz, "");

        int buscarCodigo = 800;
        System.out.println("\nBúsqueda: " + buscarCodigo);

        if (arbol.buscar(raiz, buscarCodigo)) {
            System.out.println("Resultado: Producto encontrado.");
        } else {
            System.out.println("Resultado: Producto no encontrado.");
        }
    }
}
/*Salida Esperada
 * Árbol:
 
500
├── 300
└── 800

Búsqueda: 800
Resultado: Producto encontrado.
Representacion Visual del Arbol

        500
       /   \
     300   800
🌳 Paso a paso del árbol de productos
🔹 Códigos introducidos: 500, 300, 800
500

Es el primer código → se convierte en la raíz del árbol.

Código
500
300

Es menor que 500 → se coloca a la izquierda.

Código
    500
   /
 300
800

Es mayor que 500 → se coloca a la derecha.

Código
    500
   /   \
 300   800

Búsqueda del código 800
El programa recorre el árbol así:

Comienza en la raíz (500).

800 > 500 → se mueve a la derecha.

Llega al nodo 800.

Coincide con el código buscado → ✅ Producto encontrado.

Explicación del funcionamiento del código
Método	Qué hace	Ejemplo
insertar()	Coloca cada código en su posición correcta (izquierda si es menor, derecha si es mayor).	Inserta 300 → va a la izquierda de 500
buscar()	Recorre el árbol comparando el código buscado con cada nodo.	Busca 800 → va a la derecha de 500 y lo encuentra
mostrar()	Imprime el árbol con símbolos para visualizar la jerarquía.	Muestra 500 ├── 300 └── 800


Resultado final
Código
Árbol:
500
├── 300
└── 800

Búsqueda: 800
Resultado: Producto encontrado.
*/

