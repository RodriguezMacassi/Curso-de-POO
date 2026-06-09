/*
 * Crear una ventana que muestre un horario escolar utilizando múltiples componentes JLabel:
Días de la semana en la parte superior. 
Horas en la primera columna. 
Asignaturas distribuidas en forma de cuadrícula. 
*/
import javax.swing.*;

public class Ejercicio10 extends JFrame {

    public Ejercicio10() {

        setLayout(null);

        // -------------------------------
        // 1. DÍAS DE LA SEMANA (fila superior)
        // -------------------------------
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes"};

        for (int i = 0; i < dias.length; i++) {
            JLabel dia = new JLabel(dias[i]);
            dia.setBounds(120 + (i * 100), 20, 100, 30); // posición horizontal dinámica
            add(dia);
        }

        // -------------------------------
        // 2. HORAS (primera columna)
        // -------------------------------
        String[] horas = {"08:00", "09:00", "10:00", "11:00", "12:00"};

        for (int i = 0; i < horas.length; i++) {
            JLabel hora = new JLabel(horas[i]);
            hora.setBounds(20, 70 + (i * 50), 80, 30);
            add(hora);
        }

        // -------------------------------
        // 3. ASIGNATURAS (cuadrícula)
        // -------------------------------
        String[][] asignaturas = {
            {"Mat", "Ing", "His", "Bio", "Fis"},
            {"Mat", "Ing", "His", "Bio", "Fis"},
            {"Pro", "Pro", "Pro", "BD",  "BD"},
            {"BD",  "BD",  "Pro", "Pro", "Pro"},
            {"Tut", "Tut", "Tut", "Tut", "Tut"}
        };

        for (int fila = 0; fila < asignaturas.length; fila++) {
            for (int col = 0; col < asignaturas[fila].length; col++) {

                JLabel celda = new JLabel(asignaturas[fila][col]);
                celda.setBounds(120 + (col * 100), 70 + (fila * 50), 100, 30);
                add(celda);
            }
        }

        // -------------------------------
        // CONFIGURACIÓN DE LA VENTANA
        // -------------------------------
        setTitle("Ejercicio 10 - Horario Escolar");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    public static void main(String[] args) {
        Ejercicio10 ventana = new Ejercicio10();
        ventana.setVisible(true);
    }
}

        
        
        
        
        
        
       