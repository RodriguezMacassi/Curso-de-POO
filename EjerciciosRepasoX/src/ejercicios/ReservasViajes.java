
/*5. Sistema de reservas de viajes

Crear un formulario para reservar viajes. 
Deberá permitir introducir nombre del viajero, número de personas y días mediante 
JTextField; seleccionar destino y hotel 
con JComboBox; elegir extras mediante 
JCheckBox; seleccionar tipo de transporte mediante 
JRadioButton; 
y mostrar el presupuesto final en un JTextArea. Incluir botones para calcular, reservar y cancelar,
 además de un menú con opciones de cambio de color, tamaño de ventana y salida.
 * 
 * */
 package ejercicios;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

@SuppressWarnings({ "serial", "unused" })
public class ReservasViajes extends JFrame {

    // Campos de texto
    private JTextField txtNombre, txtPersonas, txtDias;
    // ComboBox
    private JComboBox<String> comboDestino, comboHotel;
    // CheckBox
    private JCheckBox chkExcursion, chkComida, chkSeguro;
    // RadioButton
    private JRadioButton rbtnAvion, rbtnTren, rbtnBus;
    private ButtonGroup grupoTransporte;
    // Área de texto
    private JTextArea areaPresupuesto;
    // Botones
    private JButton btnCalcular, btnReservar, btnCancelar;
    // Menú
    private JMenuItem itemColor, itemTamano, itemSalir;

