/*Swing - JButton
Ejercicio 9
Crear una calculadora básica con botones:
Sumar. 
Restar. 
Multiplicar. 
Dividir. 
Cada botón deberá modificar el título del JFrame mostrando el resultado de la operación realizada.*/
 import javax.swing.*;
import java.awt.event.*;

public class Ejercicio9 extends JFrame implements ActionListener {

    private JButton sumar, restar, multiplicar, dividir;
    private int a = 20, b = 5; // valores simulados

    public Ejercicio9() {

        setLayout(null);

        sumar = new JButton("Sumar");
        sumar.setBounds(30, 40, 120, 30);
        add(sumar);
        sumar.addActionListener(this);

        restar = new JButton("Restar");
        restar.setBounds(170, 40, 120, 30);
        add(restar);
        restar.addActionListener(this);

        multiplicar = new JButton("Multiplicar");
        multiplicar.setBounds(30, 90, 120, 30);
        add(multiplicar);
        multiplicar.addActionListener(this);

        dividir = new JButton("Dividir");
        dividir.setBounds(170, 90, 120, 30);
        add(dividir);
        dividir.addActionListener(this);

        setTitle("Ejercicio 9 - Calculadora");
        setSize(330, 180);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == sumar)
            setTitle("Resultado: " + (a + b));

        if (e.getSource() == restar)
            setTitle("Resultado: " + (a - b));

        if (e.getSource() == multiplicar)
            setTitle("Resultado: " + (a * b));

        if (e.getSource() == dividir)
            setTitle("Resultado: " + (a / b));
    }

    public static void main(String[] args) {
        new Ejercicio9().setVisible(true);
    }
}

