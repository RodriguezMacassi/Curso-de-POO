package ejercicios;
import java.util.Scanner;

public class Ejercicio_TemperaturaPaises {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
 
		        Scanner sc = new Scanner(System.in);

		        String[] paises = new String[4];
		        double[][] temperaturas = new double[4][3];
		        double[] mediasTrimestrales = new double[4];

		        // a) Cargar nombres y temperaturas
		        System.out.println("Carga de países y sus temperaturas mensuales:");

		        for (int i = 0; i < 4; i++) {
		            System.out.print("\nIngrese nombre del país " + (i + 1) + ": ");
		            paises[i] = sc.next();

		            System.out.println("Ingrese las 3 temperaturas medias mensuales de " + paises[i] + ":");
		            for (int j = 0; j < 3; j++) {
		                System.out.print("Mes " + (j + 1) + ": ");
		                temperaturas[i][j] = sc.nextDouble();
		            }
		        }

		        // b) Imprimir nombres y temperaturas mensuales
		        System.out.println("\n--- Temperaturas mensuales cargadas ---");
		        for (int i = 0; i < 4; i++) {
		            System.out.print(paises[i] + ": ");
		            for (int j = 0; j < 3; j++) {
		                System.out.print(temperaturas[i][j] + "  ");
		            }
		            System.out.println();
		        }

		        // c) Calcular temperatura media trimestral
		        for (int i = 0; i < 4; i++) {
		            double suma = 0;
		            for (int j = 0; j < 3; j++) {
		                suma += temperaturas[i][j];
		            }
		            mediasTrimestrales[i] = suma / 3.0;
		        }

		        // d) Imprimir medias trimestrales
		        System.out.println("\n--- Temperatura media trimestral por país ---");
		        for (int i = 0; i < 4; i++) {
		            System.out.println(paises[i] + ": " + mediasTrimestrales[i]);
		        }

		        // e) País con mayor media trimestral
		        double mayor = mediasTrimestrales[0];
		        String paisMayor = paises[0];

		        for (int i = 1; i < 4; i++) {
		            if (mediasTrimestrales[i] > mayor) {
		                mayor = mediasTrimestrales[i];
		                paisMayor = paises[i];
		            }
		        }

		        System.out.println("\nPaís con mayor temperatura media trimestral:");
		        System.out.println(paisMayor + " con " + mayor);

		        sc.close();
		    }
		}