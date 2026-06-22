/*Guardar y cargar laberintos personalizados*/
 package Ejercicio6_7;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("serial")
public class Ejercicio6_7 extends JPanel {

    static int filas = 6;
    static int columnas = 6;
    static int[][] laberinto = new int[filas][columnas];
    static boolean[][] visitado = new boolean[filas][columnas];
    static List<Point> caminoActual = new ArrayList<>();
    static List<Point> caminoFinal = new ArrayList<>();
    static boolean modoEdicion = true;

    // Método recursivo para buscar la salida con animación
    public static boolean buscarSalida(int fila, int col, Ejercicio6_7 panel) {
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

    // Guardar laberinto en archivo
    public static void guardarLaberinto(File archivo) {
        try (PrintWriter writer = new PrintWriter(archivo)) {
            for (int i = 0; i < filas; i++) {
                for (int j = 0; j < columnas; j++) {
                    writer.print(laberinto[i][j] + " ");
                }
                writer.println();
            }
            JOptionPane.showMessageDialog(null, "✅ Laberinto guardado correctamente.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "❌ Error al guardar el laberinto: " + e.getMessage());
        }
    }

    // Cargar laberinto desde archivo
    public static void cargarLaberinto(File archivo, Ejercicio6_7 panel) {
        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            for (int i = 0; i < filas; i++) {
                String[] valores = reader.readLine().split(" ");
                for (int j = 0; j < columnas; j++) {
                    laberinto[i][j] = Integer.parseInt(valores[j]);
                }
            }
            panel.repaint();
            JOptionPane.showMessageDialog(null, "📂 Laberinto cargado correctamente.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "❌ Error al cargar el laberinto: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        JFrame ventana = new JFrame("Laberinto Personalizado - Ejercicio6_7");
        Ejercicio6_7 panel = new Ejercicio6_7();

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
        JButton btnGuardar = new JButton("Guardar");
        JButton btnCargar = new JButton("Cargar");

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

        btnGuardar.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showSaveDialog(null) == JFileChooser.APPROVE_OPTION) {
                guardarLaberinto(chooser.getSelectedFile());
            }
        });

        btnCargar.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                cargarLaberinto(chooser.getSelectedFile(), panel);
            }
        });

        controles.add(btnIniciar);
        controles.add(btnEditar);
        controles.add(btnGuardar);
        controles.add(btnCargar);
        ventana.add(controles, BorderLayout.SOUTH);
    }
}
/*Explicación del funcionamiento
El usuario puede diseñar el laberinto con clics (paredes y caminos).

Se puede guardar el diseño en un archivo .txt.

Se puede cargar un laberinto previamente guardado.

El recorrido se anima igual que en el Ejercicio6_5.

Se usa JFileChooser para seleccionar archivos fácilmente.

Resultado visual
Una cuadrícula editable.

Botones para iniciar, editar, guardar y cargar.

El camino correcto se muestra en rojo tras la animación.

Conceptos clave
Persistencia de datos: guardar y recuperar estructuras en archivos.

Interactividad avanzada: el usuario controla el flujo del programa.

Recursividad visual: el algoritmo se mantiene animado y dinámico.

Integración de Swing y E/S: unión entre interfaz gráfica y manejo de archivos.

Este completa el bloque del laberinto con una aplicación totalmente interactiva y persistente, 
ideal para proyectos finales o demostraciones visuales de algoritmos recursivos.*/