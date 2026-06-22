package Ejercicio1;

import javax.swing.*;
import java.awt.*;

@SuppressWarnings("serial")
public class Celda extends JButton {
    private int valor; // -1 = bomba, 0–8 = número de bombas alrededor
    private boolean destapada;

    public Celda() {
        valor = 0;
        destapada = false;
        setText("");
        setBackground(Color.lightGray);
        setForeground(Color.lightGray); // mismo color para ocultar
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public boolean isDestapada() {
        return destapada;
    }

    public void destapar() {
        destapada = true;
        setForeground(Color.black);
        if (valor == -1) {
            setText("💣");
            setBackground(Color.red);
        } else {
            setText(String.valueOf(valor));
            setBackground(Color.white);
        }
    }
}

