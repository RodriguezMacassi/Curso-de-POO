/*Ejercicio 8
Diseñar una interfaz para un videojuego RPG:
Mostrar nivel del jugador. 
Vida, maná y experiencia. 
Nombre del arma equipada. 
Estado del personaje. 
Misión activa. 
El programa deberá actualizar varias etiquetas automáticamente al iniciar la aplicación.*/
 import javax.swing.*;

public class Ejercicio8 extends JFrame {

    public Ejercicio8() {

        setLayout(null);

        // DATOS DEL PERSONAJE (simulados)
        int nivel = 12;
        int vida = 85;
        int mana = 40;
        int exp = 3200;
        String arma = "Espada de Fuego";
        String estado = "En combate";
        String mision = "Derrotar al Dragón Rojo";

        // ETIQUETAS
        JLabel l1 = new JLabel("Nivel: " + nivel);
        l1.setBounds(30, 30, 300, 30);
        add(l1);

        JLabel l2 = new JLabel("Vida: " + vida + "%");
        l2.setBounds(30, 70, 300, 30);
        add(l2);

        JLabel l3 = new JLabel("Maná: " + mana + "%");
        l3.setBounds(30, 110, 300, 30);
        add(l3);

        JLabel l4 = new JLabel("Experiencia: " + exp);
        l4.setBounds(30, 150, 300, 30);
        add(l4);

        JLabel l5 = new JLabel("Arma equipada: " + arma);
        l5.setBounds(30, 190, 300, 30);
        add(l5);

        JLabel l6 = new JLabel("Estado: " + estado);
        l6.setBounds(30, 230, 300, 30);
        add(l6);

        JLabel l7 = new JLabel("Misión activa: " + mision);
        l7.setBounds(30, 270, 350, 30);
        add(l7);

        setTitle("Ejercicio 8 - RPG");
        setSize(400, 360);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    public static void main(String[] args) {
        new Ejercicio8().setVisible(true);
    }
}
