package ejercicios;

import java.util.Scanner;

public class ColaImpresionMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ColaImpresion cola = new ColaImpresion();
        int op;

        do {
            System.out.println("\n1. Añadir documento");
            System.out.println("2. Imprimir documento");
            System.out.println("3. Mostrar cola");
            System.out.println("4. Total páginas");
            System.out.println("5. Salir");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    System.out.print("Nombre: ");
                    String n = sc.nextLine();
                    System.out.print("Páginas: ");
                    int p = sc.nextInt();
                    cola.encolar(n, p);
                    break;

                case 2:
                    NodoDocumento d = cola.imprimir();
                    System.out.println(d == null ? "Cola vacía" : "Imprimiendo: " + d.nombre);
                    break;

                case 3:
                    cola.mostrar();
                    break;

                case 4:
                    System.out.println("Total páginas: " + cola.totalPaginas());
                    break;
            }
        } while (op != 5);
        
        sc.close();
    }
}
