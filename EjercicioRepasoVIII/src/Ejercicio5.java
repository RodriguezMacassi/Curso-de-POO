/* Swing - JLabel
Ejercicio 5
Crear una interfaz visual que simule el marcador de un partido:
Mostrar nombres de los equipos mediante JLabel. 
Mostrar resultado parcial y resultado final. 
Mostrar mensajes dinámicos como “Descanso”, “Finalizado” o “Prórroga”. 
Organizar visualmente toda la información como un marcador real. */ 

import javax.swing.*;

public class Ejercicio5 extends JFrame {

    public Ejercicio5() {

        setLayout(null);

        // TÍTULO DEL MARCADOR
        JLabel titulo = new JLabel("MARCADOR OFICIAL");
        titulo.setBounds(120, 20, 200, 30);
        add(titulo);

        // EQUIPOS
        JLabel equipo1 = new JLabel("Equipo A");
        equipo1.setBounds(50, 80, 100, 30);
        add(equipo1);

        JLabel equipo2 = new JLabel("Equipo B");
        equipo2.setBounds(250, 80, 100, 30);
        add(equipo2);

        // RESULTADO PARCIAL
        JLabel parcial = new JLabel("Parcial: 1 - 0");
        parcial.setBounds(150, 130, 150, 30);
        add(parcial);

        // RESULTADO FINAL
        JLabel finalLabel = new JLabel("Final: 2 - 1");
        finalLabel.setBounds(150, 170, 150, 30);
        add(finalLabel);

        // MENSAJE DINÁMICO
        JLabel estado = new JLabel("Estado: Finalizado");
        estado.setBounds(130, 220, 200, 30);
        add(estado);

        setTitle("Ejercicio 5 - Marcador");
        setSize(400, 330);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    public static void main(String[] args) {
        new Ejercicio5().setVisible(true);
    }
}
