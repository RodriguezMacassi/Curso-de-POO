/*Ejercicio1
 * Objetivo del ejercicio
Crear una aplicación Swing que permita:
Registrar incidencias informáticas.
Incluir campos:
JTextField → nombre del usuario, equipo afectado, aula.
JComboBox → tipo de incidencia.
JTextArea → descripción del problema.
JLabel → etiquetas identificativas.
Botones → Registrar, Limpiar, Cerrar.

Al registrar, mostrar un resumen en el área de texto y actualizar el título del JFrame con el número de incidencia.*/
 package ejercicios;

import javax.swing.*;   // Importa todas las clases de Swing
import java.awt.*;      // Para los layouts y componentes gráficos
import java.awt.event.*; // Para los eventos de los botones

@SuppressWarnings({ "unused", "serial" })
public class GestionIncidencias extends JFrame {
    private JTextField txtUsuario, txtEquipo, txtAula;
    private JComboBox<String> cmbTipo;
    private JTextArea txtDescripcion, txtResumen;
    private JButton btnRegistrar, btnLimpiar, btnCerrar;
    private int contadorIncidencias = 0;

    public GestionIncidencias() {
        setTitle("Sistema de Gestión de Incidencias");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel superior con etiquetas y campos
        JPanel panelDatos = new JPanel(new GridLayout(5, 2, 5, 5));
        panelDatos.add(new JLabel("Nombre del usuario:"));
        txtUsuario = new JTextField();
        panelDatos.add(txtUsuario);

        panelDatos.add(new JLabel("Equipo afectado:"));
        txtEquipo = new JTextField();
        panelDatos.add(txtEquipo);

        panelDatos.add(new JLabel("Aula:"));
        txtAula = new JTextField();
        panelDatos.add(txtAula);

        panelDatos.add(new JLabel("Tipo de incidencia:"));
        cmbTipo = new JComboBox<>(new String[]{"Hardware", "Software", "Red", "Otros"});
        panelDatos.add(cmbTipo);

        panelDatos.add(new JLabel("Descripción del problema:"));
        txtDescripcion = new JTextArea(3, 20);
        panelDatos.add(new JScrollPane(txtDescripcion));

        add(panelDatos, BorderLayout.NORTH);

        // Área de resumen
        txtResumen = new JTextArea();
        txtResumen.setEditable(false);
        add(new JScrollPane(txtResumen), BorderLayout.CENTER);

        // Panel inferior con botones
        JPanel panelBotones = new JPanel();
        btnRegistrar = new JButton("Registrar");
        btnLimpiar = new JButton("Limpiar");
        btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCerrar);
        add(panelBotones, BorderLayout.SOUTH);

        // Acción del botón Registrar
        btnRegistrar.addActionListener(e -> registrarIncidencia());

        // Acción del botón Limpiar
        btnLimpiar.addActionListener(e -> limpiarCampos());

        // Acción del botón Cerrar
        btnCerrar.addActionListener(e -> dispose());
    }

    private void registrarIncidencia() {
        contadorIncidencias++;
        String resumen = "Incidencia #" + contadorIncidencias + "\n"
                + "Usuario: " + txtUsuario.getText() + "\n"
                + "Equipo: " + txtEquipo.getText() + "\n"
                + "Aula: " + txtAula.getText() + "\n"
                + "Tipo: " + cmbTipo.getSelectedItem() + "\n"
                + "Descripción: " + txtDescripcion.getText() + "\n"
                + "----------------------------------------\n";

        txtResumen.append(resumen);
        setTitle("Sistema de Gestión de Incidencias - Incidencia #" + contadorIncidencias);
    }

    private void limpiarCampos() {
        txtUsuario.setText("");
        txtEquipo.setText("");
        txtAula.setText("");
        txtDescripcion.setText("");
        cmbTipo.setSelectedIndex(0);
    }

    public static void main(String[] args) {
       
    	// Inicialización directa sin SwingUtilities
        new GestionIncidencias().setVisible(true);
    }
}

