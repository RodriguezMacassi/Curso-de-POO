/* Ejercicio Propuesto:
   Crear dos botones "varón" y "mujer".
   Al presionar uno de ellos, el título del JFrame debe mostrar
   cuál botón fue presionado.
*/

import javax.swing.*;
import java.awt.event.*;

public class Formulario extends JFrame implements ActionListener {

    private JButton botonVaron, botonMujer;

    public Formulario() {

        setLayout(null);

        // ---------------------------------------
        // BOTÓN "VARÓN"
        // ---------------------------------------
        botonVaron = new JButton("varón");
        botonVaron.setBounds(50, 80, 100, 30);
        add(botonVaron);
        botonVaron.addActionListener(this);

        // ---------------------------------------
        // BOTÓN "MUJER"
        // ---------------------------------------
        botonMujer = new JButton("mujer");
        botonMujer.setBounds(180, 80, 100, 30);
        add(botonMujer);
        botonMujer.addActionListener(this);

        // ---------------------------------------
        // CONFIGURACIÓN DE LA VENTANA
        // ---------------------------------------
        setTitle("Ejercicio Propuesto - Botones");
        setSize(350, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    // ---------------------------------------
    // GESTIÓN DE EVENTOS
    // ---------------------------------------
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == botonVaron) {
            setTitle("Has presionado: VARÓN");
        }

        if (e.getSource() == botonMujer) {
            setTitle("Has presionado: MUJER");
        }
    }

    // ---------------------------------------
    // MÉTODO MAIN
    // ---------------------------------------
    public static void main(String[] args) {
        Formulario ventana = new Formulario();
        ventana.setVisible(true);
    }
}