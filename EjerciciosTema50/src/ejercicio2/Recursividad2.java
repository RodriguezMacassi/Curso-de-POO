/*Problema 2:

Implementación de un método recursivo que reciba un parámetro de tipo entero y luego llame en forma recursiva con el valor del parámetro menos 1.
*/
package ejercicio2;

public class Recursividad2 {

    void imprimir(int x) {
        if (x > 0) { // condición base: detener cuando x sea 0 o negativo
            System.out.println(x);
            imprimir(x - 1); // llamada recursiva
        }
    }

    public static void main(String[] ar) {
        Recursividad2 re = new Recursividad2();
        re.imprimir(5); // imprime 5, 4, 3, 2, 1
    }
}

