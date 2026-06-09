package ejercicios;
import java.util.Scanner;
public class MainAlmacen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaAlmacen lista = new ListaAlmacen();
        int opcion;

        do {
            System.out.println("\n--- MENÚ DE ALMACÉN ---");
            System.out.println("1. Insertar cantidad en posición");
            System.out.println("2. Borrar cantidad agotada");
            System.out.println("3. Buscar cantidad determinada");
            System.out.println("4. Mostrar cantidad de productos registrados");
            System.out.println("5. Mostrar cantidad mayor almacenada");
            System.out.println("6. Extraer cantidad y mostrar valor eliminado");
            System.out.println("7. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Cantidad a insertar: ");
                    int cantidad = sc.nextInt();
                    System.out.print("Posición: ");
                    int pos = sc.nextInt();
                    lista.insertar(cantidad, pos);
                    break;
                case 2:
                    System.out.print("Posición a borrar: ");
                    pos = sc.nextInt();
                    lista.borrar(pos);
                    break;
                case 3:
                    System.out.print("Cantidad a buscar: ");
                    cantidad = sc.nextInt();
                    lista.buscar(cantidad);
                    break;
                case 4:
                    lista.cantidadProductos();
                    break;
                case 5:
                    lista.cantidadMayor();
                    break;
                case 6:
                    System.out.print("Posición a extraer: ");
                    pos = sc.nextInt();
                    lista.extraer(pos);
                    break;
                case 7:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 7);

        sc.close();
    }
}

