 package ejercicios;

import java.util.Scanner;

public class PilaNumerosMenuMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pila pila = new Pila();   // ← AQUÍ creas la pila
        int opcion;

        do {
            System.out.println("\n--- MENÚ PILA ---");
            System.out.println("1. Insertar número");
            System.out.println("2. Extraer número");
            System.out.println("3. Mostrar pila");
            System.out.println("4. Cantidad de elementos");
            System.out.println("5. ¿Está vacía?");
            System.out.println("6. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Número a insertar: ");
                    int num = sc.nextInt();
                    pila.insertar(num);   // usamos el objeto pila
                    break;

                case 2:
                    Integer extraido = pila.extraer();
                    if (extraido == null)
                        System.out.println("La pila está vacía.");
                    else
                        System.out.println("Extraído: " + extraido);
                    break;

                case 3:
                    pila.mostrar();
                    break;

                case 4:
                    System.out.println("Elementos: " + pila.cantidad());
                    break;

                case 5:
                    System.out.println(pila.estaVacia() ? "Sí, está vacía." : "No, contiene elementos.");
                    break;

                case 6:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 6);

        sc.close();
    }
}


/*Resumen mental para examen
Nodo: guarda dato + puntero al siguiente.

Pila:

atributo Nodo cima

insertar: nuevo nodo → apunta a la antigua cima → actualizas cima.

extraer: lees cima → mueves cima a cima.siguiente.

main:

creas Pila pila = new Pila();

menú con switch

cada opción llama a pila.insertar, pila.extraer, etc.*/


/*¿Qué busca EXACTAMENTE el ejercicio 1?
El objetivo del ejercicio NO es hacer un menú.
El objetivo REAL es que demuestres que entiendes cómo funciona una estructura dinámica tipo PILA implementada manualmente con nodos enlazados.

El menú solo es un vehículo para obligarte a usar la pila en diferentes situaciones.

🧠 Concepto clave que quieren evaluar
Una pila (stack) es una estructura LIFO:

Last

In

First

Out

Es decir:
👉 El último elemento que entra es el primero que sale.

Y quieren que lo implementes sin arrays, sin listas, sin colecciones, solo con:

Nodo

Punteros

Enlaces

Operaciones básicas de una pila

🧩 ¿Qué operaciones debe tener tu pila?
insertar() → push

extraer() → pop

mostrar() → recorrer nodos

cantidad() → contador

estaVacia() → cima == null

Estas son las operaciones fundamentales de una pila enlazada.

🏗️ ¿Qué estructura quieren que construyas?
Una pila enlazada funciona así:

Código
   [cima] → [Nodo último insertado]
                 ↓
              [Nodo anterior]
                 ↓
              [Nodo anterior]
                 ↓
                null
Cada nodo tiene:

un dato

un puntero al siguiente nodo

🎓 ¿Qué está evaluando el profesor?
✔️ 1. Que entiendes memoria dinámica
No usas arrays → usas nodos creados con new.

✔️ 2. Que entiendes enlaces
Cada nodo apunta al siguiente.

✔️ 3. Que entiendes punteros
La pila se gestiona moviendo la referencia cima.

✔️ 4. Que entiendes LIFO
Insertas por arriba, extraes por arriba.

✔️ 5. Que sabes separar responsabilidades
Clase Nodo → estructura mínima

Clase Pila → lógica de la pila

Clase Main → interacción con el usuario

✔️ 6. Que sabes recorrer una estructura enlazada
mostrar() recorre nodo por nodo.

🧠 ¿Cómo explicarlo de forma profesional?
Aquí tienes una explicación lista para examen, entrevista o defensa:

“El ejercicio busca que el alumno implemente una estructura dinámica tipo pila utilizando nodos enlazados.
La pila se gestiona mediante una referencia llamada cima, que siempre apunta al último nodo insertado.
Cada operación modifica únicamente esta referencia, lo que garantiza el comportamiento LIFO.
No se utilizan arrays ni colecciones, porque el objetivo es comprender cómo funcionan las estructuras dinámicas en memoria, 
cómo se enlazan nodos y cómo se recorren.
El menú simplemente permite probar las operaciones fundamentales: insertar, extraer, mostrar, contar y verificar si está vacía.”

Esto es exactamente lo que un profesor quiere escuchar.

¿Qué mejoras profesionales podrías proponer?
Si te piden justificar mejoras, puedes decir:

 1. Manejo de excepciones
En vez de devolver null en extraer(), lanzar una excepción EmptyStackException.

 2. Encapsulamiento más estricto
Hacer Nodo una clase interna privada dentro de Pila.

3. Genéricos
Convertir la pila en Pila<T> para que funcione con cualquier tipo de dato.

 4. Método peek()
Añadir un método para ver el elemento de la cima sin extraerlo.

5. Validación de entrada en el menú
Evitar que el usuario rompa el programa introduciendo letras.

Estas mejoras demuestran madurez técnica.
 Si quieres, te preparo:
Una explicación formal para entregar como trabajo.
Una defensa oral como si estuvieras en examen.
Una versión mejorada profesional con genéricos y excepciones.
 

*/
