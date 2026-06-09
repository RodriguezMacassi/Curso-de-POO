/*. Sistema de diagnóstico de vehículos

Crear una aplicación para registrar revisiones de coches. Introducir matrícula, propietario, 
kilometraje y año mediante JTextField; seleccionar tipo de vehículo y avería mediante JComboBox; 
marcar síntomas con JCheckBox; elegir nivel de gravedad con JRadioButton; y escribir observaciones en JTextArea. 
Al pulsar “Diagnosticar”, deberá generarse un informe técnico, calcular coste estimado y mostrar recomendaciones. 
El menú incluirá opciones para nuevo diagnóstico, guardar informe simulado y salir.
 * 
 * */
 package ejercicios;

import javax.swing.*;
import java.awt.event.*;

@SuppressWarnings({ "serial", "unused" })
public class DiagnosticoVehiculos extends JFrame {

    // Campos de texto
    private JTextField txtMatricula, txtPropietario, txtKilometraje, txtAnio;
    // ComboBox
    private JComboBox<String> comboTipo, comboAveria;
    // CheckBox
    private JCheckBox chkMotor, chkFrenos, chkSuspension, chkElectricidad;
    // RadioButton
    private JRadioButton rbtnAlta, rbtnMedia, rbtnBaja;
    private ButtonGroup grupoGravedad;
    // Área de texto
    private JTextArea areaInforme;
    // Botones
    private JButton btnDiagnosticar;
    // Menú
    private JMenuItem itemNuevo, itemGuardar, itemSalir;

