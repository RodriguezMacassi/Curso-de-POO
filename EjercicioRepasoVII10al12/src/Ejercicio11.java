/*Desarrollar una aplicación que simule un panel informativo de aeropuerto:
Mostrar mediante etiquetas los vuelos. 
Hora de salida. 
Puerta de embarque. 
Estado del vuelo (“En hora”, “Retrasado”, etc.). 
Cada JLabel deberá tener tamaños y posiciones cuidadosamente organizadas.*/
import javax.swing.*;

public class Ejercicio11 extends JFrame {

    public Ejercicio11() {

        setLayout(null);

        // -------------------------------
        // 1. ENCABEZADOS
        // -------------------------------
        JLabel vuelo = new JLabel("Vuelo");
        vuelo.setBounds(30, 20, 100, 30);
        add(vuelo);

        JLabel hora = new JLabel("Hora");
        hora.setBounds(150, 20, 100, 30);
        add(hora);

        JLabel puerta = new JLabel("Puerta");
        puerta.setBounds(270, 20, 100, 30);
        add(puerta);

        JLabel estado = new JLabel("Estado");
        estado.setBounds(390, 20, 150, 30);
        add(estado);

        // -------------------------------
        // 2. DATOS DE VUELOS
        // -------------------------------
        String[][] datos = {
            {"IB1234", "08:30", "A12", "En hora"},
            {"RY5678", "09:10", "B03", "Retrasado"},
            {"VY9012", "10:00", "C07", "Embarcando"},
            {"UX3456", "11:20", "A02", "Cancelado"}
        };

        for (int i = 0; i < datos.length; i++) {

            JLabel v = new JLabel(datos[i][0]);
            v.setBounds(30, 70 + (i * 40), 100, 30);
            add(v);

            JLabel h = new JLabel(datos[i][1]);
            h.setBounds(150, 70 + (i * 40), 100, 30);
            add(h);

            JLabel p = new JLabel(datos[i][2]);
            p.setBounds(270, 70 + (i * 40), 100, 30);
            add(p);

            JLabel e = new JLabel(datos[i][3]);
            e.setBounds(390, 70 + (i * 40), 150, 30);
            add(e);
        }

        // -------------------------------
        // CONFIGURACIÓN DE LA VENTANA
        // -------------------------------
        setTitle("Ejercicio 11 - Panel de Aeropuerto");
        setSize(600, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    public static void main(String[] args) {
        Ejercicio11 ventana = new Ejercicio11();
        ventana.setVisible(true);
    }
}
