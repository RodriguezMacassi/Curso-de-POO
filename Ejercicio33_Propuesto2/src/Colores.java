import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Colores extends JFrame implements ActionListener {

    private JButton rojo, verde, azul;

    public Colores() {
        setLayout(null);

        rojo = new JButton("Rojo");
        rojo.setBounds(20, 50, 100, 30);
        add(rojo);
        rojo.addActionListener(this);

        verde = new JButton("Verde");
        verde.setBounds(140, 50, 100, 30);
        add(verde);
        verde.addActionListener(this);

        azul = new JButton("Azul");
        azul.setBounds(260, 50, 100, 30);
        add(azul);
        azul.addActionListener(this);

        setTitle("Cambiar Color");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == rojo) getContentPane().setBackground(Color.RED);
        if (e.getSource() == verde) getContentPane().setBackground(Color.GREEN);
        if (e.getSource() == azul) getContentPane().setBackground(Color.BLUE);
    }

    public static void main(String[] args) {
        new Colores().setVisible(true);
    }
}
