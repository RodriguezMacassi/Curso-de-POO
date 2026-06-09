
/*3. Simulador de configuración de ordenador

Crear una interfaz que permita configurar un ordenador por piezas. Usar JComboBox para procesador, memoria RAM y disco; 
JCheckBox para periféricos adicionales; JRadioButton para elegir sistema operativo; 
JTextField para introducir nombre del cliente y presupuesto máximo; 
y JTextArea para mostrar la configuración final. Los botones deberán 
calcular precio, comprobar presupuesto y generar informe. El menú permitirá cambiar entre modo “Básico” y “Avanzado”.
 * */
package ejercicios;
 
import javax.swing.*;
import java.awt.event.*;

@SuppressWarnings({ "serial", "unused" })
public class ConfiguradorPC extends JFrame {

    // Campos de texto
    private JTextField txtCliente, txtPresupuesto;
    // ComboBox
    private JComboBox<String> comboCPU, comboRAM, comboDisco;
    // CheckBox
    private JCheckBox chkMonitor, chkTeclado, chkRaton, chkImpresora;
    // RadioButton
    private JRadioButton rbtnWindows, rbtnLinux;
    private ButtonGroup grupoSO;
    // Área de texto
    private JTextArea areaResumen;
    // Botones
    private JButton btnCalcular, btnComprobar, btnInforme;
    // Menú
    private JMenuItem itemBasico, itemAvanzado;

