 package ejercicios;

import java.util.Scanner;

public class ColaPedidosMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ColaPedidos cola = new ColaPedidos();
        int op;

        do {
            System.out.println("\n1. Insertar pedido");
            System.out.println("2. Procesar pedido");
            System.out.println("3. Mostrar cola");
            System.out.println("4. Pendientes");
            System.out.println("5. Salir");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    System.out.print("Código: ");
                    String cod = sc.nextLine();
                    System.out.print("Cliente: ");
                    String cli = sc.nextLine();
                    System.out.print("Importe: ");
                    double imp = sc.nextDouble();
                    cola.encolar(cod, cli, imp);
                    break;

                case 2:
                    NodoPedido p = cola.procesar();
                    System.out.println(p == null ? "No hay pedidos" :
                            "Procesado: " + p.codigo + " - " + p.cliente);
                    break;

                case 3:
                    cola.mostrar();
                    break;

                case 4:
                    System.out.println("Pendientes: " + cola.pendientes());
                    break;
            }
        } while (op != 5);
        
        sc.close();
    }
}

