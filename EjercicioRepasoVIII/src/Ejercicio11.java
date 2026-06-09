/*Ejercicio 11
Confeccionar un programa tipo “Panel de control” con varios botones:
Activar sistema. 
Desactivar sistema. 
Reiniciar sistema. 
Modo mantenimiento. 
Cada botón deberá:
Cambiar el color del fondo. 
Modificar el título de la ventana. 
Mostrar mensajes diferentes según el estado del sistema */
 import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Ejercicio11 extends JFrame implements ActionListener {

    private JButton activar, desactivar, reiniciar, mantenimiento;

    public Ejercicio11() {

        setLayout(null);

        activar = new JButton("Activar");
        activar.setBounds(30, 40, 120, 30);
        add(activar);
        activar.addActionListener(this);

        desactivar = new JButton("Desactivar");
        desactivar.setBounds(170, 40, 120, 30);
        add(desactivar);
        desactivar.addActionListener(this);

        reiniciar = new JButton("Reiniciar");
        reiniciar.setBounds(30, 90, 120, 30);
        add(reiniciar);
        reiniciar.addActionListener(this);

        mantenimiento = new JButton("Mantenimiento");
        mantenimiento.setBounds(170, 90, 120, 30);
        add(mantenimiento);
        mantenimiento.addActionListener(this);

        setTitle("Ejercicio 11 - Panel de Control");
        setSize(340, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == activar) {
            getContentPane().setBackground(Color.GREEN);
            setTitle("Sistema ACTIVADO");
        }

        if (e.getSource() == desactivar) {
            getContentPane().setBackground(Color.RED);
            setTitle("Sistema DESACTIVADO");
        }

        if (e.getSource() == reiniciar) {
            getContentPane().setBackground(Color.YELLOW);
            setTitle("Sistema REINICIANDO...");
        }

        if (e.getSource() == mantenimiento) {
            getContentPane().setBackground(Color.GRAY);
            setTitle("Modo MANTENIMIENTO");
        }
    }

    public static void main(String[] args) {
        new Ejercicio11().setVisible(true);
    }
}
