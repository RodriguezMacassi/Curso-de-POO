import javax.swing.*;
import java.awt.event.*;

public class Iconos extends JFrame implements ActionListener {

    private JButton boton;

    public Iconos() {
        setLayout(null);

        boton = new JButton(new ImageIcon("icono.png"));
        boton.setBounds(50, 40, 128, 128);
        add(boton);
        boton.addActionListener(this);

        setTitle("Botón con Icono");
        setSize(250, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        JOptionPane.showMessageDialog(this, "Has presionado el botón con icono.");
    }

    public static void main(String[] args) {
        new Iconos().setVisible(true);
    }
}
