/*Animación del recorrido en el laberinto (recursivo y gráfico)*/
package Ejercicio6_5;

import java.awt.*;
import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("serial")
public class Ejercicio6_5 extends JPanel {

    static int[][] laberinto = {
        {0, 0, 1},
        {1, 0, 0},
        {1, 1, 0}
    };

    static int filas = laberinto.length;
    static int columnas = laberinto[0].length;
    static boolean[][] visitado = new boolean[filas][columnas];
    static List<Point> caminoActual = new ArrayList<>();
    static List<Point> caminoFinal = new ArrayList<>();

    // Método recursivo para buscar la salida con animación
    public static boolean buscarSalida(int fila, int col, Ejercicio6_5 panel) {
        if (fila < 0 || col < 0 || fila >= filas || col >= columnas || laberinto[fila][col] == 1 || visitado[fila][col]) {
            return false;
        }

        visitado[fila][col] = true;
        caminoActual.add(new Point(fila, col));
        panel.repaint();
        dormir(300); // pausa para animación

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
        dormir(300);
        return false;
    }

    // Método auxiliar para pausar la animación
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
        int tamaño = 100;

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
        JFrame ventana = new JFrame("Laberinto - Animación del recorrido");
        Ejercicio6_5 panel = new Ejercicio6_5();
        ventana.add(panel);
        ventana.setSize(350, 350);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setVisible(true);

        new Thread(() -> {
            buscarSalida(0, 0, panel);
        }).start();
    }
}

/*Explicación del funcionamiento
Se usa recursividad para explorar el laberinto.

Cada paso se dibuja y actualiza en pantalla con repaint().

Se usa Thread.sleep() para crear una animación fluida.

El camino actual se muestra en azul, y el camino final (correcto) en rojo.

La ventana se actualiza en tiempo real mientras el algoritmo busca la salida.

💡 Resultado visual
El laberinto se dibuja en una cuadrícula.

El algoritmo avanza celda por celda, marcando el recorrido.

Cuando encuentra la salida, el camino correcto queda resaltado en rojo.

Conceptos clave
Backtracking visual: muestra cómo el algoritmo explora y retrocede.

Recursividad animada: cada llamada recursiva se traduce en un paso visible.

Swing y gráficos: permiten representar el proceso de búsqueda dinámicamente.

Este Ejercicio es el cierre perfecto del bloque del laberinto,
 mostrando cómo la lógica recursiva puede transformarse en una animación interactiva.*/

 