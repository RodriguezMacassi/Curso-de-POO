/*
 * *9.	Sistema de diagnóstico de vehículos
Crear una aplicación para registrar revisiones de coches. 
Introducir matrícula, propietario, kilometraje y año mediante JTextField; seleccionar tipo de vehículo y avería mediante JComboBox; 
marcar síntomas con JCheckBox; elegir nivel de gravedad con JRadioButton; y escribir observaciones en JTextArea. Al pulsar “Diagnosticar”, 
deberá generarse un informe técnico, calcular coste estimado y mostrar recomendaciones. El menú incluirá opciones para nuevo diagnóstico, guardar informe simulado y salir.

 */ 
package ejercicios;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

@SuppressWarnings({ "serial", "unused" })
public class GestorEncuestas extends JFrame {

    // Campos de texto
    private JTextField txtNombre, txtGrupo;
    // ComboBox
    private JComboBox<String> comboTema;
    // CheckBox
    private JCheckBox chkOpcion1, chkOpcion2, chkOpcion3;
    // RadioButton
    private JRadioButton rbtnExcelente, rbtnBuena, rbtnRegular, rbtnMala;
    private ButtonGroup grupoValoracion;
    // Área de texto
    private JTextArea areaComentarios;
    // Botones
    private JButton btnRegistrar, btnCalcular, btnLimpiar;
    // Menú
    private JMenuItem itemResultados, itemApariencia, itemSalir;

    // Variables para estadísticas
    private int totalEncuestas = 0;
    private int excelentes = 0, buenas = 0, regulares = 0, malas = 0;

    public GestorEncuestas() {
        setTitle("Gestor de encuestas con resultados dinámicos");
        setLayout(null);

        // --- JTextField ---
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 20, 80, 25);
        add(lblNombre);
        txtNombre = new JTextField();
        txtNombre.setBounds(100, 20, 150, 25);
        add(txtNombre);

        JLabel lblGrupo = new JLabel("Grupo:");
        lblGrupo.setBounds(20, 55, 80, 25);
        add(lblGrupo);
        txtGrupo = new JTextField();
        txtGrupo.setBounds(100, 55, 150, 25);
        add(txtGrupo);

        // --- JComboBox ---
        JLabel lblTema = new JLabel("Tema de encuesta:");
        lblTema.setBounds(20, 90, 150, 25);
        add(lblTema);
        comboTema = new JComboBox<>(new String[]{
                "Satisfacción general", "Calidad del servicio", "Instalaciones", "Atención al cliente"
        });
        comboTema.setBounds(170, 90, 200, 25);
        add(comboTema);

        // --- JCheckBox ---
        JLabel lblOpiniones = new JLabel("Opiniones:");
        lblOpiniones.setBounds(20, 125, 100, 25);
        add(lblOpiniones);
        chkOpcion1 = new JCheckBox("Buena organización");
        chkOpcion1.setBounds(20, 155, 180, 25);
        add(chkOpcion1);
        chkOpcion2 = new JCheckBox("Personal amable");
        chkOpcion2.setBounds(200, 155, 150, 25);
        add(chkOpcion2);
        chkOpcion3 = new JCheckBox("Instalaciones adecuadas");
        chkOpcion3.setBounds(360, 155, 180, 25);
        add(chkOpcion3);

        // --- JRadioButton ---
        JLabel lblValoracion = new JLabel("Valoración general:");
        lblValoracion.setBounds(20, 190, 150, 25);
        add(lblValoracion);
        rbtnExcelente = new JRadioButton("Excelente");
        rbtnExcelente.setBounds(170, 190, 100, 25);
        rbtnBuena = new JRadioButton("Buena");
        rbtnBuena.setBounds(270, 190, 80, 25);
        rbtnRegular = new JRadioButton("Regular");
        rbtnRegular.setBounds(350, 190, 90, 25);
        rbtnMala = new JRadioButton("Mala");
        rbtnMala.setBounds(440, 190, 80, 25);
        add(rbtnExcelente);
        add(rbtnBuena);
        add(rbtnRegular);
        add(rbtnMala);
        grupoValoracion = new ButtonGroup();
        grupoValoracion.add(rbtnExcelente);
        grupoValoracion.add(rbtnBuena);
        grupoValoracion.add(rbtnRegular);
        grupoValoracion.add(rbtnMala);

