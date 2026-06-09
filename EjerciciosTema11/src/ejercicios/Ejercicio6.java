/* 6. Escribir un programa que pida ingresar coordenadas (x,y) que representan puntos en el plano.

Informar cuántos puntos se han ingresado en el primer,
 segundo, tercer y cuarto cuadrante. 
 Al comenzar el programa se pide que se ingrese la cantidad de puntos a procesar */
package ejercicios;
import java.util.Scanner;

public class Ejercicio6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	    Scanner sc = new Scanner(System.in);
        int c1 = 0, c2 = 0, c3 = 0, c4 = 0;
        System.out.print("Cantidad de puntos: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese X e Y: ");
            int x = sc.nextInt();
            int y = sc.nextInt();
            if (x > 0 && y > 0) c1++;
            else if (x < 0 && y > 0) c2++;
            else if (x < 0 && y < 0) c3++;
            else if (x > 0 && y < 0) c4++;
        }
        System.out.println("C1: " + c1 + ", C2: " + c2 + ", C3: " + c3 + ", C4: " + c4);
        sc.close();
	}

}
