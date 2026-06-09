/*Ejercicio 1
Crear una aplicación que muestre una ventana titulada “Agenda Personal” con tamaño 500x300 píxeles.
 La ventana no podrá redimensionarse y deberá aparecer centrada aproximadamente en pantalla.
 * */ 
 import javax.swing.*;

public class Ejercicio1 extends JFrame {

    /**
	 * 
	 */
	private static final long serialVersionUID = 8542563508437905489L;

	public Ejercicio1() {
        setTitle("Agenda Personal");
        setSize(500, 300);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        Ejercicio1 ventana = new Ejercicio1();
        ventana.setVisible(true);
    }
}
