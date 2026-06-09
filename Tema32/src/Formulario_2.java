 import javax.swing.*;

public class Formulario_2 extends JFrame {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public Formulario_2() {
        setLayout(null);

        JLabel titulo = new JLabel("Mi Programa Profesional");
        titulo.setBounds(20, 20, 300, 30);
        add(titulo);

        JLabel version = new JLabel("Versión 1.0");
        version.setBounds(20, 300, 200, 30);
        add(version);

        setSize(400, 400);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        Formulario ventana = new Formulario();
        ventana.setVisible(true);
    }
}

