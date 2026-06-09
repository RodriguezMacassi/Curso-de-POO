/*
 * Ejercicio 4
Diseñar una aplicación que simule una “Consola de administración”:
Abrir una ventana inicial de autenticación. 
Si el usuario accede correctamente (simulado), cerrar la ventana inicial y abrir una segunda ventana principal. 
Configurar tamaños mínimos y máximos. 
Centrar automáticamente la ventana principal. 
Cambiar el título incluyendo fecha y hora simuladas. 
 * */ 
import javax.swing.*;
import java.awt.event.*;

public class ConsolaAdminLogin extends JFrame implements ActionListener {

    private JButton btnAcceder;

    public ConsolaAdminLogin() {

        setLayout(null);

        JLabel l = new JLabel("Simular autenticación");
        l.setBounds(40, 20, 200, 30);
        add(l);

        btnAcceder = new JButton("Acceder");
        btnAcceder.setBounds(60, 70, 120, 30);
        add(btnAcceder);
        btnAcceder.addActionListener(this);

        setTitle("Login Administración");
        setSize(250, 160);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnAcceder) {
            // Cerrar login
            dispose();

            // Abrir ventana principal
            ConsolaAdminPrincipal principal = new ConsolaAdminPrincipal();
            principal.setVisible(true);
        }
    }

    public static void main(String[] args) {
        new ConsolaAdminLogin().setVisible(true);
    }
}

class ConsolaAdminPrincipal extends JFrame {

    public ConsolaAdminPrincipal() {

        setLayout(null);

        // Tamaño base
        setSize(800, 500);

        // Tamaños mínimo y máximo
        setMinimumSize(new java.awt.Dimension(600, 400));
        setMaximumSize(new java.awt.Dimension(1200, 800));

        // Centrar
        setLocationRelativeTo(null);

        // Fecha/hora simuladas
        String fechaHora = "2026-06-02 10:00";
        setTitle("Consola de Administración - " + fechaHora);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
