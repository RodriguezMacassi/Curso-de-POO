package Ejercicio1_2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

@SuppressWarnings("serial")
public class Buscaminas extends JFrame implements ActionListener {
    Celda[][] tablero;
    Recursividad recursivo;
    JButton bReiniciar;
    JLabel estado;

    public Buscaminas() {
        setLayout(null);
        getContentPane().setBackground(new Color(30, 30, 30));
        tablero = new Celda[10][10];
        recursivo = new Recursividad();

        // Crear tablero
        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {
                tablero[f][c] = new Celda();
                tablero[f][c].setBounds(20 + c * 35, 50 + f * 35, 35, 35);
                add(tablero[f][c]);
                tablero[f][c].addActionListener(this);
            }
        }

        // Botón reiniciar
        bReiniciar = new JButton("🔄 Reiniciar");
        bReiniciar.setBounds(120, 420, 150, 30);
        bReiniciar.setBackground(new Color(60, 179, 113));
        bReiniciar.setForeground(Color.white);
        bReiniciar.setFont(new Font("Arial", Font.BOLD, 14));
        bReiniciar.setFocusPainted(false);
        add(bReiniciar);
        bReiniciar.addActionListener(this);

        // Etiqueta de estado
        estado = new JLabel("💣 Buscaminas - ¡Buena suerte!", SwingConstants.CENTER);
        estado.setBounds(20, 10, 350, 30);
        estado.setForeground(Color.white);
        estado.setFont(new Font("Arial", Font.BOLD, 16));
        add(estado);

        generarBombas();
    }

    public void generarBombas() {
        Random r = new Random();
        int bombas = 0;

        for (int f = 0; f < 10; f++)
            for (int c = 0; c < 10; c++)
                tablero[f][c].setValor(0);

        while (bombas < 10) {
            int f = r.nextInt(10);
            int c = r.nextInt(10);
            if (tablero[f][c].getValor() != -1) {
                tablero[f][c].setValor(-1);
                bombas++;
            }
        }

        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {
                if (tablero[f][c].getValor() == -1)
                    continue;
                int contador = 0;
                for (int i = -1; i <= 1; i++) {
                    for (int j = -1; j <= 1; j++) {
                        int nf = f + i, nc = c + j;
                        if (nf >= 0 && nf < 10 && nc >= 0 && nc < 10)
                            if (tablero[nf][nc].getValor() == -1)
                                contador++;
                    }
                }
                tablero[f][c].setValor(contador);
            }
        }

        estado.setText("💣 Buscaminas - ¡Buena suerte!");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == bReiniciar) {
            generarBombas();
            for (int f = 0; f < 10; f++)
                for (int c = 0; c < 10; c++) {
                    tablero[f][c].setText("");
                    tablero[f][c].setForeground(new Color(100, 149, 237));
                    tablero[f][c].setBackground(new Color(100, 149, 237));
                    tablero[f][c].setEnabled(true);
                }
            estado.setText("🔄 Nuevo juego iniciado");
            return;
        }

        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {
                if (e.getSource() == tablero[f][c]) {
                    Celda celda = tablero[f][c];
                    if (celda.getValor() == -1) {
                        celda.destapar();
                        estado.setText("💥 ¡Has perdido!");
                        mostrarBombas();
                    } else if (celda.getValor() == 0) {
                        recursivo.destaparCeros(tablero, f, c);
                    } else {
                        celda.destapar();
                    }
                }
            }
        }
    }

    private void mostrarBombas() {
        for (int f = 0; f < 10; f++)
            for (int c = 0; c < 10; c++)
                if (tablero[f][c].getValor() == -1)
                    tablero[f][c].destapar();
    }

    public static void main(String[] args) {
        Buscaminas juego = new Buscaminas();
        juego.setBounds(0, 0, 400, 500);
        juego.setVisible(true);
        juego.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        juego.setTitle("🎮 Buscaminas - Ejercicio1_2");
    }
}
