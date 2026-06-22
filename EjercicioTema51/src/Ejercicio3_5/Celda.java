package Ejercicio3_5;


import javax.swing.*;
import java.awt.*;

@SuppressWarnings("serial")
public class Celda extends JLabel {
    private String tipo; // "0", "1", "9", "s", "v" (visitada)

    public Celda(String tipo) {
        this.tipo = tipo;
        setText(tipo);
        setOpaque(true);
        setHorizontalAlignment(SwingConstants.CENTER);
        actualizarColor();
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
        setText(tipo);
        actualizarColor();
    }

    // 🔹 Cambia el color según el tipo de Celda
    private void actualizarColor() {
        switch (tipo) {
            case "1": // pared
                setBackground(Color.darkGray);
                setForeground(Color.white);
                break;
            case "0": // pasillo
                setBackground(Color.white);
                setForeground(Color.black);
                break;
            case "9": // Recorrido actual
                setBackground(Color.red);
                setForeground(Color.white);
                break;
            case "v": // visitada (rastro)
                setBackground(Color.orange);
                setForeground(Color.black);
                break;
            case "s": // salida
                setBackground(Color.green);
                setForeground(Color.black);
                break;
            default:
                setBackground(Color.lightGray);
                setForeground(Color.black);
        }
    }
}

