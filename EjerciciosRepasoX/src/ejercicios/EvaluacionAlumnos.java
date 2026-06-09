/*
 * 6. Panel de evaluación de alumnos

Diseñar una aplicación en la que se introduzcan nombre del alumno y tres notas mediante JTextField. 
El módulo se elegirá con JComboBox; los criterios superados mediante JCheckBox; 
y la convocatoria mediante JRadioButton. Al pulsar “Evaluar”, el programa calculará la media, 
aplicará penalizaciones o mejoras según los criterios,
 mostrará el informe completo en un JTextArea y actualizará el título con “Aprobado” o “Suspenso”. 
El menú incluirá opciones para limpiar y cambiar formato de presentación.*/
 package ejercicios;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

@SuppressWarnings({ "serial", "unused" })
public class EvaluacionAlumnos extends JFrame {

    // Campos de texto
    private JTextField txtNombre, txtNota1, txtNota2, txtNota3;
    // ComboBox
    private JComboBox<String> comboModulo;
    // CheckBox
    private JCheckBox chkParticipacion, chkProyecto, chkAsistencia;
    // RadioButton
    private JRadioButton rbtnOrdinaria, rbtnExtraordinaria;
    private ButtonGroup grupoConvocatoria;
    // Área de texto
    private JTextArea areaInforme;
    // Botones
    private JButton btnEvaluar;
    // Menú
    private JMenuItem itemLimpiar, itemFormato;

    public EvaluacionAlumnos() {
        setTitle("Panel de evaluación de alumnos");
        setLayout(null);

        // --- JTextField ---
        JLabel lblNombre = new JLabel("Nombre del alumno:");
        lblNombre.setBounds(20, 20, 150, 25);
        add(lblNombre);
        txtNombre = new JTextField();
        txtNombre.setBounds(180, 20, 150, 25);
        add(txtNombre);

        JLabel lblNota1 = new JLabel("Nota 1:");
        lblNota1.setBounds(20, 55, 80, 25);
        add(lblNota1);
        txtNota1 = new JTextField();
        txtNota1.setBounds(100, 55, 80, 25);
        add(txtNota1);

        JLabel lblNota2 = new JLabel("Nota 2:");
        lblNota2.setBounds(200, 55, 80, 25);
        add(lblNota2);
        txtNota2 = new JTextField();
        txtNota2.setBounds(260, 55, 80, 25);
        add(txtNota2);

        JLabel lblNota3 = new JLabel("Nota 3:");
        lblNota3.setBounds(360, 55, 80, 25);
        add(lblNota3);
        txtNota3 = new JTextField();
        txtNota3.setBounds(420, 55, 80, 25);
        add(txtNota3);

        // --- JComboBox ---
        JLabel lblModulo = new JLabel("Módulo:");
        lblModulo.setBounds(20, 90, 80, 25);
        add(lblModulo);
        comboModulo = new JComboBox<>(new String[]{
                "Programación", "Bases de Datos", "Sistemas", "Entornos de Desarrollo"
        });
        comboModulo.setBounds(100, 90, 200, 25);
        add(comboModulo);

        // --- JCheckBox ---
        JLabel lblCriterios = new JLabel("Criterios superados:");
        lblCriterios.setBounds(20, 125, 150, 25);
        add(lblCriterios);
        chkParticipacion = new JCheckBox("Participación activa");
        chkParticipacion.setBounds(20, 155, 150, 25);
        add(chkParticipacion);
        chkProyecto = new JCheckBox("Proyecto entregado");
        chkProyecto.setBounds(180, 155, 150, 25);
        add(chkProyecto);
        chkAsistencia = new JCheckBox("Buena asistencia");
        chkAsistencia.setBounds(340, 155, 150, 25);
        add(chkAsistencia);

        // --- JRadioButton ---
        JLabel lblConvocatoria = new JLabel("Convocatoria:");
        lblConvocatoria.setBounds(20, 190, 100, 25);
        add(lblConvocatoria);
        rbtnOrdinaria = new JRadioButton("Ordinaria");
        rbtnOrdinaria.setBounds(120, 190, 100, 25);
        rbtnExtraordinaria = new JRadioButton("Extraordinaria");
        rbtnExtraordinaria.setBounds(220, 190, 120, 25);
        add(rbtnOrdinaria);
        add(rbtnExtraordinaria);
        grupoConvocatoria = new ButtonGroup();
        grupoConvocatoria.add(rbtnOrdinaria);
        grupoConvocatoria.add(rbtnExtraordinaria);

        // --- JTextArea ---
        areaInforme = new JTextArea();
        JScrollPane scroll = new JScrollPane(areaInforme);
        scroll.setBounds(20, 230, 480, 120);
        add(scroll);

        // --- Botón ---
        btnEvaluar = new JButton("Evaluar");
        btnEvaluar.setBounds(20, 360, 120, 30);
        add(btnEvaluar);

        // --- Menú ---
        JMenuBar barra = new JMenuBar();
        JMenu menu = new JMenu("Opciones");
        itemLimpiar = new JMenuItem("Limpiar");
        itemFormato = new JMenuItem("Cambiar formato");
        menu.add(itemLimpiar);
        menu.add(itemFormato);
        barra.add(menu);
        setJMenuBar(barra);

        // --- Acciones ---
        btnEvaluar.addActionListener(e -> evaluar());
        itemLimpiar.addActionListener(e -> limpiar());
        itemFormato.addActionListener(e -> cambiarFormato());

        setSize(550, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void evaluar() {
        try {
            double n1 = Double.parseDouble(txtNota1.getText());
            double n2 = Double.parseDouble(txtNota2.getText());
            double n3 = Double.parseDouble(txtNota3.getText());
            double media = (n1 + n2 + n3) / 3;

            // Aplicar mejoras o penalizaciones
            if (chkParticipacion.isSelected()) media += 0.5;
            if (chkProyecto.isSelected()) media += 0.5;
            if (!chkAsistencia.isSelected()) media -= 0.5;

            // Convocatoria
            if (rbtnExtraordinaria.isSelected()) media -= 0.3;

            // Determinar resultado
            String resultado = media >= 5 ? "Aprobado" : "Suspenso";
            setTitle("Panel de evaluación - " + resultado);

            // Mostrar informe
            areaInforme.setText("INFORME DE EVALUACIÓN\n\n" +
                    "Alumno: " + txtNombre.getText() +
                    "\nMódulo: " + comboModulo.getSelectedItem() +
                    "\nNotas: " + n1 + ", " + n2 + ", " + n3 +
                    "\nMedia final: " + String.format("%.2f", media) +
                    "\nResultado: " + resultado);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese notas válidas (números)");
        }
    }

    private void limpiar() {
        txtNombre.setText("");
        txtNota1.setText("");
        txtNota2.setText("");
        txtNota3.setText("");
        comboModulo.setSelectedIndex(0);
        chkParticipacion.setSelected(false);
        chkProyecto.setSelected(false);
        chkAsistencia.setSelected(false);
        grupoConvocatoria.clearSelection();
        areaInforme.setText("");
        setTitle("Panel de evaluación de alumnos");
    }

    private void cambiarFormato() {
        areaInforme.setFont(new Font("Monospaced", Font.BOLD, 14));
        getContentPane().setBackground(Color.LIGHT_GRAY);
    }

    public static void main(String[] args) {
        new EvaluacionAlumnos();
    }
}
