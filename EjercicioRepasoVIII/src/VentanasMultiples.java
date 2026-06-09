/*Ejercicio 2
Crear un programa que permita abrir múltiples ventanas independientes desde la clase principal:
Ventana “Clientes”. 
Ventana “Pedidos”. 
Ventana “Facturación”. 
Ventana “Estadísticas”. 
Cada ventana deberá:
Tener tamaño distinto. 
Abrirse en posiciones distintas. 
Tener títulos personalizados. 
Configurar cierres independientes sin finalizar toda la aplicación salvo la ventana principal. */
import javax.swing.*;
import java.awt.event.*;

public class VentanasMultiples extends JFrame implements ActionListener {

    private JButton btnClientes, btnPedidos, btnFacturacion, btnEstadisticas;

    public VentanasMultiples() {

        setLayout(null);

        btnClientes = new JButton("Clientes");
        btnClientes.setBounds(30, 40, 150, 30);
        add(btnClientes);
        btnClientes.addActionListener(this);

        btnPedidos = new JButton("Pedidos");
        btnPedidos.setBounds(30, 80, 150, 30);
        add(btnPedidos);
        btnPedidos.addActionListener(this);

        btnFacturacion = new JButton("Facturación");
        btnFacturacion.setBounds(30, 120, 150, 30);
        add(btnFacturacion);
        btnFacturacion.addActionListener(this);

        btnEstadisticas = new JButton("Estadísticas");
        btnEstadisticas.setBounds(30, 160, 150, 30);
        add(btnEstadisticas);
        btnEstadisticas.addActionListener(this);

        setTitle("Ventana Principal");
        setSize(250, 260);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnClientes) {
            JFrame c = new JFrame("Clientes");
            c.setSize(400, 300);
            c.setLocation(100, 100);
            c.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            c.setVisible(true);
        }

        if (e.getSource() == btnPedidos) {
            JFrame p = new JFrame("Pedidos");
            p.setSize(500, 350);
            p.setLocation(200, 150);
            p.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            p.setVisible(true);
        }

        if (e.getSource() == btnFacturacion) {
            JFrame f = new JFrame("Facturación");
            f.setSize(600, 400);
            f.setLocation(300, 200);
            f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            f.setVisible(true);
        }

        if (e.getSource() == btnEstadisticas) {
            JFrame e2 = new JFrame("Estadísticas");
            e2.setSize(450, 320);
            e2.setLocation(400, 250);
            e2.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            e2.setVisible(true);
        }
    }

    public static void main(String[] args) {
        new VentanasMultiples().setVisible(true);
    }
}
