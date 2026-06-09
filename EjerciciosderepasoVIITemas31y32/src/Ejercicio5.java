/*Crear un formulario principal que:
Herede de JFrame. 
Tenga dimensiones de 800x600. 
Cambie automáticamente su título dependiendo de la hora del sistema
 (“Buenos días”, “Buenas tardes” o “Buenas noches”). 
Impida modificar el tamaño. 
Se abra centrado en pantalla. 
 * */
 import javax.swing.*;
import java.time.LocalTime;

public class Ejercicio5 extends JFrame {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public Ejercicio5() {

        LocalTime hora = LocalTime.now();
        int h = hora.getHour();

        String titulo;

        if (h >= 6 && h < 12) {
            titulo = "Buenos días";
        } else if (h >= 12 && h < 20) {
            titulo = "Buenas tardes";
        } else {
            titulo = "Buenas noches";
        }

        setTitle(titulo);

        setSize(800, 600);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
    }

    public static void main(String[] args) {
        Ejercicio5 ventana = new Ejercicio5();
        ventana.setVisible(true);
    }
}