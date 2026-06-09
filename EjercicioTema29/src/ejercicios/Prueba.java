 package ejercicios;

public class Prueba {
    public static void main(String[] args) {
        System.out.println("=== SUMA ===");
        Suma suma = new Suma();
        suma.cargar1();
        suma.cargar2();
        suma.operar();
        suma.mostrarResultado();

        System.out.println("\n=== RESTA ===");
        Resta resta = new Resta();
        resta.cargar1();
        resta.cargar2();
        resta.operar();
        resta.mostrarResultado();
        
        System.out.println("\n=== MULTIPLICACION ===");
        Multiplicacion  Multiplicacion = new Multiplicacion();
        Multiplicacion.cargar1();
        Multiplicacion.cargar2();
        Multiplicacion .operar();
        Multiplicacion .mostrarResultado();
        
        System.out.println("\n=== DIVISION ===");
        Division Division = new Division();
        Division.cargar1();
        Division.cargar2();
        Division.operar();
        Division.mostrarResultado();
        
        
    }
}
