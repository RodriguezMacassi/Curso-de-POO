 package ejercicios;

import java.util.Scanner;

public class ColaEsperaMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ColaPersona cola = new ColaPersona();
        int op;

        do {
            System.out.println("\n1. Añadir persona");
            System.out.println("2. Atender persona");
            System.out.println("3. Mostrar cola");
            System.out.println("4. Salir");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    System.out.print("Nombre: ");
                    cola.encolar(sc.nextLine());
                    break;

                case 2:
                    String atendido = cola.atender();
                    System.out.println(atendido == null ? "No hay personas" : "Atendido: " + atendido);
                    break;

                case 3:
                    cola.mostrar();
                    break;
            }
        } while (op != 4);
        
        sc.close();
    }
}
