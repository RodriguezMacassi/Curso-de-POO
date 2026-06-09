/*Escribir un programa que solicite la carga de números por teclado, obtener su promedio. 
 * Finalizar la carga de valores cuando se cargue el valor 0.

Cuando la finalización depende de algún valor ingresado por el operador conviene el empleo de la estructura do while,
por lo menos se cargará un valor (en el caso más extremo se carga 0, que indica la finalización de la carga de valores)    */

package ejercicio;

import java.util.Scanner;

public class Ejercicio2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int valor;
        int suma = 0;
        int cant = 0;
        double promedio;

        do {
            System.out.print("Ingrese un número (0 para finalizar): ");
            valor = sc.nextInt();

            if (valor != 0) {
                suma += valor;
                cant++;
            }
        } while (valor != 0);

        if (cant != 0) {
            // En Java, para obtener decimales, dividimos entre un double
            promedio = (double) suma / cant;
            System.out.println("El promedio es: " + promedio);
        } else {
            System.out.println("No se ingresaron valores.");
        }

        sc.close();
     

    }
}
/*
                Scanner sc = new Scanner(System.in);
        
        int suma,cant,valor,promedio;

        suma=0;

        cant=0;

        do {

        System.out.print("Ingrese un valor (0 para finalizar):");

        valor=teclado.nextInt();

        if (valor!=0) {

        suma=suma+valor;

        cant++;

        }

        } while (valor!=0);

        if (cant!=0) {

        promedio=suma/cant;

        System.out.print("El promedio de los valores ingresados es:");

        System.out.print(promedio);

        } else {

        System.out.print("No se ingresaron valores.");

        }*/

        }
        
    

