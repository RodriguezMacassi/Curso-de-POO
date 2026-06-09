import javax.swing.*;
import java.awt.event.*;

public class Sumar extends JFrame implements ActionListener {

    private JButton sumar, restar;
    private JLabel resultado;
    private int valor = 0;

    public Sumar() {
        setLayout(null);

        sumar = new JButton("+");
        sumar.setBounds(30, 50, 60, 30);
        add(sumar);
        sumar.addActionListener(this);

        restar = new JButton("-");
        restar.setBounds(110, 50, 60, 30);
        add(restar);
        restar.addActionListener(this);

        resultado = new JLabel("Valor: 0");
        resultado.setBounds(30, 100, 200, 30);
        add(resultado);

        setTitle("Sumar y Restar");
        setSize(220, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == sumar) valor++;
        if (e.getSource() == restar) valor--;
        resultado.setText("Valor: " + valor);
    }

    public static void main(String[] args) {
        new Sumar().setVisible(true);
    }
}