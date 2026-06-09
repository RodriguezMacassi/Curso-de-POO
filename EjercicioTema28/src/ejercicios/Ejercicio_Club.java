 package ejercicios;

import java.util.Scanner;

public class Ejercicio_Club {
    private Ejercicio_Socio socio1, socio2, socio3;

    public Ejercicio_Club(Scanner sc) {
        socio1 = new Ejercicio_Socio(sc);
        socio2 = new Ejercicio_Socio(sc);
        socio3 = new Ejercicio_Socio(sc);
    }

    public void socioMasAntiguo() {
        System.out.println("\n--- Información de socios ---");
        socio1.mostrarInfo();
        socio2.mostrarInfo();
        socio3.mostrarInfo();

        Ejercicio_Socio mayor = socio1;
        if (socio2.retornarAntiguedad() > mayor.retornarAntiguedad()) {
            mayor = socio2;
        }
        if (socio3.retornarAntiguedad() > mayor.retornarAntiguedad()) {
            mayor = socio3;
        }

        System.out.println("\nEl socio con mayor antigüedad es: " + mayor.retornarNombre());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Ejercicio_Club club = new Ejercicio_Club(sc);
        club.socioMasAntiguo();
        sc.close();
    }
}
