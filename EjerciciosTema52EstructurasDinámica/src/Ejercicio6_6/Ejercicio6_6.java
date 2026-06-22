/*Diseñar y animar un laberinto personalizado*/
package Ejercicio6_6;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("serial")
public class Ejercicio6_6 extends JPanel {

    static int filas = 6;
    static int columnas = 6;
    static int[][] laberinto = new int[filas][columnas];
    static boolean[][] visitado = new boolean[filas][columnas];
    static List<Point> caminoActual = new ArrayList<>();
    static List<Point> caminoFinal = new ArrayList<>();
    static boolean modoEdicion = true;

    // Método recursivo para buscar la salida con animación
    public static boolean buscarSalida(int fila, int col, Ejercicio6_6 panel) {
        if (fila < 0 || col < 0 || fila >= filas || col >= columnas || laberinto[fila][col] == 1 || visitado[fila][col]) {
            return false;
        }

        visitado[fila][col] = true;
        caminoActual.add(new Point(fila, col));
        panel.repaint();
        dormir(250);

        if (fila == filas - 1 && col == columnas - 1) {
            caminoFinal = new ArrayList<>(caminoActual);
            return true;
        }

        if (buscarSalida(fila, col + 1, panel) || buscarSalida(fila + 1, col, panel) ||
            buscarSalida(fila, col - 1, panel) || buscarSalida(fila - 1, col, panel)) {
            return true;
        }

        caminoActual.remove(caminoActual.size() - 1);
        panel.repaint();
        dormir(250);
        return false;
    }

    private static void dormir(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // Dibujar el laberinto y el recorrido
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int tamaño = 60;

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (laberinto[i][j] == 1) g.setColor(Color.BLACK);
                else g.setColor(Color.WHITE);
                g.fillRect(j * tamaño, i * tamaño, tamaño, tamaño);
                g.setColor(Color.GRAY);
                g.drawRect(j * tamaño, i * tamaño, tamaño, tamaño);
            }
        }

        // Camino actual (azul)
        g.setColor(Color.BLUE);
        for (Point p : caminoActual) {
            g.fillOval(p.y * tamaño + tamaño / 4, p.x * tamaño + tamaño / 4, tamaño / 2, tamaño / 2);
        }

        // Camino final (rojo)
        g.setColor(Color.RED);
        for (Point p : caminoFinal) {
            g.fillOval(p.y * tamaño + tamaño / 4, p.x * tamaño + tamaño / 4, tamaño / 2, tamaño / 2);
        }
    }

    public static void main(String[] args) {
        JFrame ventana = new JFrame("Laberinto Personalizado - Ejercicio6_6");
        Ejercicio6_6 panel = new Ejercicio6_6();

        ventana.add(panel);
        ventana.setSize(450, 450);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setVisible(true);

        // Permitir diseño del laberinto con clics
        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (modoEdicion) {
                    int tamaño = 60;
                    int fila = e.getY() / tamaño;
                    int col = e.getX() / tamaño;
                    if (fila < filas && col < columnas) {
                        laberinto[fila][col] = (laberinto[fila][col] == 0) ? 1 : 0;
                        panel.repaint();
                    }
                }
            }
        });

        // Botones de control
        JPanel controles = new JPanel();
        JButton btnIniciar = new JButton("Iniciar recorrido");
        JButton btnEditar = new JButton("Modo edición");
        JButton btnLimpiar = new JButton("Limpiar");

        btnIniciar.addActionListener(e -> {
            modoEdicion = false;
            caminoActual.clear();
            caminoFinal.clear();
            visitado = new boolean[filas][columnas];
            new Thread(() -> buscarSalida(0, 0, panel)).start();
        });

        btnEditar.addActionListener(e -> {
            modoEdicion = true;
            caminoActual.clear();
            caminoFinal.clear();
            panel.repaint();
        });

        btnLimpiar.addActionListener(e -> {
            laberinto = new int[filas][columnas];
            caminoActual.clear();
            caminoFinal.clear();
            panel.repaint();
        });

        controles.add(btnIniciar);
        controles.add(btnEditar);
        controles.add(btnLimpiar);
        ventana.add(controles, BorderLayout.SOUTH);
    }
}
/*Explicación del funcionamiento
El usuario puede diseñar el laberinto haciendo clic en las celdas (blanco = camino, negro = pared).

Al pulsar “Iniciar recorrido”, el algoritmo recursivo busca la salida animando el proceso.

El camino actual se muestra en azul y el camino final en rojo.

Se puede alternar entre modo edición y modo animación.

El botón “Limpiar” reinicia el laberinto.

💡 Resultado visual
Una cuadrícula interactiva donde el usuario crea su propio laberinto.

La animación muestra cómo el algoritmo explora y retrocede hasta encontrar la salida.

🧠 Conceptos clave
Interactividad: el usuario modifica el entorno del algoritmo.

Recursividad visual: cada llamada se refleja en la interfaz.

Backtracking animado: se observa cómo el algoritmo prueba y descarta caminos.

Swing avanzado: integración de eventos, botones y dibujo dinámico.

Este Ejercicio6_6 cierra el bloque del laberinto con una aplicación completa y visualmente atractiva, 
ideal para comprender cómo los algoritmos recursivos pueden interactuar con el usuario.*/
