 /*Crear un formulario informativo para un videojuego utilizando JLabel:
	 Mostrar nombre del jugador. 
	 Nivel actual. 
	 Vida restante. 
	 Puntuación. 
	 Estado (“Activo”, “Derrotado”, etc.). 
	 Además:
	 Algunas etiquetas deberán aparecer en mayúsculas. 
	 Otras deberán actualizarse mediante variables antes de hacerse visibles. 
	 Organizar visualmente toda la información simulando una interfaz real. */
 import javax.swing.*;
import java.awt.*;
import java.util.Scanner;

public class Ejercicio12 extends JFrame {

    // Constructor que recibe los datos del jugador
    public Ejercicio12(String jugador, int nivel, int vida, int puntuacion) {

        setLayout(null);

        // -------------------------------
        // 1. CÁLCULO DEL ESTADO DEL JUGADOR
        // -------------------------------
        String estado = (vida > 10) ? "ACTIVO" : "DERROTADO";

        // -------------------------------
        // 2. ETIQUETAS DEL PANEL
        // -------------------------------

        JLabel titulo = new JLabel("PANEL DEL JUGADOR");
        titulo.setBounds(80, 20, 300, 30);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        add(titulo);

        JLabel nombre = new JLabel("Jugador: " + jugador.toUpperCase());
        nombre.setBounds(30, 80, 300, 30);
        add(nombre);

        JLabel nivelLabel = new JLabel("Nivel actual: " + nivel);
        nivelLabel.setBounds(30, 120, 300, 30);
        add(nivelLabel);

        JLabel vidaLabel = new JLabel("Vida restante: " + vida + "%");
        vidaLabel.setBounds(30, 160, 300, 30);
        add(vidaLabel);

        JLabel puntosLabel = new JLabel("Puntuación: " + puntuacion);
        puntosLabel.setBounds(30, 200, 300, 30);
        add(puntosLabel);

        JLabel estadoLabel = new JLabel("Estado: " + estado);
        estadoLabel.setBounds(30, 240, 300, 30);
        add(estadoLabel);

        // -------------------------------
        // 3. CONFIGURACIÓN DE LA VENTANA
        // -------------------------------
        setTitle("Ejercicio 12 - Interfaz de Videojuego");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    // -------------------------------
    // 4. MAIN: PEDIR DATOS POR CONSOLA
    // -------------------------------
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce el nombre del jugador: ");
        String jugador = sc.nextLine();

        System.out.print("Introduce el nivel actual: ");
        int nivel = sc.nextInt();

        System.out.print("Introduce la vida restante (0-100): ");
        int vida = sc.nextInt();

        System.out.print("Introduce la puntuación: ");
        int puntuacion = sc.nextInt();

        // Crear la ventana con los datos ingresados
        Ejercicio12 ventana = new Ejercicio12(jugador, nivel, vida, puntuacion);
        ventana.setVisible(true);
        
        sc.close();
    }
}
