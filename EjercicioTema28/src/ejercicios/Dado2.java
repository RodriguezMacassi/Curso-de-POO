 package ejercicios;

public class Dado2 {
    private int valor;

    // Método para tirar el dado
    public void tirar() {
        valor = 1 + (int)(Math.random() * 6);
    }

    // Mostrar el valor del dado
    public void imprimir() {
        System.out.println("Valor del dado: " + valor);
    }

    // Retornar el valor del dado
    public int retornarValor() {
        return valor;
    }
}
