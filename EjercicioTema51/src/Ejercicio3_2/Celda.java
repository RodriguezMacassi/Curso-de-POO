 package Ejercicio3_2;

import javax.swing.*;
import java.awt.*;

@SuppressWarnings("serial")
public class Celda extends JLabel {
    private String tipo; // "0", "1", "9", "s"

    public Celda(String tipo) {
        this.tipo = tipo;
        setText(tipo);
        setForeground(Color.black);
        setOpaque(true);
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
        setText(tipo);
    }
}


