/*Ejercicio 3
Confeccionar una aplicación visual para un “Panel de Control Industrial”:
Crear un JFrame de 1000x700. 
Simular diferentes zonas del panel utilizando colores de fondo. 
Cambiar el título automáticamente cuando la ventana pierda o recupere foco (simulado). 
Mostrar mensajes distintos dependiendo del tamaño actual de la ventana. 

 * */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PanelIndustrial extends JFrame implements ActionListener {

    private JButton btnSimularPerderFoco, btnSimularGanarFoco;
    private JLabel infoTamaño;

    public PanelIndustrial() {

        setLayout(null);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Zonas de colores (simulación de panel)
        JPanel zona1 = new JPanel();
        zona1.setBackground(Color.DARK_GRAY);
        zona1.setBounds(0, 0, 1000, 150);
        add(zona1);

        JPanel zona2 = new JPanel();
        zona2.setBackground(Color.GRAY);
        zona2.setBounds(0, 150, 500, 550);
        add(zona2);

        JPanel zona3 = new JPanel();
        zona3.setBackground(Color.LIGHT_GRAY);
        zona3.setBounds(500, 150, 500, 550);
        add(zona3);

        btnSimularPerderFoco = new JButton("Simular perder foco");
        btnSimularPerderFoco.setBounds(20, 160, 180, 30);
        add(btnSimularPerderFoco);
        btnSimularPerderFoco.addActionListener(this);

        btnSimularGanarFoco = new JButton("Simular ganar foco");
        btnSimularGanarFoco.setBounds(220, 160, 180, 30);
        add(btnSimularGanarFoco);
        btnSimularGanarFoco.addActionListener(this);

        infoTamaño = new JLabel();
        infoTamaño.setBounds(20, 200, 400, 30);
        add(infoTamaño);

        actualizarTituloYMensaje();
    }

    private void actualizarTituloYMensaje() {
        int w = getWidth();
        int h = getHeight();

        String mensaje;
        if (w >= 1000 && h >= 700) {
            mensaje = "Tamaño óptimo de operación.";
        } else if (w < 800 || h < 600) {
            mensaje = "Tamaño reducido: visualización limitada.";
        } else {
            mensaje = "Tamaño intermedio.";
        }

        infoTamaño.setText("Tamaño actual: " + w + "x" + h + " - " + mensaje);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSimularPerderFoco) {
            setTitle("Panel de Control Industrial - SIN FOCO");
        }
        if (e.getSource() == btnSimularGanarFoco) {
            setTitle("Panel de Control Industrial - EN OPERACIÓN");
        }
        actualizarTituloYMensaje();
    }

    public static void main(String[] args) {
        new PanelIndustrial().setVisible(true);
    }
}
