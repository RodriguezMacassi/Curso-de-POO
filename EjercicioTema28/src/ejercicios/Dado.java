package ejercicios;


public class Dado {
    private int valor;

    // Método para tirar el dado (genera un número aleatorio entre 1 y 6)
    public void tirar() {
        valor = 1 + (int)(Math.random() * 6);
    }

    // Método para imprimir el valor del dado
    public void imprimir() {
        System.out.println("Valor del dado: " + valor);
    }

    // Método para retornar el valor del dado
    public int retornarValor() {
        return valor;
    }
}

