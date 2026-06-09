/*7.	Editor de comunicados con opciones de envío
Crear una aplicación para redactar comunicados internos.
 Usar JTextField para remitente, destinatario y asunto; 
 JComboBox para departamento; JCheckBox para marcar copia, urgente y confidencial; 
 JRadioButton para elegir canal de envío; y JTextArea para redactar el mensaje. Los botones permitirán generar vista previa, limpiar y enviar. 
 El menú superior deberá incluir opciones para insertar plantilla, borrar texto y salir.

 * */package ejercicios;

import javax.swing.*;
import java.awt.event.*;

@SuppressWarnings({ "serial", "unused" })
public class CalculadoraGimnasio extends JFrame {

    // Campos de texto
    private JTextField txtNombre, txtEdad, txtMeses;
    // ComboBox
    private JComboBox<String> comboPlan;
    // CheckBox
    private JCheckBox chkPiscina, chkSpa, chkEntrenador;
    // RadioButton
    private JRadioButton rbtnAdulto, rbtnEstudiante, rbtnSenior;
    private ButtonGroup grupoCliente;
    // Área de texto
    private JTextArea areaDesglose;
    // Botones
    private JButton btnCalcular, btnDescuento, btnConfirmar;
    // Menú
    private JMenuItem itemTamano, itemReiniciar;

    public CalculadoraGimnasio() {
        setTitle("Calculadora de tarifas de gimnasio");
        setLayout(null);

        // --- JTextField ---
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 20, 80, 25);
        add(lblNombre);
        txtNombre = new JTextField();
        txtNombre.setBounds(100, 20, 150, 25);
        add(txtNombre);

        JLabel lblEdad = new JLabel("Edad:");
        lblEdad.setBounds(20, 55, 80, 25);
        add(lblEdad);
        txtEdad = new JTextField();
        txtEdad.setBounds(100, 55, 80, 25);
        add(txtEdad);

        JLabel lblMeses = new JLabel("Meses contratados:");
        lblMeses.setBounds(20, 90, 150, 25);
        add(lblMeses);
        txtMeses = new JTextField();
        txtMeses.setBounds(170, 90, 80, 25);
        add(txtMeses);

        // --- JComboBox ---
        JLabel lblPlan = new JLabel("Plan:");
        lblPlan.setBounds(20, 125, 80, 25);
        add(lblPlan);
        comboPlan = new JComboBox<>(new String[]{"Básico", "Premium", "Elite"});
        comboPlan.setBounds(100, 125, 150, 25);
        add(comboPlan);

        // --- JCheckBox ---
        JLabel lblExtras = new JLabel("Servicios extra:");
        lblExtras.setBounds(20, 160, 120, 25);
        add(lblExtras);
        chkPiscina = new JCheckBox("Piscina");
        chkPiscina.setBounds(20, 190, 100, 25);
        add(chkPiscina);
        chkSpa = new JCheckBox("Spa");
        chkSpa.setBounds(120, 190, 100, 25);
        add(chkSpa);
        chkEntrenador = new JCheckBox("Entrenador personal");
        chkEntrenador.setBounds(220, 190, 180, 25);
        add(chkEntrenador);

        // --- JRadioButton ---
        JLabel lblTipo = new JLabel("Tipo de cliente:");
        lblTipo.setBounds(20, 225, 120, 25);
        add(lblTipo);
        rbtnAdulto = new JRadioButton("Adulto");
        rbtnAdulto.setBounds(140, 225, 80, 25);
        rbtnEstudiante = new JRadioButton("Estudiante");
        rbtnEstudiante.setBounds(220, 225, 100, 25);
        rbtnSenior = new JRadioButton("Senior");
        rbtnSenior.setBounds(320, 225, 100, 25);
        add(rbtnAdulto);
        add(rbtnEstudiante);
        add(rbtnSenior);
        grupoCliente = new ButtonGroup();
        grupoCliente.add(rbtnAdulto);
        grupoCliente.add(rbtnEstudiante);
        grupoCliente.add(rbtnSenior);

        // --- JTextArea ---
        areaDesglose = new JTextArea();
        JScrollPane scroll = new JScrollPane(areaDesglose);
        scroll.setBounds(20, 260, 420, 120);
        add(scroll);

        // --- Botones ---
        btnCalcular = new JButton("Calcular cuota");
        btnCalcular.setBounds(20, 390, 140, 30);
        add(btnCalcular);
        btnDescuento = new JButton("Aplicar descuento");
        btnDescuento.setBounds(170, 390, 160, 30);
        add(btnDescuento);
        btnConfirmar = new JButton("Confirmar inscripción");
        btnConfirmar.setBounds(340, 390, 180, 30);
        add(btnConfirmar);

        // --- Menú ---
        JMenuBar barra = new JMenuBar();
        JMenu menu = new JMenu("Opciones");
        itemTamano = new JMenuItem("Modificar tamaño");
        itemReiniciar = new JMenuItem("Reiniciar controles");
        menu.add(itemTamano);
        menu.add(itemReiniciar);
        barra.add(menu);
        setJMenuBar(barra);

        // --- Acciones ---
        btnCalcular.addActionListener(e -> calcularCuota());
        btnDescuento.addActionListener(e -> aplicarDescuento());
        btnConfirmar.addActionListener(e -> confirmar());
        itemTamano.addActionListener(e -> setSize(600, 550));
        itemReiniciar.addActionListener(e -> reiniciar());

        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private double calcularCuota() {
        try {
            int meses = Integer.parseInt(txtMeses.getText());
            double cuotaBase = switch ((String) comboPlan.getSelectedItem()) {
                case "Básico" -> 30;
                case "Premium" -> 50;
                case "Elite" -> 80;
                default -> 0;
            };

            double total = cuotaBase * meses;

            if (chkPiscina.isSelected()) total += 10 * meses;
            if (chkSpa.isSelected()) total += 15 * meses;
            if (chkEntrenador.isSelected()) total += 25 * meses;

            areaDesglose.setText("Cuota base mensual: " + cuotaBase + " €\n" +
                    "Meses contratados: " + meses + "\n" +
                    "Total sin descuento: " + total + " €");
            return total;
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un número válido de meses");
            return 0;
        }
    }

    private void aplicarDescuento() {
        double total = calcularCuota();
        double descuento = 0;

        if (rbtnEstudiante.isSelected()) descuento = 0.15;
        else if (rbtnSenior.isSelected()) descuento = 0.10;

        double totalConDescuento = total * (1 - descuento);
        areaDesglose.append("\nDescuento aplicado: " + (descuento * 100) + "%\n" +
                "Total final: " + String.format("%.2f", totalConDescuento) + " €");
    }

    private void confirmar() {
        JOptionPane.showMessageDialog(this, "Inscripción confirmada correctamente");
    }

    private void reiniciar() {
        txtNombre.setText("");
        txtEdad.setText("");
        txtMeses.setText("");
        comboPlan.setSelectedIndex(0);
        chkPiscina.setSelected(false);
        chkSpa.setSelected(false);
        chkEntrenador.setSelected(false);
        grupoCliente.clearSelection();
        areaDesglose.setText("");
    }

    public static void main(String[] args) {
        new CalculadoraGimnasio();
    }
}

