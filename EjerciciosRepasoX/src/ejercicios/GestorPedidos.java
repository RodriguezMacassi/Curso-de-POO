/*
 * 1.	Gestor avanzado de pedidos informáticos
Crear una aplicación Swing para registrar pedidos de material informático. 
Debe incluir JTextField para cliente, código de pedido y cantidad; JComboBox para seleccionar producto; 
JCheckBox para añadir extras como instalación, garantía ampliada y envío urgente; 
JRadioButton para elegir forma de pago; JTextArea para mostrar el resumen; 
JButton para calcular, confirmar y limpiar; y un menú con opciones para cambiar el tamaño de la ventana, 
borrar el pedido o salir.
*/

package ejercicios;
import javax.swing.*;
import java.awt.event.*;
import javax.swing.*;
import java.awt.event.*;
 

@SuppressWarnings({ "serial", "unused" })
public class GestorPedidos extends JFrame {

    // Campos de texto
    private JTextField txtCliente, txtCodigo, txtCantidad;
    // ComboBox para producto
    private JComboBox<String> comboProducto;
    // CheckBox para extras
    private JCheckBox chkInstalacion, chkGarantia, chkEnvio;
    // RadioButton para forma de pago
    private JRadioButton rbtnEfectivo, rbtnTarjeta;
    private ButtonGroup grupoPago;
    // Área de texto para resumen
    private JTextArea areaResumen;
    // Botones
    private JButton btnCalcular, btnConfirmar, btnLimpiar;
    // Menú
    private JMenuItem itemRedimensionar, itemBorrar, itemSalir;

    public GestorPedidos() {
        setTitle("Gestor avanzado de pedidos informáticos");
        setLayout(null);

        // --- JTextField ---
        JLabel lblCliente = new JLabel("Cliente:");
        lblCliente.setBounds(20, 20, 80, 25);
        add(lblCliente);
        txtCliente = new JTextField();
        txtCliente.setBounds(100, 20, 150, 25);
        add(txtCliente);

        JLabel lblCodigo = new JLabel("Código:");
        lblCodigo.setBounds(20, 55, 80, 25);
        add(lblCodigo);
        txtCodigo = new JTextField();
        txtCodigo.setBounds(100, 55, 150, 25);
        add(txtCodigo);

        JLabel lblCantidad = new JLabel("Cantidad:");
        lblCantidad.setBounds(20, 90, 80, 25);
        add(lblCantidad);
        txtCantidad = new JTextField();
        txtCantidad.setBounds(100, 90, 150, 25);
        add(txtCantidad);

        // --- JComboBox ---
        JLabel lblProducto = new JLabel("Producto:");
        lblProducto.setBounds(20, 125, 80, 25);
        add(lblProducto);
        comboProducto = new JComboBox<>(new String[]{"Monitor", "Teclado", "Ratón", "CPU", "Impresora"});
        comboProducto.setBounds(100, 125, 150, 25);
        add(comboProducto);

        // --- JCheckBox ---
        chkInstalacion = new JCheckBox("Instalación");
        chkInstalacion.setBounds(20, 160, 120, 25);
        add(chkInstalacion);
        chkGarantia = new JCheckBox("Garantía ampliada");
        chkGarantia.setBounds(140, 160, 150, 25);
        add(chkGarantia);
        chkEnvio = new JCheckBox("Envío urgente");
        chkEnvio.setBounds(300, 160, 120, 25);
        add(chkEnvio);

        // --- JRadioButton ---
        JLabel lblPago = new JLabel("Forma de pago:");
        lblPago.setBounds(20, 195, 120, 25);
        add(lblPago);
        rbtnEfectivo = new JRadioButton("Efectivo");
        rbtnEfectivo.setBounds(140, 195, 100, 25);
        rbtnTarjeta = new JRadioButton("Tarjeta");
        rbtnTarjeta.setBounds(240, 195, 100, 25);
        add(rbtnEfectivo);
        add(rbtnTarjeta);
        grupoPago = new ButtonGroup();
        grupoPago.add(rbtnEfectivo);
        grupoPago.add(rbtnTarjeta);

        // --- JTextArea ---
        areaResumen = new JTextArea();
        JScrollPane scroll = new JScrollPane(areaResumen);
        scroll.setBounds(20, 230, 400, 100);
        add(scroll);

        // --- Botones ---
        btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(20, 340, 120, 30);
        add(btnCalcular);
        btnConfirmar = new JButton("Confirmar");
        btnConfirmar.setBounds(150, 340, 120, 30);
        add(btnConfirmar);
        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(280, 340, 120, 30);
        add(btnLimpiar);

        // --- Menú ---
        JMenuBar barra = new JMenuBar();
        JMenu menu = new JMenu("Opciones");
        itemRedimensionar = new JMenuItem("Cambiar tamaño");
        itemBorrar = new JMenuItem("Borrar pedido");
        itemSalir = new JMenuItem("Salir");
        menu.add(itemRedimensionar);
        menu.add(itemBorrar);
        menu.add(itemSalir);
        barra.add(menu);
        setJMenuBar(barra);

        // --- Acciones ---
        btnCalcular.addActionListener(e -> calcular());
        btnConfirmar.addActionListener(e -> confirmar());
        btnLimpiar.addActionListener(e -> limpiar());
        itemRedimensionar.addActionListener(e -> setSize(600, 500));
        itemBorrar.addActionListener(e -> limpiar());
        itemSalir.addActionListener(e -> System.exit(0));

        setSize(480, 430);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void calcular() {
        try {
            String cliente = txtCliente.getText();
            String codigo = txtCodigo.getText();
            int cantidad = Integer.parseInt(txtCantidad.getText());
            String producto = (String) comboProducto.getSelectedItem();

            String extras = "";
            if (chkInstalacion.isSelected()) extras += "Instalación ";
            if (chkGarantia.isSelected()) extras += "Garantía ";
            if (chkEnvio.isSelected()) extras += "Envío ";

            String pago = rbtnEfectivo.isSelected() ? "Efectivo" :
                          rbtnTarjeta.isSelected() ? "Tarjeta" : "No seleccionado";

            areaResumen.setText("Cliente: " + cliente +
                    "\nCódigo: " + codigo +
                    "\nProducto: " + producto +
                    "\nCantidad: " + cantidad +
                    "\nExtras: " + extras +
                    "\nForma de pago: " + pago);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese una cantidad válida");
        }
    }

    private void confirmar() {
        JOptionPane.showMessageDialog(this, "Pedido confirmado correctamente");
    }

    private void limpiar() {
        txtCliente.setText("");
        txtCodigo.setText("");
        txtCantidad.setText("");
        comboProducto.setSelectedIndex(0);
        chkInstalacion.setSelected(false);
        chkGarantia.setSelected(false);
        chkEnvio.setSelected(false);
        grupoPago.clearSelection();
        areaResumen.setText("");
    }

    public static void main(String[] args) {
        new GestorPedidos();
    }
}

