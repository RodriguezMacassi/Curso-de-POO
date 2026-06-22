/*Visualización gráfica del recorrido en el laberinto*/
package Ejercicio6_4;

import java.awt.*;
import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("serial")
public class Ejercicio6_4 extends JPanel {

    static int[][] laberinto = {
        {0, 0, 1},
        {1, 0, 0},
        {1, 1, 0}
    };

    static int filas = laberinto.length;
    static int columnas = laberinto[0].length;
    static boolean[][] visitado = new boolean[filas][columnas];
    static List<List<Point>> todasLasRutas = new ArrayList<>();

    // Método recursivo para buscar todas las rutas
    public static void buscarRutas(int fila, int col, List<Point> caminoActual) {
        if (fila < 0 || col < 0 || fila >= filas || col >= columnas || laberinto[fila][col] == 1 || visitado[fila][col]) {
            return;
        }

        visitado[fila][col] = true;
        caminoActual.add(new Point(fila, col));

        if (fila == filas - 1 && col == columnas - 1) {
            todasLasRutas.add(new ArrayList<>(caminoActual));
        } else {
            buscarRutas(fila, col + 1, caminoActual); // derecha
            buscarRutas(fila + 1, col, caminoActual); // abajo
            buscarRutas(fila, col - 1, caminoActual); // izquierda
            buscarRutas(fila - 1, col, caminoActual); // arriba
        }

        visitado[fila][col] = false;
        caminoActual.remove(caminoActual.size() - 1);
    }

    // Método para dibujar el laberinto y el camino más corto
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int tamaño = 100;

        // Dibujar celdas
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (laberinto[i][j] == 1) {
                    g.setColor(Color.BLACK);
                } else {
                    g.setColor(Color.WHITE);
                }
                g.fillRect(j * tamaño, i * tamaño, tamaño, tamaño);
                g.setColor(Color.GRAY);
                g.drawRect(j * tamaño, i * tamaño, tamaño, tamaño);
            }
        }

        // Dibujar el camino más corto
        if (!todasLasRutas.isEmpty()) {
            List<Point> rutaMasCorta = todasLasRutas.get(0);
            for (List<Point> ruta : todasLasRutas) {
                if (ruta.size() < rutaMasCorta.size()) {
                    rutaMasCorta = ruta;
                }
            }

            g.setColor(Color.RED);
            for (Point p : rutaMasCorta) {
                g.fillOval(p.y * tamaño + tamaño / 4, p.x * tamaño + tamaño / 4, tamaño / 2, tamaño / 2);
            }
        }
    }

    public static void main(String[] args) {
        buscarRutas(0, 0, new ArrayList<>());

        JFrame ventana = new JFrame("Laberinto - Camino más corto");
        Ejercicio6_4 panel = new Ejercicio6_4();
        ventana.add(panel);
        ventana.setSize(350, 350);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setVisible(true);
    }
}

/*Explicación del funcionamiento
Se usa recursividad para explorar todas las rutas posibles.

Se selecciona la ruta más corta entre todas las encontradas.

Se dibuja el laberinto con JPanel y Graphics:

Las paredes (1) se pintan en negro.

Los caminos (0) se pintan en blanco.

El recorrido correcto se marca con círculos rojos.

La ventana se genera con JFrame para mostrar el resultado visual.

💡 Ejemplo visual generado
El gráfico muestra el laberinto 3×3 con el camino más corto resaltado en rojo desde (0,0) hasta (2,2).

🧠 Conceptos clave
Backtracking visual: se muestra gráficamente el proceso de búsqueda.

Recursividad aplicada: cada paso del algoritmo se traduce en una posición en el dibujo.

Interfaz gráfica (Swing): permite visualizar el resultado en tiempo real.*/