    public ReservasViajes() {
        setTitle("Sistema de reservas de viajes");
        setLayout(null);

        // --- JTextField ---
        JLabel lblNombre = new JLabel("Nombre del viajero:");
        lblNombre.setBounds(20, 20, 150, 25);
        add(lblNombre);
        txtNombre = new JTextField();
        txtNombre.setBounds(180, 20, 150, 25);
        add(txtNombre);

        JLabel lblPersonas = new JLabel("Número de personas:");
        lblPersonas.setBounds(20, 55, 150, 25);
        add(lblPersonas);
        txtPersonas = new JTextField();
        txtPersonas.setBounds(180, 55, 100, 25);
        add(txtPersonas);

        JLabel lblDias = new JLabel("Número de días:");
        lblDias.setBounds(20, 90, 150, 25);
        add(lblDias);
        txtDias = new JTextField();
        txtDias.setBounds(180, 90, 100, 25);
        add(txtDias);

        // --- JComboBox ---
        JLabel lblDestino = new JLabel("Destino:");
        lblDestino.setBounds(20, 125, 100, 25);
        add(lblDestino);
        comboDestino = new JComboBox<>(new String[]{"París", "Roma", "Londres", "Nueva York", "Tokio"});
        comboDestino.setBounds(180, 125, 150, 25);
        add(comboDestino);

        JLabel lblHotel = new JLabel("Hotel:");
        lblHotel.setBounds(20, 160, 100, 25);
        add(lblHotel);
        comboHotel = new JComboBox<>(new String[]{"3 estrellas", "4 estrellas", "5 estrellas"});
        comboHotel.setBounds(180, 160, 150, 25);
        add(comboHotel);

        // --- JCheckBox ---
        JLabel lblExtras = new JLabel("Extras:");
        lblExtras.setBounds(20, 195, 100, 25);
        add(lblExtras);
        chkExcursion = new JCheckBox("Excursión");
        chkExcursion.setBounds(20, 225, 100, 25);
        add(chkExcursion);
        chkComida = new JCheckBox("Comida incluida");
        chkComida.setBounds(130, 225, 150, 25);
        add(chkComida);
        chkSeguro = new JCheckBox("Seguro de viaje");
        chkSeguro.setBounds(290, 225, 150, 25);
        add(chkSeguro);

        // --- JRadioButton ---
        JLabel lblTransporte = new JLabel("Transporte:");
        lblTransporte.setBounds(20, 260, 100, 25);
        add(lblTransporte);
        rbtnAvion = new JRadioButton("Avión");
        rbtnAvion.setBounds(120, 260, 80, 25);
        rbtnTren = new JRadioButton("Tren");
        rbtnTren.setBounds(200, 260, 80, 25);
        rbtnBus = new JRadioButton("Bus");
        rbtnBus.setBounds(280, 260, 80, 25);
        add(rbtnAvion);
        add(rbtnTren);
        add(rbtnBus);
        grupoTransporte = new ButtonGroup();
        grupoTransporte.add(rbtnAvion);
        grupoTransporte.add(rbtnTren);
        grupoTransporte.add(rbtnBus);

        // --- JTextArea ---
        areaPresupuesto = new JTextArea();
        JScrollPane scroll = new JScrollPane(areaPresupuesto);
        scroll.setBounds(20, 300, 420, 100);
        add(scroll);

        // --- Botones ---
        btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(20, 410, 120, 30);
        add(btnCalcular);
        btnReservar = new JButton("Reservar");
        btnReservar.setBounds(150, 410, 120, 30);
        add(btnReservar);
        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(280, 410, 120, 30);
        add(btnCancelar);

        // --- Menú ---
        JMenuBar barra = new JMenuBar();
        JMenu menu = new JMenu("Opciones");
        itemColor = new JMenuItem("Cambiar color");
        itemTamano = new JMenuItem("Cambiar tamaño");
        itemSalir = new JMenuItem("Salir");
        menu.add(itemColor);
        menu.add(itemTamano);
        menu.add(itemSalir);
        barra.add(menu);
        setJMenuBar(barra);

        // --- Acciones ---
        btnCalcular.addActionListener(e -> calcularPresupuesto());
        btnReservar.addActionListener(e -> reservar());
        btnCancelar.addActionListener(e -> cancelar());
        itemColor.addActionListener(e -> getContentPane().setBackground(Color.CYAN));
        itemTamano.addActionListener(e -> setSize(600, 550));
        itemSalir.addActionListener(e -> System.exit(0));

        setSize(480, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void calcularPresupuesto() {
        try {
            int personas = Integer.parseInt(txtPersonas.getText());
            int dias = Integer.parseInt(txtDias.getText());
            double precioBase = 100 * dias * personas;

            // Destino
            switch ((String) comboDestino.getSelectedItem()) {
                case "París" -> precioBase += 300;
                case "Roma" -> precioBase += 250;
                case "Londres" -> precioBase += 350;
                case "Nueva York" -> precioBase += 800;
                case "Tokio" -> precioBase += 900;
            }

            // Hotel
            switch ((String) comboHotel.getSelectedItem()) {
                case "3 estrellas" -> precioBase += 100;
                case "4 estrellas" -> precioBase += 200;
                case "5 estrellas" -> precioBase += 400;
            }

            // Extras
            if (chkExcursion.isSelected()) precioBase += 150;
            if (chkComida.isSelected()) precioBase += 100;
            if (chkSeguro.isSelected()) precioBase += 80;

            // Transporte
            if (rbtnAvion.isSelected()) precioBase += 500;
            if (rbtnTren.isSelected()) precioBase += 200;
            if (rbtnBus.isSelected()) precioBase += 100;

            areaPresupuesto.setText("Presupuesto total estimado: " + precioBase + " €");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese valores numéricos válidos para personas y días");
        }
    }

    private void reservar() {
        JOptionPane.showMessageDialog(this, "Reserva confirmada correctamente");
    }

    private void cancelar() {
        txtNombre.setText("");
        txtPersonas.setText("");
        txtDias.setText("");
        comboDestino.setSelectedIndex(0);
        comboHotel.setSelectedIndex(0);
        chkExcursion.setSelected(false);
        chkComida.setSelected(false);
        chkSeguro.setSelected(false);
        grupoTransporte.clearSelection();
        areaPresupuesto.setText("");
    }

    public static void main(String[] args) {
        new ReservasViajes();
    }
}