        // --- JTextArea ---
        JLabel lblComentarios = new JLabel("Comentarios:");
        lblComentarios.setBounds(20, 225, 100, 25);
        add(lblComentarios);
        areaComentarios = new JTextArea();
        JScrollPane scroll = new JScrollPane(areaComentarios);
        scroll.setBounds(20, 255, 520, 120);
        add(scroll);

        // --- Botones ---
        btnRegistrar = new JButton("Registrar respuesta");
        btnRegistrar.setBounds(20, 390, 180, 30);
        add(btnRegistrar);
        btnCalcular = new JButton("Calcular estadísticas");
        btnCalcular.setBounds(210, 390, 180, 30);
        add(btnCalcular);
        btnLimpiar = new JButton("Limpiar formulario");
        btnLimpiar.setBounds(400, 390, 180, 30);
        add(btnLimpiar);

        // --- Menú ---
        JMenuBar barra = new JMenuBar();
        JMenu menu = new JMenu("Opciones");
        itemResultados = new JMenuItem("Ver resultados");
        itemApariencia = new JMenuItem("Cambiar apariencia");
        itemSalir = new JMenuItem("Cerrar aplicación");
        menu.add(itemResultados);
        menu.add(itemApariencia);
        menu.add(itemSalir);
        barra.add(menu);
        setJMenuBar(barra);

        // --- Acciones ---
        btnRegistrar.addActionListener(e -> registrarRespuesta());
        btnCalcular.addActionListener(e -> calcularEstadisticas());
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        itemResultados.addActionListener(e -> mostrarResultados());
        itemApariencia.addActionListener(e -> cambiarApariencia());
        itemSalir.addActionListener(e -> System.exit(0));

        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void registrarRespuesta() {
        totalEncuestas++;
        if (rbtnExcelente.isSelected()) excelentes++;
        else if (rbtnBuena.isSelected()) buenas++;
        else if (rbtnRegular.isSelected()) regulares++;
        else if (rbtnMala.isSelected()) malas++;

        JOptionPane.showMessageDialog(this, "Respuesta registrada correctamente");
    }

    private void calcularEstadisticas() {
        if (totalEncuestas == 0) {
            JOptionPane.showMessageDialog(this, "No hay respuestas registradas");
            return;
        }

        double porcExcelente = (excelentes * 100.0) / totalEncuestas;
        double porcBuena = (buenas * 100.0) / totalEncuestas;
        double porcRegular = (regulares * 100.0) / totalEncuestas;
        double porcMala = (malas * 100.0) / totalEncuestas;

        areaComentarios.setText("ESTADÍSTICAS DE ENCUESTA\n\n" +
                "Total de encuestas: " + totalEncuestas +
                "\nExcelente: " + String.format("%.2f", porcExcelente) + "%" +
                "\nBuena: " + String.format("%.2f", porcBuena) + "%" +
                "\nRegular: " + String.format("%.2f", porcRegular) + "%" +
                "\nMala: " + String.format("%.2f", porcMala) + "%");
    }

    private void limpiarFormulario() {
        txtNombre.setText("");
        txtGrupo.setText("");
        comboTema.setSelectedIndex(0);
        chkOpcion1.setSelected(false);
        chkOpcion2.setSelected(false);
        chkOpcion3.setSelected(false);
        grupoValoracion.clearSelection();
        areaComentarios.setText("");
    }

    private void mostrarResultados() {
        JOptionPane.showMessageDialog(this,
                "Encuestas registradas: " + totalEncuestas +
                "\nExcelente: " + excelentes +
                "\nBuena: " + buenas +
                "\nRegular: " + regulares +
                "\nMala: " + malas,
                "Resultados generales",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void cambiarApariencia() {
        getContentPane().setBackground(new Color(220, 240, 255));
        JOptionPane.showMessageDialog(this, "Apariencia actualizada");
    }

    public static void main(String[] args) {
        new GestorEncuestas();
    }
}
