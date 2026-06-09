/* Ejercicio Propuesto – Swing / JTextArea
   Disponer dos JTextArea y un botón.
   Al presionar el botón, verificar si ambos textos son exactamente iguales.
   Si coinciden → título = "Iguales"
   Si no coinciden → título = "Diferentes"
*/

import javax.swing.*;
import java.awt.event.*;

public class CompararTextos extends JFrame implements ActionListener {

    private JTextArea area1, area2;
    private JButton botonComparar;

    public CompararTextos() {

        setLayout(null);

        // ---------------------------------------
        // PRIMER TEXTAREA
        // ---------------------------------------
        area1 = new JTextArea();
        area1.setBounds(20, 20, 200, 100);
        add(area1);

        // ---------------------------------------
        // SEGUNDO TEXTAREA
        // ---------------------------------------
        area2 = new JTextArea();
        area2.setBounds(240, 20, 200, 100);
        add(area2);

        // ---------------------------------------
        // BOTÓN PARA COMPARAR
        // ---------------------------------------
        botonComparar = new JButton("Comparar");
        botonComparar.setBounds(170, 140, 120, 30);
        add(botonComparar);
        botonComparar.addActionListener(this);

        // ---------------------------------------
        // CONFIGURACIÓN DE LA VENTANA
        // ---------------------------------------
        setTitle("Comparar JTextArea");
        setSize(480, 230);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    // ---------------------------------------
    // EVENTO DEL BOTÓN
    // ---------------------------------------
    public void actionPerformed(ActionEvent e) {

        // Obtener el texto de ambos JTextArea
        String texto1 = area1.getText();
        String texto2 = area2.getText();

        // Comparación EXACTA
        if (texto1.equals(texto2)) {
            setTitle("Iguales");
        } else {
            setTitle("Diferentes");
        }
    }

    // ---------------------------------------
    // MÉTODO MAIN
    // ---------------------------------------
    public static void main(String[] args) {
        CompararTextos ventana = new CompararTextos();
        ventana.setVisible(true);
    }
}

