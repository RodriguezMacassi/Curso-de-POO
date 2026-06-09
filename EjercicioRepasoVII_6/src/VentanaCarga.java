/*¿Qué hace esta clase?
Muestra un mensaje de carga. 
Muestra una barra de progreso. 
Tiene un método actualizarBarra() para ir aumentando el porcentaje. */
  import javax.swing.*;
import java.awt.*;

public class VentanaCarga extends JFrame {

    JProgressBar barra;
    JLabel porcentaje;
    JLabel mensaje;

    public VentanaCarga() {

        setTitle("Cargando sistema...");
        setSize(450, 250);
        setLocationRelativeTo(null);
        setResizable(false);

        // IMPORTANTE: esta ventana NO debe cerrar la aplicación
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(null);

        // Fondo profesional
        getContentPane().setBackground(new Color(30, 30, 30));

        // Mensaje dinámico
        mensaje = new JLabel("Iniciando...", SwingConstants.CENTER);
        mensaje.setForeground(Color.WHITE);
        mensaje.setBounds(50, 20, 350, 30);
        add(mensaje);

        // Barra de progreso
        barra = new JProgressBar(0, 100);
        barra.setBounds(50, 80, 350, 30);
        barra.setStringPainted(false);
        add(barra);

        // Porcentaje
        porcentaje = new JLabel("0%", SwingConstants.CENTER);
        porcentaje.setForeground(Color.WHITE);
        porcentaje.setBounds(50, 120, 350, 30);
        add(porcentaje);
    }

    public void actualizar(int valor, String texto) {
        barra.setValue(valor);
        porcentaje.setText(valor + "%");
        mensaje.setText(texto);
    }
}



/*import javax.swing.*;

public class VentanaCarga extends JFrame {

    public VentanaCarga() {
        setTitle("Cargando sistema...");
        setSize(300, 150);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel mensaje = new JLabel("Iniciando, por favor espere...");
        mensaje.setBounds(50, 40, 200, 30);
        add(mensaje);
    }
}
*/
/*
 Qué hace esta clase:
Hereda de JFrame → es una ventana. 
Configura tamaño, centrado, no redimensionable. 
Muestra un JLabel con el texto de carga. */
 