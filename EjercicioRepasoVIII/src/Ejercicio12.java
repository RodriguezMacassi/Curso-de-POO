/*
 Ejercicio 12
Crear un simulador de ascensor:
Botones para los pisos 1 al 10. 
Botón de alarma. 
Botón de apertura de puertas. 
El programa deberá:
Mostrar el piso actual. 
Impedir seleccionar el mismo piso dos veces consecutivas. 
Simular el movimiento del ascensor cambiando mensajes y títulos. 
 */
 import javax.swing.*;
import java.awt.event.*;

public class Ejercicio12 extends JFrame implements ActionListener {

    private JButton[] pisos = new JButton[10];
    private JButton alarma, abrir;
    private JLabel estado;
    private int pisoActual = 1;

    public Ejercicio12() {

        setLayout(null);

        // BOTONES DE PISOS
        int x = 20;
        for (int i = 0; i < 10; i++) {
            pisos[i] = new JButton("" + (i + 1));
            pisos[i].setBounds(x, 40, 50, 30);
            add(pisos[i]);
            pisos[i].addActionListener(this);
            x += 55;
        }

        // BOTÓN ALARMA
        alarma = new JButton("Alarma");
        alarma.setBounds(20, 90, 100, 30);
        add(alarma);
        alarma.addActionListener(this);

        // BOTÓN ABRIR PUERTAS
        abrir = new JButton("Abrir");
        abrir.setBounds(140, 90, 100, 30);
        add(abrir);
        abrir.addActionListener(this);

        // ESTADO
        estado = new JLabel("Piso actual: 1");
        estado.setBounds(20, 140, 200, 30);
        add(estado);

        setTitle("Ejercicio 12 - Ascensor");
        setSize(600, 230);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    public void actionPerformed(ActionEvent e) {

        // ALARMA
        if (e.getSource() == alarma) {
            setTitle("ALARMA ACTIVADA");
            estado.setText("¡Emergencia!");
            return;
        }

        // ABRIR PUERTAS
        if (e.getSource() == abrir) {
            setTitle("Puertas abiertas");
            estado.setText("Piso actual: " + pisoActual + " (Puertas abiertas)");
            return;
        }

        // PISOS
        for (int i = 0; i < 10; i++) {
            if (e.getSource() == pisos[i]) {

                int pisoSeleccionado = i + 1;

                if (pisoSeleccionado == pisoActual) {
                    setTitle("Ya estás en el piso " + pisoActual);
                    return;
                }

                setTitle("Moviendo al piso " + pisoSeleccionado);
                estado.setText("Subiendo/Bajando...");

                pisoActual = pisoSeleccionado;

                estado.setText("Piso actual: " + pisoActual);
            }
        }
    }

    public static void main(String[] args) {
        new Ejercicio12().setVisible(true);
    }
}