    public ConfiguradorPC() {
        setTitle("Simulador de configuración de ordenador");
        setLayout(null);

        // --- JTextField ---
        JLabel lblCliente = new JLabel("Cliente:");
        lblCliente.setBounds(20, 20, 80, 25);
        add(lblCliente);
        txtCliente = new JTextField();
        txtCliente.setBounds(100, 20, 150, 25);
        add(txtCliente);

        JLabel lblPresupuesto = new JLabel("Presupuesto máximo (€):");
        lblPresupuesto.setBounds(20, 55, 180, 25);
        add(lblPresupuesto);
        txtPresupuesto = new JTextField();
        txtPresupuesto.setBounds(200, 55, 100, 25);
        add(txtPresupuesto);

        // --- JComboBox ---
        JLabel lblCPU = new JLabel("Procesador:");
        lblCPU.setBounds(20, 90, 100, 25);
        add(lblCPU);
        comboCPU = new JComboBox<>(new String[]{"Intel i5", "Intel i7", "AMD Ryzen 5", "AMD Ryzen 7"});
        comboCPU.setBounds(120, 90, 150, 25);
        add(comboCPU);

        JLabel lblRAM = new JLabel("Memoria RAM:");
        lblRAM.setBounds(20, 125, 100, 25);
        add(lblRAM);
        comboRAM = new JComboBox<>(new String[]{"8 GB", "16 GB", "32 GB"});
        comboRAM.setBounds(120, 125, 150, 25);
        add(comboRAM);

        JLabel lblDisco = new JLabel("Disco:");
        lblDisco.setBounds(20, 160, 100, 25);
        add(lblDisco);
        comboDisco = new JComboBox<>(new String[]{"SSD 512 GB", "SSD 1 TB", "HDD 2 TB"});
        comboDisco.setBounds(120, 160, 150, 25);
        add(comboDisco);

        // --- JCheckBox ---
        JLabel lblPerifericos = new JLabel("Periféricos adicionales:");
        lblPerifericos.setBounds(20, 195, 150, 25);
        add(lblPerifericos);
        chkMonitor = new JCheckBox("Monitor");
        chkMonitor.setBounds(20, 225, 100, 25);
        add(chkMonitor);
        chkTeclado = new JCheckBox("Teclado");
        chkTeclado.setBounds(120, 225, 100, 25);
        add(chkTeclado);
        chkRaton = new JCheckBox("Ratón");
        chkRaton.setBounds(220, 225, 100, 25);
        add(chkRaton);
        chkImpresora = new JCheckBox("Impresora");
        chkImpresora.setBounds(320, 225, 120, 25);
        add(chkImpresora);

        // --- JRadioButton ---
        JLabel lblSO = new JLabel("Sistema operativo:");
        lblSO.setBounds(20, 260, 150, 25);
        add(lblSO);
        rbtnWindows = new JRadioButton("Windows");
        rbtnWindows.setBounds(170, 260, 100, 25);
        rbtnLinux = new JRadioButton("Linux");
        rbtnLinux.setBounds(270, 260, 100, 25);
        add(rbtnWindows);
        add(rbtnLinux);
        grupoSO = new ButtonGroup();
        grupoSO.add(rbtnWindows);
        grupoSO.add(rbtnLinux);

        // --- JTextArea ---
        areaResumen = new JTextArea();
        JScrollPane scroll = new JScrollPane(areaResumen);
        scroll.setBounds(20, 300, 420, 120);
        add(scroll);

        // --- Botones ---
        btnCalcular = new JButton("Calcular precio");
        btnCalcular.setBounds(20, 430, 140, 30);
        add(btnCalcular);
        btnComprobar = new JButton("Comprobar presupuesto");
        btnComprobar.setBounds(170, 430, 180, 30);
        add(btnComprobar);
        btnInforme = new JButton("Generar informe");
        btnInforme.setBounds(360, 430, 150, 30);
        add(btnInforme);

        // --- Menú ---
        JMenuBar barra = new JMenuBar();
        JMenu menuModo = new JMenu("Modo");
        itemBasico = new JMenuItem("Básico");
        itemAvanzado = new JMenuItem("Avanzado");
        menuModo.add(itemBasico);
        menuModo.add(itemAvanzado);
        barra.add(menuModo);
        setJMenuBar(barra);

        // --- Acciones ---
        btnCalcular.addActionListener(e -> calcularPrecio());
        btnComprobar.addActionListener(e -> comprobarPresupuesto());
        btnInforme.addActionListener(e -> generarInforme());
        itemBasico.addActionListener(e -> setSize(500, 520));
        itemAvanzado.addActionListener(e -> setSize(700, 600));

        setSize(520, 520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private double calcularPrecio() {
        double precio = 0;

        // CPU
        switch ((String) comboCPU.getSelectedItem()) {
            case "Intel i5" -> precio += 200;
            case "Intel i7" -> precio += 300;
            case "AMD Ryzen 5" -> precio += 220;
            case "AMD Ryzen 7" -> precio += 320;
        }

        // RAM
        switch ((String) comboRAM.getSelectedItem()) {
            case "8 GB" -> precio += 60;
            case "16 GB" -> precio += 100;
            case "32 GB" -> precio += 180;
        }

        // Disco
        switch ((String) comboDisco.getSelectedItem()) {
            case "SSD 512 GB" -> precio += 80;
            case "SSD 1 TB" -> precio += 120;
            case "HDD 2 TB" -> precio += 100;
        }

        // Periféricos
        if (chkMonitor.isSelected()) precio += 150;
        if (chkTeclado.isSelected()) precio += 30;
        if (chkRaton.isSelected()) precio += 20;
        if (chkImpresora.isSelected()) precio += 100;

        // Sistema operativo
        if (rbtnWindows.isSelected()) precio += 120;
        if (rbtnLinux.isSelected()) precio += 0;

        areaResumen.setText("Precio total estimado: " + precio + " €");
        return precio;
    }

    private void comprobarPresupuesto() {
        try {
            double presupuesto = Double.parseDouble(txtPresupuesto.getText());
            double precio = calcularPrecio();
            if (precio <= presupuesto) {
                JOptionPane.showMessageDialog(this, "Configuración dentro del presupuesto");
            } else {
                JOptionPane.showMessageDialog(this, "Presupuesto insuficiente");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un presupuesto válido");
        }
    }

    private void generarInforme() {
        String cliente = txtCliente.getText();
        double precio = calcularPrecio();
        areaResumen.append("\n\nINFORME DE CONFIGURACIÓN\nCliente: " + cliente +
                "\nProcesador: " + comboCPU.getSelectedItem() +
                "\nRAM: " + comboRAM.getSelectedItem() +
                "\nDisco: " + comboDisco.getSelectedItem() +
                "\nPeriféricos: " +
                (chkMonitor.isSelected() ? "Monitor " : "") +
                (chkTeclado.isSelected() ? "Teclado " : "") +
                (chkRaton.isSelected() ? "Ratón " : "") +
                (chkImpresora.isSelected() ? "Impresora " : "") +
                "\nSistema operativo: " +
                (rbtnWindows.isSelected() ? "Windows" : rbtnLinux.isSelected() ? "Linux" : "No seleccionado") +
                "\nPrecio total: " + precio + " €");
    }

    public static void main(String[] args) {
        new ConfiguradorPC();
    }
}
