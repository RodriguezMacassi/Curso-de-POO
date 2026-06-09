import javax.swing.*;
import java.awt.event.*;

public class Ventanas extends JFrame implements ActionListener {

    private JButton abrir1, abrir2;

    public Ventanas() {
        setLayout(null);

        abrir1 = new JButton("Abrir Ventana 1");
        abrir1.setBounds(30, 50, 150, 30);
        add(abrir1);
        abrir1.addActionListener(this);

        abrir2 = new JButton("Abrir Ventana 2");
        abrir2.setBounds(200, 50, 150, 30);
        add(abrir2);
        abrir2.addActionListener(this);

        setTitle("Ventanas");
        setSize(400, 180);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == abrir1) new JFrame("Ventana 1").setVisible(true);
        if (e.getSource() == abrir2) new JFrame("Ventana 2").setVisible(true);
    }

    public static void main(String[] args) {
        new Ventanas().setVisible(true);
    }
}
