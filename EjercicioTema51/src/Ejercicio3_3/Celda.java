package Ejercicio3_3;

/*
 * Paso 1: Estructura del proyecto
Crea una carpeta llamada Ejercicio3_3 (el nombre del paquete que estás usando).

Dentro de esa carpeta, guarda tres archivos Java:

Código
Ejercicio3_3/
 ├── Celda.java
 ├── Recorrido.java
 └── Laberinto.java*/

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
        setHorizontalAlignment(SwingConstants.CENTER);
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
        setText(tipo);
    }
}
