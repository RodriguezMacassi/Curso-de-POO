/*
 * 2. Aplicación de selección de matrícula de FP
Diseñar un formulario de matrícula en el que se introduzcan nombre, apellidos, DNI y edad 
mediante JTextField. El ciclo y el turno se elegirán con JComboBox; 
los módulos optativos mediante JCheckBox; la modalidad de enseñanza mediante JRadioButton; 
y las observaciones en un JTextArea. Deberá tener botones para validar,
 guardar y reiniciar, además de un menú superior con opciones “Archivo”, “Matrícula” y “Ayuda”.
 * */
package ejercicios;


import javax.swing.*;
import java.awt.event.*;
  

@SuppressWarnings({ "serial", "unused" })
public class MatriculaFP extends JFrame {

    // Campos de texto
    private JTextField txtNombre, txtApellidos, txtDNI, txtEdad;
    // ComboBox
    private JComboBox<String> comboCiclo, comboTurno;
    // CheckBox
    private JCheckBox chkModulo1, chkModulo2, chkModulo3;
    // RadioButton
    private JRadioButton rbtnPresencial, rbtnOnline;
    private ButtonGroup grupoModalidad;
    // Área de texto
    private JTextArea areaObservaciones;
    // Botones
    private JButton btnValidar, btnGuardar, btnReiniciar;
    // Menú
    private JMenuItem itemArchivo, itemMatricula, itemAyuda;

    public MatriculaFP() {
        setTitle("Selección de matrícula de FP");
        setLayout(null);

        // --- JTextField ---
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 20, 80, 25);
        add(lblNombre);
        txtNombre = new JTextField();
        txtNombre.setBounds(100, 20, 150, 25);
        add(txtNombre);

        JLabel lblApellidos = new JLabel("Apellidos:");
        lblApellidos.setBounds(20, 55, 80, 25);
        add(lblApellidos);
        txtApellidos = new JTextField();
        txtApellidos.setBounds(100, 55, 150, 25);
        add(txtApellidos);

        JLabel lblDNI = new JLabel("DNI:");
        lblDNI.setBounds(20, 90, 80, 25);
        add(lblDNI);
        txtDNI = new JTextField();
        txtDNI.setBounds(100, 90, 150, 25);
        add(txtDNI);

        JLabel lblEdad = new JLabel("Edad:");
        lblEdad.setBounds(20, 125, 80, 25);
        add(lblEdad);
        txtEdad = new JTextField();
        txtEdad.setBounds(100, 125, 150, 25);
        add(txtEdad);

        // --- JComboBox ---
        JLabel lblCiclo = new JLabel("Ciclo:");
        lblCiclo.setBounds(20, 160, 80, 25);
        add(lblCiclo);
        comboCiclo = new JComboBox<>(new String[]{
                "Desarrollo de Aplicaciones Multiplataforma",
                "Administración de Sistemas Informáticos",
                "Redes y Ciberseguridad"
        });
        comboCiclo.setBounds(100, 160, 250, 25);
        add(comboCiclo);

        JLabel lblTurno = new JLabel("Turno:");
        lblTurno.setBounds(20, 195, 80, 25);
        add(lblTurno);
        comboTurno = new JComboBox<>(new String[]{"Mañana", "Tarde", "Noche"});
        comboTurno.setBounds(100, 195, 150, 25);
        add(comboTurno);

        // --- JCheckBox ---
        JLabel lblModulos = new JLabel("Módulos optativos:");
        lblModulos.setBounds(20, 230, 150, 25);
        add(lblModulos);
        chkModulo1 = new JCheckBox("Inteligencia Artificial");
        chkModulo1.setBounds(20, 260, 180, 25);
        add(chkModulo1);
        chkModulo2 = new JCheckBox("Desarrollo Web Avanzado");
        chkModulo2.setBounds(200, 260, 180, 25);
        add(chkModulo2);
        chkModulo3 = new JCheckBox("Administración de Bases de Datos");
        chkModulo3.setBounds(380, 260, 220, 25);
        add(chkModulo3);

