package ejercicios;

public class JuegoDeDados {
    private Dado dado1, dado2, dado3;

    // Constructor
    public JuegoDeDados() {
        dado1 = new Dado();
        dado2 = new Dado();
        dado3 = new Dado();
    }

    // Método para jugar
    public void jugar() {
        dado1.tirar();
        dado2.tirar();
        dado3.tirar();

        dado1.imprimir();
        dado2.imprimir();
        dado3.imprimir();

        if (dado1.retornarValor() == dado2.retornarValor() && 
            dado2.retornarValor() == dado3.retornarValor()) {
            System.out.println("¡Ganó!");
        } else {
            System.out.println("Perdió.");
        }
    }

    // Método principal
    public static void main(String[] args) {
        JuegoDeDados juego = new JuegoDeDados();
        juego.jugar();
    }
}
