import javax.swing.*;
import java.awt.event.*;

public class CompararTextosAvanzado extends JFrame implements ActionListener {

    private JTextArea area1, area2;
    private JButton botonComparar;
    private JLabel resultado;

    public CompararTextosAvanzado() {

        setLayout(null);

        // ---------------------------------------------------
        // TEXTAREA 1 CON SCROLL
        // ---------------------------------------------------
        area1 = new JTextArea();
        JScrollPane scroll1 = new JScrollPane(area1);
        scroll1.setBounds(20, 20, 200, 120);
        add(scroll1);

        // ---------------------------------------------------
        // TEXTAREA 2 CON SCROLL
        // ---------------------------------------------------
        area2 = new JTextArea();
        JScrollPane scroll2 = new JScrollPane(area2);
        scroll2.setBounds(240, 20, 200, 120);
        add(scroll2);

        // ---------------------------------------------------
        // BOTÓN PARA COMPARAR
        // ---------------------------------------------------
        botonComparar = new JButton("Comparar");
        botonComparar.setBounds(170, 160, 120, 30);
        add(botonComparar);
        botonComparar.addActionListener(this);

        // ---------------------------------------------------
        // LABEL PARA MOSTRAR RESULTADOS
        // ---------------------------------------------------
        resultado = new JLabel("Resultado: ");
        resultado.setBounds(20, 210, 420, 30);
        add(resultado);

        // ---------------------------------------------------
        // CONFIGURACIÓN DE LA VENTANA
        // ---------------------------------------------------
        setTitle("Comparación Avanzada de Textos");
        setSize(480, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    // ---------------------------------------------------
    // EVENTO DEL BOTÓN
    // ---------------------------------------------------
    public void actionPerformed(ActionEvent e) {

        String t1 = area1.getText();
        String t2 = area2.getText();

        // 1. Comparación EXACTA
        if (t1.equals(t2)) {
            resultado.setText("Resultado: Los textos son EXACTAMENTE iguales.");
            return;
        }

        // 2. Comparación ignorando mayúsculas/minúsculas
        if (t1.equalsIgnoreCase(t2)) {
            resultado.setText("Resultado: Son iguales ignorando mayúsculas/minúsculas.");
            return;
        }

        // 3. Comparación ignorando espacios en blanco
        String sinEsp1 = t1.replaceAll("\\s+", "");
        String sinEsp2 = t2.replaceAll("\\s+", "");

        if (sinEsp1.equals(sinEsp2)) {
            resultado.setText("Resultado: Son iguales ignorando espacios en blanco.");
            return;
        }

        // 4. Mostrar diferencias básicas
        String diferencia = obtenerDiferencia(t1, t2);
        resultado.setText("Diferencias: " + diferencia);
    }

    // ---------------------------------------------------
    // MÉTODO PARA DETECTAR DIFERENCIAS ENTRE TEXTOS
    // ---------------------------------------------------
    private String obtenerDiferencia(String a, String b) {

        int min = Math.min(a.length(), b.length());

        for (int i = 0; i < min; i++) {
            if (a.charAt(i) != b.charAt(i)) {
                return "Difieren desde el carácter " + i +
                       " ('" + a.charAt(i) + "' vs '" + b.charAt(i) + "')";
            }
        }

        if (a.length() != b.length()) {
            return "Los textos tienen distinta longitud.";
        }

        return "Diferencias no identificadas.";
    }

    // ---------------------------------------------------
    // MAIN
    // ---------------------------------------------------
    public static void main(String[] args) {
        new CompararTextosAvanzado().setVisible(true);
    }
}

