package Ejercicio1;

import javax.swing.*;
import java.awt.event.*;
import java.util.Random;

@SuppressWarnings("serial")
public class Buscaminas extends JFrame implements ActionListener {
    Celda[][] tablero;
    Recursividad recursivo;
    JButton bReiniciar;

    public Buscaminas() {
        setLayout(null);
        tablero = new Celda[10][10];
        recursivo = new Recursividad();

        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {
                tablero[f][c] = new Celda();
                tablero[f][c].setBounds(20 + c * 30, 50 + f * 30, 30, 30);
                add(tablero[f][c]);
                tablero[f][c].addActionListener(this);
            }
        }

        bReiniciar = new JButton("Reiniciar");
        bReiniciar.setBounds(120, 370, 100, 25);
        add(bReiniciar);
        bReiniciar.addActionListener(this);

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
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == bReiniciar) {
            generarBombas();
            for (int f = 0; f < 10; f++)
                for (int c = 0; c < 10; c++) {
                    tablero[f][c].setText("");
                    tablero[f][c].setForeground(java.awt.Color.lightGray);
                    tablero[f][c].setBackground(java.awt.Color.lightGray);
                    tablero[f][c].destapar(); // reset visual
                    tablero[f][c].setForeground(java.awt.Color.lightGray);
                    tablero[f][c].setBackground(java.awt.Color.lightGray);
                }
            setTitle("Buscaminas reiniciado");
            return;
        }

        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {
                if (e.getSource() == tablero[f][c]) {
                    Celda celda = tablero[f][c];
                    if (celda.getValor() == -1) {
                        celda.destapar();
                        setTitle("💣 ¡Has perdido!");
                    } else if (celda.getValor() == 0) {
                        recursivo.destaparCeros(tablero, f, c);
                    } else {
                        celda.destapar();
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        Buscaminas juego = new Buscaminas();
        juego.setBounds(0, 0, 400, 450);
        juego.setVisible(true);
        juego.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        juego.setTitle("Buscaminas");
    }
}

