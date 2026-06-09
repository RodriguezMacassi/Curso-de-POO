 import javax.swing.*;
import java.awt.event.*;

public class Mensajes extends JFrame implements ActionListener {

    private JButton saludo, despedida;

    public Mensajes() {
        setLayout(null);

        saludo = new JButton("Saludar");
        saludo.setBounds(30, 50, 120, 30);
        add(saludo);
        saludo.addActionListener(this);

        despedida = new JButton("Despedir");
        despedida.setBounds(170, 50, 120, 30);
        add(despedida);
        despedida.addActionListener(this);

        setTitle("Mensajes");
        setSize(330, 180);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == saludo)
            JOptionPane.showMessageDialog(this, "Hola, bienvenido!");
        if (e.getSource() == despedida)
            JOptionPane.showMessageDialog(this, "Hasta luego!");
    }

    public static void main(String[] args) {
        new Mensajes().setVisible(true);
    }
}