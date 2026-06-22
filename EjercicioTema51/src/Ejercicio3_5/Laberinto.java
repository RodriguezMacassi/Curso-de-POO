package Ejercicio3_5;

import javax.swing.*;
import java.awt.event.*;

@SuppressWarnings("serial")
public class Laberinto extends JFrame implements ActionListener {
    Celda[][] l;
    JButton bRecorrer, bCrear;
    Recorrido recorrido;

    public Laberinto() {
        setLayout(null);
        l = new Celda[10][10];
        recorrido = new Recorrido();

        // Crear las celdas con valor inicial "0"
        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {
                l[f][c] = new Celda("0");
                l[f][c].setBounds(20 + c * 25, 50 + f * 25, 25, 25);
                add(l[f][c]);
            }
        }

        bRecorrer = new JButton("Recorrer");
        bRecorrer.setBounds(10, 320, 100, 25);
        add(bRecorrer);
        bRecorrer.addActionListener(this);

        bCrear = new JButton("Crear");
        bCrear.setBounds(120, 320, 100, 25);
        add(bCrear);
        bCrear.addActionListener(this);

        crear(); // genera el Laberinto inicial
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
        l[0][0].setTipo("0"); // inicio
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == bRecorrer) {
            boolean salida = recorrido.tieneSalida(l, 0, 0);
            setTitle(salida ? "✅ Tiene salida" : "❌ No tiene salida");
        }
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
/*Qué mejora esta versión
Las paredes son grises y las salidas verdes.

Las celdas visitadas dejan un rastro naranja.

El recorrido activo se muestra en rojo.

El título de la ventana indica si el Laberinto tiene salida o no.

El efecto visual se ve paso a paso gracias al Thread.sleep(100).*/


