package Ejercicio2_2;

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

    // 🔹 Mostrar lista en orden normal (texto)
    public String mostrarNormal() {
        StringBuilder sb = new StringBuilder("Lista almacenada: ");
        Nodo actual = cabeza;
        while (actual != null) {
            sb.append(actual.dato);
            if (actual.siguiente != null)
                sb.append(" → ");
            actual = actual.siguiente;
        }
        return sb.toString();
    }

    // 🔹 Mostrar lista en orden inverso (recursivo)
    public String mostrarInverso() {
        StringBuilder sb = new StringBuilder("Salida inversa: ");
        mostrarInversoRecursivo(cabeza, sb);
        return sb.toString();
    }

    private void mostrarInversoRecursivo(Nodo nodo, StringBuilder sb) {
        if (nodo == null)
            return;
        mostrarInversoRecursivo(nodo.siguiente, sb);
        sb.append(nodo.dato);
        if (nodo != cabeza)
            sb.append(" - ");
    }

    // 🔹 Dibujar los nodos y flechas
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Nodo actual = cabeza;
        int x = 50, y = 100;

        while (actual != null) {
            // Dibuja el nodo
            g.setColor(new Color(70, 130, 180)); // azul acero
            g.fillRect(x, y, 60, 40);
            g.setColor(Color.white);
            g.drawString(String.valueOf(actual.dato), x + 25, y + 25);

            // Dibuja la flecha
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
