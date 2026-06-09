package ejercicios;
import javax.swing.JFrame;

public class VentanaEjercicios1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 

        JFrame ventana = new JFrame("Ejercicio 1 - Ventana fija");

        ventana.setSize(1024, 450);
        ventana.setResizable(false);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        ventana.setVisible(true);
    }
}
