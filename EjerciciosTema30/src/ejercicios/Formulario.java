package ejercicios;
import javax.swing.*; // Importa las clases Swing


public class Formulario extends JFrame {
	
    private JLabel label1;

    public Formulario() {
        setLayout(null); // Desactiva el layout automático

        label1 = new JLabel("Hola Mundo."); // Crea la etiqueta
        label1.setBounds(10, 20, 200, 30);  // Posición y tamaño
        add(label1);                        // Agrega la etiqueta al formulario
    }

    public static void main(String[] args) {
        Formulario formulario1 = new Formulario();
        formulario1.setBounds(10, 10, 400, 300); // Posición y tamaño de la ventana
        formulario1.setVisible(true);            // Muestra la ventana
        formulario1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Cierra correctamente
    }
}
