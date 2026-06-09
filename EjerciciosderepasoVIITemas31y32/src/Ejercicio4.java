/*Tres ventanas independientes: “Ventas”, “Productos”, “Estadísticas” 
Cada una con:
Tamaño distinto 
Posición distinta 
Color de fondo distinto 
Título personalizado 
 * */
 import javax.swing.*;
import java.awt.*;

public class Ejercicio4 {

    public static void main(String[] args) {

        JFrame ventas = new JFrame("Ventas");
        ventas.setSize(400, 300);
        ventas.setLocation(50, 50);
        ventas.getContentPane().setBackground(Color.ORANGE);
        ventas.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventas.setVisible(true);

        JFrame productos = new JFrame("Productos");
        productos.setSize(500, 350);
        productos.setLocation(500, 80);
        productos.getContentPane().setBackground(Color.GREEN);
        productos.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        productos.setVisible(true);

        JFrame estadisticas = new JFrame("Estadísticas");
        estadisticas.setSize(450, 400);
        estadisticas.setLocation(300, 300);
        estadisticas.getContentPane().setBackground(Color.CYAN);
        estadisticas.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        estadisticas.setVisible(true);
    }
}