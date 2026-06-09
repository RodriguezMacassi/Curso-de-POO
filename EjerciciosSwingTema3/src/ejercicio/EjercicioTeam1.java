package ejercicio;
import javax.swing.*;
import javax.swing.JFrame;

public class EjercicioTeam1 {

    public static void main(String[] args) {

        JFrame ventana = new JFrame("Ejercicio 1 - Ventana fija");

        ventana.setSize(1024, 800);
        ventana.setResizable(false);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        ventana.setVisible(true);
    }
}
