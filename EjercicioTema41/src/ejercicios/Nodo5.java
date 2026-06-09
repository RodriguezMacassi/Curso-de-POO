/*Ejercicio 5. Buscar un elemento
Desarrolla un programa que:
· Permita almacenar números enteros en una lista enlazada
· Solicite un número al usuario
· Indique si dicho número existe o no dentro de la lista
Ejemplo:
Número buscado: 12 Resultado: Elemento encontrado
o bien:
Resultado: Elemento no encontrado*/

 package ejercicios;

import java.util.Scanner;

public class Nodo5 {
    int info;       // información del nodo
    Nodo5 sig;      // referencia al siguiente nodo

    // Constructor
    public Nodo5(int i) {
        info = i;
        sig = null;
    }

    public static void main(String[] args) {
        Nodo5 raiz = null; // lista vacía

        // Insertar varios nodos al principio
        raiz = insertarAlPrincipio(raiz, 5);
        raiz = insertarAlPrincipio(raiz, 10);
        raiz = insertarAlPrincipio(raiz, 12);
        raiz = insertarAlPrincipio(raiz, 20);
        raiz = insertarAlPrincipio(raiz, 25);

        // Mostrar la lista
        System.out.print("Lista actual: ");
        mostrarLista(raiz);

        // Solicitar número al usuario
        Scanner sc = new Scanner(System.in);
        System.out.print("\nIngrese el número a buscar: ");
        int buscado = sc.nextInt();

        // Buscar el número
        boolean encontrado = buscarElemento(raiz, buscado);

        // Mostrar resultado
        if (encontrado) {
            System.out.println("Resultado: Elemento encontrado");
        } else {
            System.out.println("Resultado: Elemento no encontrado");
        }

        sc.close();
    }

    // Método para insertar al principio
    public static Nodo5 insertarAlPrincipio(Nodo5 raiz, int valor) {
        Nodo5 nuevo = new Nodo5(valor);
        nuevo.sig = raiz;
        raiz = nuevo;
        return raiz;
    }

    // Método para mostrar la lista
    public static void mostrarLista(Nodo5 raiz) {
        Nodo5 actual = raiz;
        while (actual != null) {
            System.out.print(actual.info + " ");
            actual = actual.sig;
        }
    }

    // Método para buscar un elemento
    public static boolean buscarElemento(Nodo5 raiz, int valor) {
        Nodo5 actual = raiz;
        while (actual != null) {
            if (actual.info == valor) {
                return true; // encontrado
            }
            actual = actual.sig;
        }
        return false; // no encontrado
    }
}

/*Explicación visual
Supón que la lista contiene:

Código
[25 | →] → [20 | →] → [12 | →] → [10 | →] → [5 | *]
Si el usuario busca el número 12, el programa recorre cada nodo hasta encontrarlo y muestra:

Código
Resultado: Elemento encontrado
Si busca 8, recorre toda la lista y muestra:

Código
Resultado: Elemento no encontrado
Salida esperada
Código
Lista actual: 25 20 12 10 5 
Ingrese el número a buscar: 12
Resultado: Elemento encontrado*/