//Tema 12. Bucle do while
//7. Crea un programa que pida calificaciones hasta introducir -1.
//Al finalizar, debe mostrar la media de las notas introducidas y cuántas son aprobadas.
package ejercicios;

import java.util.Scanner;

public class Tema12 {

	public static void main(String[] args) {
		
		try (Scanner sc = new Scanner(System.in)) {
		 
			            double nota;
			            double suma = 0;
			            int contador = 0;
			            int aprobadas = 0;
 
			       
                /* Bucle do‑while:
			    se ejecuta al menos una vez 👉 */do {
							                System.out.print("Introduce una calificación (-1 para finalizar): ");
								                nota = sc.nextDouble();
	
/* Solo procesar si no es el valor de salida👉 */ if (nota != -1) {  
							                    suma += nota;
							                    contador++;
							                    if (nota >= 5) {
							                        aprobadas++;
								                    }
							                }
								            } while (nota != -1);
					
								            if (contador > 0) {
								                double media = suma / contador;
								                System.out.println("\nMedia de las notas: " + media);
								                System.out.println("Cantidad de aprobadas: " + aprobadas);
								            } else {
								                System.out.println("No se introdujeron calificaciones válidas.");
								                
								                sc.close();
			            }
			        }
			    }  
	        }
 