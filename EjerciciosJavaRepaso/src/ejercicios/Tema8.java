//Tema 8. Condicionales anidadas
//3. Pide tres notas de un alumno, calcula la media y muestra: “Excelente” si es mayor o igual que 9,
//“Aprobado” si está entre 5 y 8, y “Suspenso” si es menor que 5.

 package ejercicios;

import java.util.Scanner;

public class Tema8 {

    public static void main(String[] args) {
         
        try (Scanner sc = new Scanner(System.in)) {
            
            double nota1, nota2, nota3, promedio;

            System.out.print("Nota 1: ");
            nota1 = sc.nextDouble();
            System.out.print("Nota 2: ");
            nota2 = sc.nextDouble();
            System.out.print("Nota 3: ");
            nota3 = sc.nextDouble();

            promedio = (nota1 + nota2 + nota3) / 3;

            System.out.println("La nota media es: " + promedio);

            if (promedio >= 9) {
                System.out.println("Excelente");
            } else if (promedio >= 5) {
                System.out.println("Aprobado");
            } else {
                System.out.println("Suspenso");
                
                sc.close();
            }
        }
    }
}

 