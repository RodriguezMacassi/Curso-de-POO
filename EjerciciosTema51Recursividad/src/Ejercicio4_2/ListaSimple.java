 package Ejercicio4_2;

import java.awt.*;
import javax.swing.*;

@SuppressWarnings("serial")
public class ListaSimple extends JPanel {
    private Nodo cabeza;

    public ListaSimple() {
        cabeza = null;
        setBackground(new Color(240, 248, 255)); // azul claro
    }

    // 🔹 Insertar al principio
    public void insertarInicio(int valor) {
        Nodo nuevo = new Nodo(valor);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        repaint();
    }

    // 🔹 Calcular suma total usando recursividad
    public int sumarValores() {
        return sumarRecursivo(cabeza);
    }

    private int sumarRecursivo(Nodo nodo) {
        if (nodo == null)
            return 0;
        return nodo.dato + sumarRecursivo(nodo.siguiente);
    }

    // 🔹 Dibujar los nodos y flechas
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Nodo actual = cabeza;
        int x = 50, y = 100;

        while (actual != null) {
            g.setColor(new Color(70, 130, 180)); // azul acero
            g.fillRect(x, y, 60, 40);
            g.setColor(Color.white);
            g.drawString(String.valueOf(actual.dato), x + 25, y + 25);

            if (actual.siguiente != null) {
                g.setColor(Color.black);
                g.drawLine(x + 60, y + 20, x + 90, y + 20);
                g.drawLine(x + 85, y + 15, x + 90, y + 20);
                g.drawLine(x + 85, y + 25, x + 90, y + 20);
            }

            actual = actual.siguiente;
            x += 100;
        }
    }
}
