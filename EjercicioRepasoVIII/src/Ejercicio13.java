/*
 Ejercicio 13
Diseñar una aplicación de autenticación:
Introducir usuario y contraseña mediante JTextField. 
Validar datos predefinidos. 
Mostrar mensajes de acceso correcto o incorrecto. 
Bloquear el acceso tras tres intentos fallidos. 

 */
 import javax.swing.*;
import java.awt.event.*;

public class Ejercicio13 extends JFrame implements ActionListener {

    private JTextField usuario;
    private JPasswordField clave;
    private JButton ingresar;
    private int intentos = 0;

    public Ejercicio13() {

        setLayout(null);

        JLabel l1 = new JLabel("Usuario:");
        l1.setBounds(30, 30, 100, 30);
        add(l1);

        usuario = new JTextField();
        usuario.setBounds(120, 30, 150, 30);
        add(usuario);

        JLabel l2 = new JLabel("Clave:");
        l2.setBounds(30, 80, 100, 30);
        add(l2);

        clave = new JPasswordField();
        clave.setBounds(120, 80, 150, 30);
        add(clave);

        ingresar = new JButton("Ingresar");
        ingresar.setBounds(120, 130, 150, 30);
        add(ingresar);
        ingresar.addActionListener(this);

        setTitle("Ejercicio 13 - Login");
        setSize(330, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    public void actionPerformed(ActionEvent e) {

        String u = usuario.getText();
        String c = new String(clave.getPassword());

        if (u.equals("admin") && c.equals("1234")) {
            setTitle("Acceso correcto");
        } else {
            intentos++;
            setTitle("Incorrecto (" + intentos + "/3)");

            if (intentos == 3) {
                JOptionPane.showMessageDialog(this, "Acceso bloqueado");
                System.exit(0);
            }
        }
    }

    public static void main(String[] args) {
        new Ejercicio13().setVisible(true);
    }
}

