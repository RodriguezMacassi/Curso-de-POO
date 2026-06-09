/*Ejercicio2
 * Objetivo del ejercicio
El programa debe permitir:

Introducir nombre, apellidos, DNI y edad con JTextField.

Seleccionar ciclo formativo y turno con JComboBox.

Escribir observaciones en un JTextArea.

Usar botones para validar, confirmar y borrar datos.

Si la edad es menor de 16 años, mostrar un aviso en una etiqueta.

Al confirmar, añadir un resumen final al área de texto.*/

 package ejercicios;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

@SuppressWarnings({ "serial", "unused" })
public class FormularioMatricula extends JFrame {
    private JTextField txtNombre, txtApellidos, txtDNI, txtEdad;
    private JComboBox<String> cmbCiclo, cmbTurno;
    private JTextArea txtObservaciones, txtResumen;
    private JLabel lblAviso;
    private JButton btnValidar, btnConfirmar, btnBorrar;

    public FormularioMatricula() {
        setTitle("Formulario de Matrícula");
        setSize(550, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel superior con datos del alumno
        JPanel panelDatos = new JPanel(new GridLayout(6, 2, 5, 5));
        panelDatos.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelDatos.add(txtNombre);

        panelDatos.add(new JLabel("Apellidos:"));
        txtApellidos = new JTextField();
        panelDatos.add(txtApellidos);

        panelDatos.add(new JLabel("DNI:"));
        txtDNI = new JTextField();
        panelDatos.add(txtDNI);

        panelDatos.add(new JLabel("Edad:"));
        txtEdad = new JTextField();
        panelDatos.add(txtEdad);

        panelDatos.add(new JLabel("Ciclo formativo:"));
        cmbCiclo = new JComboBox<>(new String[]{"DAM", "DAW", "ASIR", "SMR"});
        panelDatos.add(cmbCiclo);

        panelDatos.add(new JLabel("Turno:"));
        cmbTurno = new JComboBox<>(new String[]{"Mañana", "Tarde"});
        panelDatos.add(cmbTurno);

        add(panelDatos, BorderLayout.NORTH);

        // Panel central con observaciones y aviso
        JPanel panelCentro = new JPanel(new BorderLayout());
        txtObservaciones = new JTextArea(4, 20);
        panelCentro.add(new JLabel("Observaciones:"), BorderLayout.NORTH);
        panelCentro.add(new JScrollPane(txtObservaciones), BorderLayout.CENTER);

        lblAviso = new JLabel(" ");
        lblAviso.setForeground(Color.RED);
        panelCentro.add(lblAviso, BorderLayout.SOUTH);

        add(panelCentro, BorderLayout.CENTER);

        // Panel inferior con botones y área de resumen
        JPanel panelInferior = new JPanel(new BorderLayout());
        JPanel panelBotones = new JPanel();

        btnValidar = new JButton("Validar");
        btnConfirmar = new JButton("Confirmar");
        btnBorrar = new JButton("Borrar");

        panelBotones.add(btnValidar);
        panelBotones.add(btnConfirmar);
        panelBotones.add(btnBorrar);
        panelInferior.add(panelBotones, BorderLayout.NORTH);

        txtResumen = new JTextArea();
        txtResumen.setEditable(false);
        panelInferior.add(new JScrollPane(txtResumen), BorderLayout.CENTER);

        add(panelInferior, BorderLayout.SOUTH);

        // Acciones de los botones
        btnValidar.addActionListener(e -> validarEdad());
        btnConfirmar.addActionListener(e -> confirmarMatricula());
        btnBorrar.addActionListener(e -> borrarCampos());
    }

    private void validarEdad() {
        try {
            int edad = Integer.parseInt(txtEdad.getText());
            if (edad < 16) {
                lblAviso.setText("⚠️ Aviso: la edad mínima para matricularse es 16 años.");
            } else {
                lblAviso.setText("Edad válida para la matrícula.");
            }
        } catch (NumberFormatException ex) {
            lblAviso.setText("⚠️ Introduzca una edad válida (número entero).");
        }
    }

    private void confirmarMatricula() {
        String resumen = "Alumno matriculado:\n"
                + "Nombre: " + txtNombre.getText() + "\n"
                + "Apellidos: " + txtApellidos.getText() + "\n"
                + "DNI: " + txtDNI.getText() + "\n"
                + "Edad: " + txtEdad.getText() + "\n"
                + "Ciclo: " + cmbCiclo.getSelectedItem() + "\n"
                + "Turno: " + cmbTurno.getSelectedItem() + "\n"
                + "Observaciones: " + txtObservaciones.getText() + "\n"
                + "----------------------------------------\n";

        txtResumen.append(resumen);
    }

    private void borrarCampos() {
        txtNombre.setText("");
        txtApellidos.setText("");
        txtDNI.setText("");
        txtEdad.setText("");
        txtObservaciones.setText("");
        cmbCiclo.setSelectedIndex(0);
        cmbTurno.setSelectedIndex(0);
        lblAviso.setText(" ");
    }

    public static void main(String[] args) {
        new FormularioMatricula().setVisible(true);
    }
}
