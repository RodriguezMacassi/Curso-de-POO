package ejercicios;
import java.util.Scanner;

public class Tema17NotasAlumnos {
 
 
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("¿Cuántos alumnos? ");
	        int n = sc.nextInt();

	        double[] notas = new double[n];

	        for (int i = 0; i < n; i++) {
	            System.out.print("Nota " + (i+1) + ": ");
	            notas[i] = sc.nextDouble();
	        }

	        double suma = 0;
	        for (double nota : notas) suma += nota;

	        double media = suma / n;

	        int aprobados = 0, superiores = 0;
	        for (double nota : notas) {
	            if (nota >= 5) aprobados++;
	            if (nota > media) superiores++;
	        }

	        System.out.println("Media: " + media);
	        System.out.println("Aprobados: " + aprobados);
	        System.out.println("Superiores a la media: " + superiores);
	        
	        sc.close();
	    }
	}


 