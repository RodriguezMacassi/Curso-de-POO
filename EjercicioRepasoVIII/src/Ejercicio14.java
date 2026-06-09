/*
 Ejercicio 14
Crear un programa que permita introducir:
Nombre de producto. 
Precio. 
Cantidad. 
El sistema deberá:
Calcular subtotal. 
Calcular IVA. 
Mostrar total final. 
Mostrar todos los datos en el título del JFrame. 
 */
 import javax.swing.*;
import java.awt.event.*;

public class Ejercicio14 extends JFrame implements ActionListener {

    private JTextField t1, t2;
    private JButton comparar;
    private JLabel resultado;

    public Ejercicio14() {

        setLayout(null);

        t1 = new JTextField();
        t1.setBounds(30, 30, 200, 30);
        add(t1);

        t2 = new JTextField();
        t2.setBounds(30, 80, 200, 30);
        add(t2);

        comparar = new JButton("Comparar");
        comparar.setBounds(30, 130, 200, 30);
        add(comparar);
        comparar.addActionListener(this);

        resultado = new JLabel("Resultado:");
        resultado.setBounds(30, 180, 300, 30);
        add(resultado);

        setTitle("Ejercicio 14 - Comparación");
        setSize(300, 260);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    public void actionPerformed(ActionEvent e) {

        String a = t1.getText();
        String b = t2.getText();

        if (a.equalsIgnoreCase(b)) {
            resultado.setText("Resultado: Son iguales");
        } else {
            resultado.setText("Resultado: Son diferentes");
        }
    }

    public static void main(String[] args) {
        new Ejercicio14().setVisible(true);
    }
}