    public DiagnosticoVehiculos() {
        setTitle("Sistema de diagnóstico de vehículos");
        setLayout(null);

        // --- JTextField ---
        JLabel lblMatricula = new JLabel("Matrícula:");
        lblMatricula.setBounds(20, 20, 80, 25);
        add(lblMatricula);
        txtMatricula = new JTextField();
        txtMatricula.setBounds(100, 20, 150, 25);
        add(txtMatricula);

        JLabel lblPropietario = new JLabel("Propietario:");
        lblPropietario.setBounds(20, 55, 80, 25);
        add(lblPropietario);
        txtPropietario = new JTextField();
        txtPropietario.setBounds(100, 55, 150, 25);
        add(txtPropietario);

        JLabel lblKm = new JLabel("Kilometraje:");
        lblKm.setBounds(20, 90, 80, 25);
        add(lblKm);
        txtKilometraje = new JTextField();
        txtKilometraje.setBounds(100, 90, 100, 25);
        add(txtKilometraje);

        JLabel lblAnio = new JLabel("Año:");
        lblAnio.setBounds(20, 125, 80, 25);
        add(lblAnio);
        txtAnio = new JTextField();
        txtAnio.setBounds(100, 125, 100, 25);
        add(txtAnio);

        // --- JComboBox ---
        JLabel lblTipo = new JLabel("Tipo de vehículo:");
        lblTipo.setBounds(20, 160, 120, 25);
        add(lblTipo);
        comboTipo = new JComboBox<>(new String[]{"Turismo", "SUV", "Furgoneta", "Camión"});
        comboTipo.setBounds(140, 160, 150, 25);
        add(comboTipo);

        JLabel lblAveria = new JLabel("Tipo de avería:");
        lblAveria.setBounds(20, 195, 120, 25);
        add(lblAveria);
        comboAveria = new JComboBox<>(new String[]{"Motor", "Frenos", "Suspensión", "Electricidad", "Otros"});
        comboAveria.setBounds(140, 195, 150, 25);
        add(comboAveria);

        // --- JCheckBox ---
        JLabel lblSintomas = new JLabel("Síntomas:");
        lblSintomas.setBounds(20, 230, 100, 25);
        add(lblSintomas);
        chkMotor = new JCheckBox("Ruido motor");
        chkMotor.setBounds(20, 260, 120, 25);
        add(chkMotor);
        chkFrenos = new JCheckBox("Frenado irregular");
        chkFrenos.setBounds(150, 260, 150, 25);
        add(chkFrenos);
        chkSuspension = new JCheckBox("Vibraciones");
        chkSuspension.setBounds(310, 260, 120, 25);
        add(chkSuspension);
        chkElectricidad = new JCheckBox("Fallo eléctrico");
        chkElectricidad.setBounds(440, 260, 120, 25);
        add(chkElectricidad);

        // --- JRadioButton ---
        JLabel lblGravedad = new JLabel("Nivel de gravedad:");
        lblGravedad.setBounds(20, 295, 150, 25);
        add(lblGravedad);
        rbtnAlta = new JRadioButton("Alta");
        rbtnAlta.setBounds(170, 295, 80, 25);
        rbtnMedia = new JRadioButton("Media");
        rbtnMedia.setBounds(250, 295, 80, 25);
        rbtnBaja = new JRadioButton("Baja");
        rbtnBaja.setBounds(330, 295, 80, 25);
        add(rbtnAlta);
        add(rbtnMedia);
        add(rbtnBaja);
        grupoGravedad = new ButtonGroup();
        grupoGravedad.add(rbtnAlta);
        grupoGravedad.add(rbtnMedia);
        grupoGravedad.add(rbtnBaja);

        // --- JTextArea ---
        JLabel lblObs = new JLabel("Observaciones:");
        lblObs.setBounds(20, 330, 120, 25);
        add(lblObs);
        areaInforme = new JTextArea();
        JScrollPane scroll = new JScrollPane(areaInforme);
        scroll.setBounds(20, 360, 540, 120);
        add(scroll);

        // --- Botón ---
        btnDiagnosticar = new JButton("Diagnosticar");
        btnDiagnosticar.setBounds(20, 490, 150, 30);
        add(btnDiagnosticar);

        // --- Menú ---
        JMenuBar barra = new JMenuBar();
        JMenu menu = new JMenu("Opciones");
        itemNuevo = new JMenuItem("Nuevo diagnóstico");
        itemGuardar = new JMenuItem("Guardar informe");
        itemSalir = new JMenuItem("Salir");
        menu.add(itemNuevo);
        menu.add(itemGuardar);
        menu.add(itemSalir);
        barra.add(menu);
        setJMenuBar(barra);

        // --- Acciones ---
        btnDiagnosticar.addActionListener(e -> diagnosticar());
        itemNuevo.addActionListener(e -> limpiar());
        itemGuardar.addActionListener(e -> guardarInforme());
        itemSalir.addActionListener(e -> System.exit(0));

        setSize(600, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void diagnosticar() {
        try {
            int km = Integer.parseInt(txtKilometraje.getText());
            int anio = Integer.parseInt(txtAnio.getText());
            double coste = 50;

            switch ((String) comboAveria.getSelectedItem()) {
                case "Motor" -> coste += 300;
                case "Frenos" -> coste += 150;
                case "Suspensión" -> coste += 200;
                case "Electricidad" -> coste += 100;
                case "Otros" -> coste += 80;
            }

            if (chkMotor.isSelected()) coste += 50;
            if (chkFrenos.isSelected()) coste += 40;
            if (chkSuspension.isSelected()) coste += 30;
            if (chkElectricidad.isSelected()) coste += 20;

            String gravedad;
            if (rbtnAlta.isSelected()) {
                gravedad = "Alta";
                coste *= 1.5;
            } else if (rbtnMedia.isSelected()) {
                gravedad = "Media";
                coste *= 1.2;
            } else {
                gravedad = "Baja";
            }

            String recomendacion = switch (gravedad) {
                case "Alta" -> "Reparación inmediata recomendada.";
                case "Media" -> "Revisión en los próximos días.";
                default -> "Mantenimiento preventivo suficiente.";
            };

            areaInforme.setText("INFORME TÉCNICO\n\n" +
                    "Matrícula: " + txtMatricula.getText() +
                    "\nPropietario: " + txtPropietario.getText() +
                    "\nTipo de vehículo: " + comboTipo.getSelectedItem() +
                    "\nAvería: " + comboAveria.getSelectedItem() +
                    "\nKilometraje: " + km + " km" +
                    "\nAño: " + anio +
                    "\nGravedad: " + gravedad +
                    "\nCoste estimado: " + String.format("%.2f", coste) + " €" +
                    "\nRecomendación: " + recomendacion);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese valores numéricos válidos para kilometraje y año");
        }
    }

    private void limpiar() {
        txtMatricula.setText("");
        txtPropietario.setText("");
        txtKilometraje.setText("");
        txtAnio.setText("");
        comboTipo.setSelectedIndex(0);
        comboAveria.setSelectedIndex(0);
        chkMotor.setSelected(false);
        chkFrenos.setSelected(false);
        chkSuspension.setSelected(false);
        chkElectricidad.setSelected(false);
        grupoGravedad.clearSelection();
        areaInforme.setText("");
    }

    private void guardarInforme() {
        JOptionPane.showMessageDialog(this,
                "Informe técnico guardado correctamente (simulación).",
                "Guardar informe",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // ⭐ MÉTODO MAIN PARA EJECUTAR EL PROGRAMA
    public static void main(String[] args) {
        new DiagnosticoVehiculos();
    }
}

