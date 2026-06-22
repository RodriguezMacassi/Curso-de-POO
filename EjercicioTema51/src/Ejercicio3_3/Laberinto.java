package Ejercicio3_3;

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
                l[f][c].setBounds(20 + c * 20, 50 + f * 20, 20, 20);
                add(l[f][c]);
            }
        }

        bRecorrer = new JButton("Recorrer");
        bRecorrer.setBounds(10, 300, 100, 25);
        add(bRecorrer);
        bRecorrer.addActionListener(this);

        bCrear = new JButton("Crear");
        bCrear.setBounds(120, 300, 100, 25);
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
                l[f][c].setForeground(java.awt.Color.black);
            }
        }
        l[9][9].setTipo("s"); // salida
        l[0][0].setTipo("0"); // inicio
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == bRecorrer) {
            boolean salida = recorrido.tieneSalida(l, 0, 0);
            setTitle(salida ? "Tiene salida" : "No tiene salida");
        }
        if (e.getSource() == bCrear)
            crear();
    }

    public static void main(String[] args) {
        Laberinto lab = new Laberinto();
        lab.setBounds(0, 0, 300, 400);
        lab.setVisible(true);
        lab.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}

/*Paso 2: Compilar y ejecutar
Abre tu IDE (Eclipse, NetBeans, IntelliJ) o terminal.

Asegúrate de que los tres archivos están en la carpeta Ejercicio3_3.

Compila y ejecuta Laberinto.java.

Resultado esperado
Verás una cuadrícula de 10×10 con números 0 y 1.

Pulsa “Recorrer” → las celdas por donde pasa la persona se ponen rojas (9) paso a paso.

Si llega a la salida, el título cambia a “Tiene salida”.

Pulsa “Crear” para generar un nuevo Laberinto aleatorio.*/
