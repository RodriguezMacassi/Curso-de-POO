/*Ejercicio 6
Desarrollar un panel informativo de hospital utilizando JLabel:
Nombre del paciente. 
Habitación. 
Médico responsable. 
Estado actual. 
Próxima revisión. 
Además:
Resaltar visualmente pacientes críticos mediante mayúsculas. 
Organizar etiquetas en distintas zonas de la ventana. */
import javax.swing.*;
import java.awt.*;

public class Ejercicio6 extends JFrame {

    public Ejercicio6() {

        setLayout(null);

        // DATOS DEL PACIENTE
        String nombre = "Juan Pérez";
        String habitacion = "302B";
        String medico = "Dra. López";
        String estado = "CRÍTICO"; // se mostrará en mayúsculas
        String revision = "14:30 hs";

        // ETIQUETAS
        JLabel l1 = new JLabel("Paciente: " + nombre);
        l1.setBounds(30, 30, 300, 30);
        add(l1);

        JLabel l2 = new JLabel("Habitación: " + habitacion);
        l2.setBounds(30, 70, 300, 30);
        add(l2);

        JLabel l3 = new JLabel("Médico: " + medico);
        l3.setBounds(30, 110, 300, 30);
        add(l3);

        JLabel l4 = new JLabel("Estado: " + estado);
        l4.setBounds(30, 150, 300, 30);

        // RESALTAR CRÍTICO
        if (estado.equals("CRÍTICO")) {
            l4.setForeground(Color.RED);
            l4.setFont(new Font("Arial", Font.BOLD, 14));
        }
        add(l4);

        JLabel l5 = new JLabel("Próxima revisión: " + revision);
        l5.setBounds(30, 190, 300, 30);
        add(l5);

        setTitle("Ejercicio 6 - Panel Hospital");
        setSize(350, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    public static void main(String[] args) {
        new Ejercicio6().setVisible(true);
    }
}
