package Ejercicio1_2;

import javax.swing.*;
import java.awt.*;

@SuppressWarnings("serial")
public class Celda extends JButton {
    private int valor;
    private boolean destapada;

    public Celda() {
        valor = 0;
        destapada = false;
        setText("");
        setBackground(Color.lightGray);
        setForeground(Color.lightGray);
    }

    public int getValor() { return valor; }
    public void setValor(int valor) { this.valor = valor; }
    public boolean isDestapada() { return destapada; }

    public void destapar() {
        destapada = true;
        setForeground(Color.black);
        if (valor == -1) {
            setText("💣");
            setBackground(Color.red);
        } else if (valor == 0) {
            setText("");
            setBackground(Color.white);
        } else {
            setText(String.valueOf(valor));
            setBackground(Color.white);
        }
    }
}
/*Ejercicio1_2/
├── Celda.java          → define el aspecto y estado de cada celda
├── Recursividad.java   → contiene el método destaparCeros()
└── Buscaminas.java     → controla la interfaz y los eventos
*/