package ejercicios;

import java.util.Scanner;

public class Empresa {
  
    private String[] nombres;
    private double[] sueldos;
    private char[] categorias;
    private Scanner teclado;

    public Empresa() {
        teclado = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de empleados: ");
        int n = teclado.nextInt();
        teclado.nextLine();

        nombres = new String[n];
        sueldos = new double[n];
        categorias = new char[n];
    }

    public void cargarNombres() {
        for (int i = 0; i < nombres.length; i++) {
            System.out.print("Nombre del empleado " + (i + 1) + ": ");
            nombres[i] = teclado.nextLine();
        }
    }

    public void cargarSueldos() {
        for (int i = 0; i < sueldos.length; i++) {
            System.out.print("Sueldo de " + nombres[i] + ": ");
            sueldos[i] = teclado.nextDouble();
        }
    }

    public void cargarCategorias() {
        for (int i = 0; i < categorias.length; i++) {
            System.out.print("Categoría de " + nombres[i] + " (A/B/C): ");
            categorias[i] = Character.toUpperCase(teclado.next().charAt(0));
        }
    }

    public void mostrarSegundoMayor() {
        double mayor = Double.MIN_VALUE;
        double segundo = Double.MIN_VALUE;
        String nomMayor = "", nomSegundo = "";

        for (int i = 0; i < sueldos.length; i++) {
            if (sueldos[i] > mayor) {
                segundo = mayor;
                nomSegundo = nomMayor;
                mayor = sueldos[i];
                nomMayor = nombres[i];
            } else if (sueldos[i] > segundo && sueldos[i] != mayor) {
                segundo = sueldos[i];
                nomSegundo = nombres[i];
            }
        }

        System.out.println("\nMayor sueldo: " + nomMayor + " → " + mayor);
        System.out.println("Segundo mayor sueldo: " + nomSegundo + " → " + segundo);
    }

    public void aplicarAumentos() {
        for (int i = 0; i < sueldos.length; i++) {
            switch (categorias[i]) {
                case 'A': sueldos[i] *= 1.20; break;
                case 'B': sueldos[i] *= 1.10; break;
                case 'C': sueldos[i] *= 1.05; break;
            }
        }
        System.out.println("\nAumentos aplicados correctamente.");
    }

    public void ordenarPorSueldo() {
        for (int i = 0; i < sueldos.length - 1; i++) {
            for (int j = 0; j < sueldos.length - 1 - i; j++) {
                if (sueldos[j] < sueldos[j + 1]) {
                    double auxS = sueldos[j];
                    sueldos[j] = sueldos[j + 1];
                    sueldos[j + 1] = auxS;

                    String auxN = nombres[j];
                    nombres[j] = nombres[j + 1];
                    nombres[j + 1] = auxN;

                    char auxC = categorias[j];
                    categorias[j] = categorias[j + 1];
                    categorias[j + 1] = auxC;
                }
            }
        }
        System.out.println("\nEmpleados ordenados por sueldo (descendente).");
    }

    public void compararSueldos() {
        System.out.print("Ingrese el nombre del primer empleado: ");
        teclado.nextLine();
        String n1 = teclado.nextLine();

        System.out.print("Ingrese el nombre del segundo empleado: ");
        String n2 = teclado.nextLine();

        double s1 = -1, s2 = -1;

        for (int i = 0; i < nombres.length; i++) {
            if (nombres[i].equalsIgnoreCase(n1)) s1 = sueldos[i];
            if (nombres[i].equalsIgnoreCase(n2)) s2 = sueldos[i];
        }

        if (s1 == -1 || s2 == -1) {
            System.out.println("Uno de los empleados no existe.");
            return;
        }

        if (s1 == s2)
            System.out.println("Ambos empleados tienen el MISMO sueldo.");
        else
            System.out.println("Los sueldos son diferentes.");
    }

    public void buscarEmpleado() {
        System.out.print("Ingrese el nombre a buscar: ");
        teclado.nextLine();
        String buscado = teclado.nextLine();

        for (int i = 0; i < nombres.length; i++) {
            if (nombres[i].equalsIgnoreCase(buscado)) {
                System.out.println("\nEmpleado encontrado:");
                System.out.println("Nombre: " + nombres[i]);
                System.out.println("Sueldo: " + sueldos[i]);
                System.out.println("Categoría: " + categorias[i]);
                return;
            }
        }
        System.out.println("Empleado no encontrado.");
    }

    public void menu() {
        int opcion;
        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Mostrar mayor y segundo mayor sueldo");
            System.out.println("2. Aplicar aumentos");
            System.out.println("3. Ordenar por sueldo");
            System.out.println("4. Comparar sueldos");
            System.out.println("5. Buscar empleado");
            System.out.println("6. Salir");
            System.out.print("Opción: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1: mostrarSegundoMayor(); break;
                case 2: aplicarAumentos(); break;
                case 3: ordenarPorSueldo(); break;
                case 4: compararSueldos(); break;
                case 5: buscarEmpleado(); break;
            }
        } while (opcion != 6);
    }

    public static void main(String[] args) {
        Empresa emp = new Empresa();
        emp.cargarNombres();
        emp.cargarSueldos();
        emp.cargarCategorias();
        emp.menu();
    }
}
