package EjerciciosTema29;
 
public class Prueba {
    public static void main(String[] args) {
        // Objeto de la clase Persona
        System.out.println("=== Datos Personales ===");
        Persona persona = new Persona();
        persona.cargarDatos();
        persona.imprimirDatos();

        // Objeto de la clase Empleado
        System.out.println("\n=== Datos del Empleado ===");
        Empleado empleado = new Empleado();
        empleado.cargarDatos();
        empleado.cargarSueldo();
        empleado.imprimirDatos();
        empleado.imprimirSueldo();
    }
}
