package Ejercicio3_7;

import javax.swing.*;
import java.awt.event.*;

@SuppressWarnings("serial")
public class Laberinto extends JFrame implements ActionListener, KeyListener {
    Celda[][] l;
    JButton bCrear;
    Recorrido recorrido;
    int fila = 0, columna = 0; // posición inicial

    public Laberinto() {
        setLayout(null);
        l = new Celda[10][10];
        recorrido = new Recorrido();

        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {
                l[f][c] = new Celda("0");
                l[f][c].setBounds(20 + c * 25, 50 + f * 25, 25, 25);
                add(l[f][c]);
            }
        }

        bCrear = new JButton("Crear");
        bCrear.setBounds(10, 320, 100, 25);
        add(bCrear);
        bCrear.addActionListener(this);

        addKeyListener(this);
        setFocusable(true);
        crear();
    }

    public void crear() {
        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {
                int a = (int) (Math.random() * 4);
                if (a == 0)
                    l[f][c].setTipo("1"); // pared
                else
                    l[f][c].setTipo("0"); // pasillo
            }
        }
        l[9][9].setTipo("s"); // salida
        fila = 0;
        columna = 0;
        l[fila][columna].setTipo("9"); // persona
        setTitle("Usa las flechas para moverte");
    }

    public void mover(int nuevaFila, int nuevaColumna) {
        if (recorrido.puedeMover(l, nuevaFila, nuevaColumna)) {
            if ("s".equals(l[nuevaFila][nuevaColumna].getTipo())) {
                setTitle("🎉 ¡Has llegado a la salida!");
            } else {
                l[fila][columna].setTipo("0"); // deja el lugar anterior
                fila = nuevaFila;
                columna = nuevaColumna;
                l[fila][columna].setTipo("9"); // nueva posición
            }
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int tecla = e.getKeyCode();
        switch (tecla) {
            case KeyEvent.VK_UP:
                mover(fila - 1, columna);
                break;
            case KeyEvent.VK_DOWN:
                mover(fila + 1, columna);
                break;
            case KeyEvent.VK_LEFT:
                mover(fila, columna - 1);
                break;
            case KeyEvent.VK_RIGHT:
                mover(fila, columna + 1);
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}
    @Override
    public void keyTyped(KeyEvent e) {}

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == bCrear)
            crear();
    }

    public static void main(String[] args) {
        Laberinto lab = new Laberinto();
        lab.setBounds(0, 0, 350, 420);
        lab.setVisible(true);
        lab.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
/*Qué hace esta versión (Ejercicio 3_7)
El jugador controla la persona roja (9) con las flechas del teclado.

No puede atravesar paredes (1).

Si llega a la salida (s), el título muestra “🎉 ¡Has llegado a la salida!”.

El botón “Crear” genera un nuevo laberinto aleatorio.*/

