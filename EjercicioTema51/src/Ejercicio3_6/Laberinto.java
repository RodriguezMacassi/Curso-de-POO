package Ejercicio3_6;
 
import javax.swing.*;
import java.awt.event.*;

@SuppressWarnings("serial")
public class Laberinto extends JFrame implements ActionListener {
    Celda[][] l;
    JButton bRecorrer, bCrear;
    Recorrido recorrido;
    Thread hiloRecorrido;

    public Laberinto() {
        setLayout(null);
        l = new Celda[10][10];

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

        crear();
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
        setTitle("Laberinto listo");
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == bRecorrer) {
            recorrido = new Recorrido(l);
            hiloRecorrido = new Thread(recorrido);
            hiloRecorrido.start();

            // 🔹 Espera a que termine el hilo para mostrar el resultado
            new Thread(() -> {
                try {
                    hiloRecorrido.join();
                    setTitle(recorrido.haySalida() ? "✅ Tiene salida" : "❌ No tiene salida");
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }
            }).start();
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
El recorrido se ejecuta en un hilo independiente, así la interfaz no se congela.

Se mantiene el efecto visual paso a paso con colores.

El título se actualiza automáticamente al terminar el recorrido.

El código está limpio y modular, ideal para el Ejercicio 3_6.*/
