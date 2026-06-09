/*
 * 7. Editor de comunicados con opciones de envío

Crear una aplicación para redactar comunicados internos. Usar JTextField para remitente, destinatario y asunto; 
JComboBox para departamento; JCheckBox para marcar copia, urgente y confidencial; JRadioButton para elegir canal de envío; 
y JTextArea para redactar el mensaje. Los botones permitirán generar vista previa, limpiar y enviar. 
El menú superior deberá incluir opciones para insertar plantilla, borrar texto y salir.*/
package ejercicios;

import javax.swing.*;
import java.awt.event.*;

@SuppressWarnings({ "serial", "unused" })
public class EditorComunicados extends JFrame {

    // Campos de texto
    private JTextField txtRemitente, txtDestinatario, txtAsunto;
    // ComboBox
    private JComboBox<String> comboDepartamento;
    // CheckBox
    private JCheckBox chkCopia, chkUrgente, chkConfidencial;
    // RadioButton
    private JRadioButton rbtnEmail, rbtnIntranet, rbtnSMS;
    private ButtonGroup grupoCanal;
    // Área de texto
    private JTextArea areaMensaje;
    // Botones
    private JButton btnVistaPrevia, btnLimpiar, btnEnviar;
    // Menú
    private JMenuItem itemPlantilla, itemBorrar, itemSalir;

    public EditorComunicados() {
        setTitle("Editor de comunicados internos");
        setLayout(null);

        // --- JTextField ---
        JLabel lblRemitente = new JLabel("Remitente:");
        lblRemitente.setBounds(20, 20, 100, 25);
        add(lblRemitente);
        txtRemitente = new JTextField();
        txtRemitente.setBounds(120, 20, 200, 25);
        add(txtRemitente);

        JLabel lblDestinatario = new JLabel("Destinatario:");
        lblDestinatario.setBounds(20, 55, 100, 25);
        add(lblDestinatario);
        txtDestinatario = new JTextField();
        txtDestinatario.setBounds(120, 55, 200, 25);
        add(txtDestinatario);

        JLabel lblAsunto = new JLabel("Asunto:");
        lblAsunto.setBounds(20, 90, 100, 25);
        add(lblAsunto);
        txtAsunto = new JTextField();
        txtAsunto.setBounds(120, 90, 300, 25);
        add(txtAsunto);

        // --- JComboBox ---
        JLabel lblDepto = new JLabel("Departamento:");
        lblDepto.setBounds(20, 125, 100, 25);
        add(lblDepto);
        comboDepartamento = new JComboBox<>(new String[]{
                "Recursos Humanos", "Finanzas", "Marketing", "IT", "Dirección"
        });
        comboDepartamento.setBounds(120, 125, 200, 25);
        add(comboDepartamento);

        // --- JCheckBox ---
        JLabel lblOpciones = new JLabel("Opciones:");
        lblOpciones.setBounds(20, 160, 100, 25);
        add(lblOpciones);
        chkCopia = new JCheckBox("Con copia");
        chkCopia.setBounds(20, 190, 100, 25);
        add(chkCopia);
        chkUrgente = new JCheckBox("Urgente");
        chkUrgente.setBounds(130, 190, 100, 25);
        add(chkUrgente);
        chkConfidencial = new JCheckBox("Confidencial");
        chkConfidencial.setBounds(240, 190, 120, 25);
        add(chkConfidencial);

        // --- JRadioButton ---
        JLabel lblCanal = new JLabel("Canal de envío:");
        lblCanal.setBounds(20, 225, 120, 25);
        add(lblCanal);
        rbtnEmail = new JRadioButton("Email");
        rbtnEmail.setBounds(140, 225, 80, 25);
        rbtnIntranet = new JRadioButton("Intranet");
        rbtnIntranet.setBounds(220, 225, 100, 25);
        rbtnSMS = new JRadioButton("SMS");
        rbtnSMS.setBounds(320, 225, 80, 25);
        add(rbtnEmail);
        add(rbtnIntranet);
        add(rbtnSMS);
        grupoCanal = new ButtonGroup();
        grupoCanal.add(rbtnEmail);
        grupoCanal.add(rbtnIntranet);
        grupoCanal.add(rbtnSMS);

        // --- JTextArea ---
        JLabel lblMensaje = new JLabel("Mensaje:");
        lblMensaje.setBounds(20, 260, 100, 25);
        add(lblMensaje);
        areaMensaje = new JTextArea();
        JScrollPane scroll = new JScrollPane(areaMensaje);
        scroll.setBounds(20, 290, 480, 120);
        add(scroll);

        // --- Botones ---
        btnVistaPrevia = new JButton("Vista previa");
        btnVistaPrevia.setBounds(20, 420, 130, 30);
        add(btnVistaPrevia);
        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(160, 420, 130, 30);
        add(btnLimpiar);
        btnEnviar = new JButton("Enviar");
        btnEnviar.setBounds(300, 420, 130, 30);
        add(btnEnviar);

        // --- Menú ---
        JMenuBar barra = new JMenuBar();
        JMenu menu = new JMenu("Opciones");
        itemPlantilla = new JMenuItem("Insertar plantilla");
        itemBorrar = new JMenuItem("Borrar texto");
        itemSalir = new JMenuItem("Salir");
        menu.add(itemPlantilla);
        menu.add(itemBorrar);
        menu.add(itemSalir);
        barra.add(menu);
        setJMenuBar(barra);

        // --- Acciones ---
        btnVistaPrevia.addActionListener(e -> vistaPrevia());
        btnLimpiar.addActionListener(e -> limpiar());
        btnEnviar.addActionListener(e -> enviar());
        itemPlantilla.addActionListener(e -> insertarPlantilla());
        itemBorrar.addActionListener(e -> areaMensaje.setText(""));
        itemSalir.addActionListener(e -> System.exit(0));

        setSize(550, 520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void vistaPrevia() {
        String canal = rbtnEmail.isSelected() ? "Email" :
                       rbtnIntranet.isSelected() ? "Intranet" :
                       rbtnSMS.isSelected() ? "SMS" : "No seleccionado";

        String opciones = "";
        if (chkCopia.isSelected()) opciones += "Copia ";
        if (chkUrgente.isSelected()) opciones += "Urgente ";
        if (chkConfidencial.isSelected()) opciones += "Confidencial ";

        areaMensaje.append("\n\n--- VISTA PREVIA ---\n" +
                "Remitente: " + txtRemitente.getText() +
                "\nDestinatario: " + txtDestinatario.getText() +
                "\nAsunto: " + txtAsunto.getText() +
                "\nDepartamento: " + comboDepartamento.getSelectedItem() +
                "\nOpciones: " + opciones +
                "\nCanal de envío: " + canal);
    }

    private void limpiar() {
        txtRemitente.setText("");
        txtDestinatario.setText("");
        txtAsunto.setText("");
        comboDepartamento.setSelectedIndex(0);
        chkCopia.setSelected(false);
        chkUrgente.setSelected(false);
        chkConfidencial.setSelected(false);
        grupoCanal.clearSelection();
        areaMensaje.setText("");
    }

    private void enviar() {
        JOptionPane.showMessageDialog(this, "Comunicado enviado correctamente");
    }

    private void insertarPlantilla() {
        areaMensaje.setText("Estimado/a [Destinatario],\n\n" +
                "Le informamos que...\n\nAtentamente,\n[Remitente]");
    }

    public static void main(String[] args) {
        new EditorComunicados();
    }
}
