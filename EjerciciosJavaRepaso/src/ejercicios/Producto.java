/* Tema 14. Clases y objetos
9. Diseña una clase Producto con los atributos nombre, 
precio y unidades. Debe tener métodos para cargar datos, imprimirlos y mostrar el importe total del producto.
*/
 
package ejercicios;

import java.util.Scanner;

// Clase Producto
public class Producto{
	
	  
    // Atributos
    private String nombre;
    private double precio;
    private int unidades;
    

    // Método para cargar datos
    public void cargarDatos() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Introduce el nombre del producto: ");
            nombre = sc.nextLine();
            System.out.print("Introduce el precio del producto: ");
            precio = sc.nextDouble();
            System.out.print("Introduce las unidades del producto: ");
            unidades = sc.nextInt();
        }
    }

    // Método para imprimir los datos
    public void imprimirDatos() {
        System.out.println("\nDatos del producto:");
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: " + precio);
        System.out.println("Unidades: " + unidades);
    }

    // Método para calcular el importe total
    public double calcularImporteTotal() {
        return precio * unidades;
    }

    // Método principal para probar la clase
    public static void main(String[] args) {
        Producto p = new Producto();
        p.cargarDatos();
        p.imprimirDatos();
        System.out.println("Importe total del producto: " + p.calcularImporteTotal());
        
        
    }
   }
    
    
 