        // --- JRadioButton ---
        JLabel lblModalidad = new JLabel("Modalidad:");
        lblModalidad.setBounds(20, 295, 100, 25);
        add(lblModalidad);
        rbtnPresencial = new JRadioButton("Presencial");
        rbtnPresencial.setBounds(120, 295, 100, 25);
        rbtnOnline = new JRadioButton("Online");
        rbtnOnline.setBounds(220, 295, 100, 25);
        add(rbtnPresencial);
        add(rbtnOnline);
        grupoModalidad = new ButtonGroup();
        grupoModalidad.add(rbtnPresencial);
        grupoModalidad.add(rbtnOnline);

        // --- JTextArea ---
        JLabel lblObs = new JLabel("Observaciones:");
        lblObs.setBounds(20, 330, 120, 25);
        add(lblObs);
        areaObservaciones = new JTextArea();
        JScrollPane scroll = new JScrollPane(areaObservaciones);
        scroll.setBounds(20, 360, 580, 100);
        add(scroll);

        // --- Botones ---
        btnValidar = new JButton("Validar");
        btnValidar.setBounds(20, 470, 120, 30);
        add(btnValidar);
        btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(150, 470, 120, 30);
        add(btnGuardar);
        btnReiniciar = new JButton("Reiniciar");
        btnReiniciar.setBounds(280, 470, 120, 30);
        add(btnReiniciar);

        // --- Menú ---
        JMenuBar barra = new JMenuBar();
        JMenu menuArchivo = new JMenu("Archivo");
        JMenu menuMatricula = new JMenu("Matrícula");
        JMenu menuAyuda = new JMenu("Ayuda");
        barra.add(menuArchivo);
        barra.add(menuMatricula);
        barra.add(menuAyuda);
        setJMenuBar(barra);

        // --- Acciones ---
        btnValidar.addActionListener(e -> validar());
        btnGuardar.addActionListener(e -> guardar());
        btnReiniciar.addActionListener(e -> reiniciar());

        setSize(650, 560);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void validar() {
        if (txtNombre.getText().isEmpty() || txtApellidos.getText().isEmpty() ||
                txtDNI.getText().isEmpty() || txtEdad.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos obligatorios");
        } else {
            JOptionPane.showMessageDialog(this, "Datos válidos");
        }
    }

    private void guardar() {
        String nombre = txtNombre.getText();
        String apellidos = txtApellidos.getText();
        String dni = txtDNI.getText();
        String edad = txtEdad.getText();
        String ciclo = (String) comboCiclo.getSelectedItem();
        String turno = (String) comboTurno.getSelectedItem();

        String modulos = "";
        if (chkModulo1.isSelected()) modulos += "IA ";
        if (chkModulo2.isSelected()) modulos += "Web ";
        if (chkModulo3.isSelected()) modulos += "BBDD ";

        String modalidad = rbtnPresencial.isSelected() ? "Presencial" :
                           rbtnOnline.isSelected() ? "Online" : "No seleccionada";

        areaObservaciones.setText("MATRÍCULA REGISTRADA\n\n" +
                "Nombre: " + nombre + "\nApellidos: " + apellidos +
                "\nDNI: " + dni + "\nEdad: " + edad +
                "\nCiclo: " + ciclo + "\nTurno: " + turno +
                "\nMódulos optativos: " + modulos +
                "\nModalidad: " + modalidad);
    }

    private void reiniciar() {
        txtNombre.setText("");
        txtApellidos.setText("");
        txtDNI.setText("");
        txtEdad.setText("");
        comboCiclo.setSelectedIndex(0);
        comboTurno.setSelectedIndex(0);
        chkModulo1.setSelected(false);
        chkModulo2.setSelected(false);
        chkModulo3.setSelected(false);
        grupoModalidad.clearSelection();
        areaObservaciones.setText("");
    }

    public static void main(String[] args) {
        new MatriculaFP();
    }
}
