package ejercicios;
import java.util.Scanner;


public class Ejercicio16_PromedioCursos {

    private float[] cursoA;
    private float[] cursoB;

    public void cargar() {
        Scanner teclado = new Scanner(System.in);
        cursoA = new float[5];
        cursoB = new float[5];

        System.out.println("=== Notas del curso A ===");
        for (int i = 0; i < cursoA.length; i++) {
            System.out.print("Nota del alumno " + (i + 1) + ": ");
            cursoA[i] = teclado.nextFloat();
        }

        System.out.println("\n=== Notas del curso B ===");
        for (int i = 0; i < cursoB.length; i++) {
            System.out.print("Nota del alumno " + (i + 1) + ": ");
            cursoB[i] = teclado.nextFloat();
        }

        teclado.close();
    }

    private float promedio(float[] curso) {
        float suma = 0;
        for (float nota : curso) {
            suma += nota;
        }
        return suma / curso.length;
    }

    public void compararPromedios() {
        float promedioA = promedio(cursoA);
        float promedioB = promedio(cursoB);

        System.out.println("\nPromedio curso A: " + promedioA);
        System.out.println("Promedio curso B: " + promedioB);

        if (promedioA > promedioB) {
            System.out.println("El curso A obtuvo el mayor promedio general.");
        } else if (promedioB > promedioA) {
            System.out.println("El curso B obtuvo el mayor promedio general.");
        } else {
            System.out.println("Ambos cursos tienen el mismo promedio.");
        }
    }

    public static void main(String[] args) {
    	Ejercicio16_PromedioCursos pc = new Ejercicio16_PromedioCursos();
        pc.cargar();
        pc.compararPromedios();
    }
}
