import javax.swing.*;
import java.awt.event.*;

public class FormularioLogin extends JFrame implements ActionListener {

    private JTextField campoUsuario;
    private JPasswordField campoClave;
    private JButton botonIngresar;

    public FormularioLogin() {

        setLayout(null);

        // ---------------------------------------
        // ETIQUETA Y CAMPO DE USUARIO
        // ---------------------------------------
        JLabel labelUsuario = new JLabel("Usuario:");
        labelUsuario.setBounds(30, 30, 100, 30);
        add(labelUsuario);

        campoUsuario = new JTextField();
        campoUsuario.setBounds(120, 30, 150, 30);
        add(campoUsuario);

        // ---------------------------------------
        // ETIQUETA Y CAMPO DE CLAVE
        // ---------------------------------------
        JLabel labelClave = new JLabel("Clave:");
        labelClave.setBounds(30, 80, 100, 30);
        add(labelClave);

        campoClave = new JPasswordField();
        campoClave.setBounds(120, 80, 150, 30);
        add(campoClave);

        // ---------------------------------------
        // BOTÓN PARA VALIDAR
        // ---------------------------------------
        botonIngresar = new JButton("Ingresar");
        botonIngresar.setBounds(120, 130, 150, 30);
        add(botonIngresar);
        botonIngresar.addActionListener(this);

        // ---------------------------------------
        // CONFIGURACIÓN DE LA VENTANA
        // ---------------------------------------
        setTitle("Login - Tema 34");
        setSize(330, 230);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    // ---------------------------------------
    // EVENTO DEL BOTÓN
    // ---------------------------------------
    public void actionPerformed(ActionEvent e) {

        // Obtener texto del usuario
        String usuario = campoUsuario.getText();

        // Obtener texto de la clave (JPasswordField devuelve un array de chars)
        String clave = new String(campoClave.getPassword());

        // Validación
        if (usuario.equals("juan") && clave.equals("abc123")) {
            setTitle("Correcto");
        } else {
            setTitle("Incorrecto");
        }
    }

    // ---------------------------------------
    // MÉTODO MAIN
    // ---------------------------------------
    public static void main(String[] args) {
        FormularioLogin ventana = new FormularioLogin();
        ventana.setVisible(true);
    }
}
