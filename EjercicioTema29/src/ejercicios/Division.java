 package ejercicios;

public class Division extends Operacion {
    // Método para realizar la división
    public void operar() {
        if (valor2 != 0) {
            resultado = valor1 / valor2;
        } else {
            System.out.println("Error: no se puede dividir entre cero.");
            resultado = 0;
        }
    }
}
