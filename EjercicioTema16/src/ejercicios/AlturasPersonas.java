package ejercicios;

import java.util.Scanner;

public class AlturasPersonas {


	 
		    private float[] alturas; // Vector para almacenar las alturas

		    // Método para cargar las alturas
		    public void cargar() {
		        Scanner teclado = new Scanner(System.in);
		        alturas = new float[5]; // Definimos el tamaño del vector

		        for (int i = 0; i < alturas.length; i++) {
		            System.out.print("Ingrese la altura de la persona " + (i + 1) + ": ");
		            alturas[i] = teclado.nextFloat();
		        }
		        teclado.close();
		    }

		    // Método para calcular el promedio
		    public float calcularPromedio() {
		        float suma = 0;
		        for (float altura : alturas) {
		            suma += altura;
		        }
		        return suma / alturas.length;
		    }

		    // Método para contar cuántas personas son más altas y más bajas que el promedio
		    public void compararConPromedio() {
		        float promedio = calcularPromedio();
		        int masAltas = 0, masBajas = 0;

		        for (float altura : alturas) {
		            if (altura > promedio) {
		                masAltas++;
		            } else if (altura < promedio) {
		                masBajas++;
		            }
		        }

		        System.out.println("\nPromedio de alturas: " + promedio);
		        System.out.println("Personas más altas que el promedio: " + masAltas);
		        System.out.println("Personas más bajas que el promedio: " + masBajas);
		    }
		        
		     
		        public static void main(String[] args) {
		            AlturasPersonas grupo = new AlturasPersonas();
		            grupo.cargar();
		            grupo.compararConPromedio();
		    

		 
		    }
		}
