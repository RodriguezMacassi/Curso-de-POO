 /*Ejercicio 2
Desarrollar un programa que cree una ventana principal para un “Sistema de Inventario”:
Tamaño 650x400. 
Fondo de color personalizado. 
Título dinámico con el nombre del usuario. 
Cierre completo de la aplicación al pulsar la X. */
import javax.swing.*;
import java.awt.*;   // Para colores

public class Ejercicio2 extends JFrame {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public Ejercicio2(String usuario) {

        setTitle("Sistema de Inventario - " + usuario);  // Título dinámico
        setSize(650, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(200, 230, 255)); // Fondo azul claro
    }

    public static void main(String[] args) {
        Ejercicio2 ventana = new Ejercicio2("Eduardo Macassi");
        ventana.setVisible(true);
    }
}