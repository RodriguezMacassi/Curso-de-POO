/*Ejercicio 1
Desarrollar una aplicación que simule el escritorio inicial de un sistema operativo:
Crear una ventana principal de 900x600. 
Cambiar dinámicamente el título cada 5 segundos (simulado mediante métodos). 
Mostrar diferentes colores de fondo según el “modo” seleccionado: trabajo, ocio o administración. 
Bloquear completamente el redimensionamiento. 
Mostrar la posición exacta de la ventana en el título. 
 * */
import javax.swing.*;
import java.awt.*;
import java.util.Timer;
import java.util.TimerTask; 

public class Escritorio50 extends JFrame {

    private String[] modos = {"Trabajo", "Ocio", "Administración"};
    private Color[] colores = {Color.LIGHT_GRAY, Color.BLUE, Color.DARK_GRAY};
    private int indiceModo = 0;
    private Timer timer;

    public Escritorio50() {

        setLayout(null);

        // Tamaño fijo 900x600
        setSize(900, 600);

        // No permitir redimensionar
        setResizable(false);

        // Centrar ventana
        setLocationRelativeTo(null);

        // Color inicial
        getContentPane().setBackground(colores[indiceModo]);

        // Iniciar temporizador para cambiar título y modo cada 5 segundos
        timer = new Timer();
        timer.schedule(new TimerTask() {
            public void run() {
                cambiarModo();
            }
        }, 0, 5000); // cada 5000 ms

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        actualizarTituloConPosicion();
    }

    private void cambiarModo() {
        indiceModo = (indiceModo + 1) % modos.length;
        getContentPane().setBackground(colores[indiceModo]);
        actualizarTituloConPosicion();
    }

    private void actualizarTituloConPosicion() {
        Point p = getLocation();
        setTitle("Modo: " + modos[indiceModo] +
                 " | Posición: (" + p.x + "," + p.y + ")");
    }

    public static void main(String[] args) {
    	Escritorio50 v = new  Escritorio50();
        v.setVisible(true);
    }
}

