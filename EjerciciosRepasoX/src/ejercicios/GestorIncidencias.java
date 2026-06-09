/*
 * 4. Gestor de incidencias con clasificación automática

Desarrollar una aplicación para registrar incidencias técnicas.
 Se introducirán usuario, aula y equipo mediante JTextField; 
 el tipo de incidencia se seleccionará con JComboBox; la urgencia con JRadioButton; 
 y los elementos afectados con JCheckBox. La descripción irá en un JTextArea. 
 El programa deberá calcular una prioridad final,
 mostrarla en el título de la ventana y permitir exportar el resumen mediante una opción de menú simulada.
 * */

package ejercicios;

import javax.swing.*;
import java.awt.event.*;

@SuppressWarnings("serial")
public class GestorIncidencias extends JFrame {

    // Campos de texto
    private JTextField txtUsuario, txtAula, txtEquipo;
    // ComboBox
    private JComboBox<String> comboTipo;
    // RadioButton
    private JRadioButton rbtnAlta, rbtnMedia, rbtnBaja;
    private ButtonGroup grupoUrgencia;
    // CheckBox
    private JCheckBox chkHardware, chkSoftware, chkRed;
    // Área de texto
    private JTextArea areaDescripcion;
    // Botones
    private JButton btnCalcular;
    // Menú
    private JMenuItem itemExportar, itemSalir;

    public GestorIncidencias() {
        setTitle("Gestor de incidencias técnicas");
        setLayout(null);

        // --- JTextField ---
        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(20, 20, 80, 25);
        add(lblUsuario);
        txtUsuario = new JTextField();
        txtUsuario.setBounds(100, 20, 150, 25);
        add(txtUsuario);

        JLabel lblAula = new JLabel("Aula:");
        lblAula.setBounds(20, 55, 80, 25);
        add(lblAula);
        txtAula = new JTextField();
        txtAula.setBounds(100, 55, 150, 25);
        add(txtAula);

        JLabel lblEquipo = new JLabel("Equipo:");
        lblEquipo.setBounds(20, 90, 80, 25);
        add(lblEquipo);
        txtEquipo = new JTextField();
        txtEquipo.setBounds(100, 90, 150, 25);
        add(txtEquipo);

        // --- JComboBox ---
        JLabel lblTipo = new JLabel("Tipo de incidencia:");
        lblTipo.setBounds(20, 125, 150, 25);
        add(lblTipo);
        comboTipo = new JComboBox<>(new String[]{
                "Fallo de hardware", "Error de software", "Problema de red", "Otros"
        });
        comboTipo.setBounds(160, 125, 180, 25);
        add(comboTipo);

        // --- JRadioButton ---
        JLabel lblUrgencia = new JLabel("Urgencia:");
        lblUrgencia.setBounds(20, 160, 100, 25);
        add(lblUrgencia);
        rbtnAlta = new JRadioButton("Alta");
        rbtnAlta.setBounds(120, 160, 80, 25);
        rbtnMedia = new JRadioButton("Media");
        rbtnMedia.setBounds(200, 160, 80, 25);
        rbtnBaja = new JRadioButton("Baja");
        rbtnBaja.setBounds(280, 160, 80, 25);
        add(rbtnAlta);
        add(rbtnMedia);
        add(rbtnBaja);
        grupoUrgencia = new ButtonGroup();
        grupoUrgencia.add(rbtnAlta);
        grupoUrgencia.add(rbtnMedia);
        grupoUrgencia.add(rbtnBaja);

        // --- JCheckBox ---
        JLabel lblElementos = new JLabel("Elementos afectados:");
        lblElementos.setBounds(20, 195, 150, 25);
        add(lblElementos);
        chkHardware = new JCheckBox("Hardware");
        chkHardware.setBounds(20, 225, 100, 25);
        add(chkHardware);
        chkSoftware = new JCheckBox("Software");
        chkSoftware.setBounds(120, 225, 100, 25);
        add(chkSoftware);
        chkRed = new JCheckBox("Red");
        chkRed.setBounds(220, 225, 100, 25);
        add(chkRed);

        // --- JTextArea ---
        JLabel lblDescripcion = new JLabel("Descripción:");
        lblDescripcion.setBounds(20, 260, 100, 25);
        add(lblDescripcion);
        areaDescripcion = new JTextArea();
        JScrollPane scroll = new JScrollPane(areaDescripcion);
        scroll.setBounds(20, 290, 400, 100);
        add(scroll);

        // --- Botón ---
        btnCalcular = new JButton("Calcular prioridad");
        btnCalcular.setBounds(20, 400, 180, 30);
        add(btnCalcular);

        // --- Menú ---
        JMenuBar barra = new JMenuBar();
        JMenu menu = new JMenu("Opciones");
        itemExportar = new JMenuItem("Exportar resumen");
        itemSalir = new JMenuItem("Salir");
        menu.add(itemExportar);
        menu.add(itemSalir);
        barra.add(menu);
        setJMenuBar(barra);

        // --- Acciones ---
        btnCalcular.addActionListener(e -> calcularPrioridad());
        itemExportar.addActionListener(e -> exportarResumen());
        itemSalir.addActionListener(e -> System.exit(0));

        setSize(480, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void calcularPrioridad() {
        int prioridad = 0;

        // Urgencia
        if (rbtnAlta.isSelected()) prioridad += 3;
        else if (rbtnMedia.isSelected()) prioridad += 2;
        else if (rbtnBaja.isSelected()) prioridad += 1;

        // Elementos afectados
        if (chkHardware.isSelected()) prioridad += 2;
        if (chkSoftware.isSelected()) prioridad += 1;
        if (chkRed.isSelected()) prioridad += 2;

        // Tipo de incidencia
        String tipo = (String) comboTipo.getSelectedItem();
        if ("Fallo de hardware".equals(tipo)) prioridad += 2;
        else if ("Error de software".equals(tipo)) prioridad += 1;
        else if ("Problema de red".equals(tipo)) prioridad += 2;

        // Clasificación final
        String nivel;
        if (prioridad >= 7) nivel = "CRÍTICA";
        else if (prioridad >= 4) nivel = "ALTA";
        else nivel = "MEDIA";

        setTitle("Prioridad: " + nivel);
        areaDescripcion.append("\n\nPrioridad calculada: " + nivel);
    }

    private void exportarResumen() {
        JOptionPane.showMessageDialog(this,
                "Simulación de exportación completada.\nEl resumen se ha guardado correctamente.");
    }

    public static void main(String[] args) {
        new GestorIncidencias();
    }
}

