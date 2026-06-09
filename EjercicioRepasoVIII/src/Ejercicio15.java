/*
 Ejercicio 15
Desarrollar una calculadora de notas:
Introducir cinco calificaciones mediante JTextField. 
Calcular media. 
Mostrar nota máxima y mínima. 
Indicar si el alumno aprueba o suspende. 
Mostrar un resumen completo en etiquetas y título. 
 */
 import javax.swing.*;
import java.awt.event.*;

public class Ejercicio15 extends JFrame implements ActionListener {

    private JTextField n1, n2;
    private JButton sumar;
    private JLabel resultado;

    public Ejercicio15() {

        setLayout(null);

        n1 = new JTextField();
        n1.setBounds(30, 30, 120, 30);
        add(n1);

        n2 = new JTextField();
        n2.setBounds(170, 30, 120, 30);
        add(n2);

        sumar = new JButton("Sumar");
        sumar.setBounds(30, 80, 260, 30);
        add(sumar);
        sumar.addActionListener(this);

        resultado = new JLabel("Resultado:");
        resultado.setBounds(30, 130, 260, 30);
        add(resultado);

        setTitle("Ejercicio 15 - Suma");
        setSize(330, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    public void actionPerformed(ActionEvent e) {

        try {
            int a = Integer.parseInt(n1.getText());
            int b = Integer.parseInt(n2.getText());
            resultado.setText("Resultado: " + (a + b));
        } catch (NumberFormatException ex) {
            resultado.setText("Error: ingrese números válidos");
        }
    }

    public static void main(String[] args) {
        new Ejercicio15().setVisible(true);
    }
}
