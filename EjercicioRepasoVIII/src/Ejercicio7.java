 /*Ejercicio 7
Crear una aplicación que represente una factura visual:
Mostrar empresa, cliente, fecha y número de factura mediante etiquetas. 
Mostrar subtotal, IVA y total final. 
Alinear correctamente toda la información. 
Simular distintos tamaños de fuente mediante comentarios descriptivos. */
import javax.swing.*;

public class Ejercicio7 extends JFrame {

    public Ejercicio7() {

        setLayout(null);

        // ENCABEZADO
        JLabel empresa = new JLabel("EMPRESA: TecnoSoft S.A.");
        empresa.setBounds(30, 20, 300, 30);
        add(empresa);

        JLabel cliente = new JLabel("Cliente: Carlos Gómez");
        cliente.setBounds(30, 60, 300, 30);
        add(cliente);

        JLabel fecha = new JLabel("Fecha: 02/06/2026");
        fecha.setBounds(30, 100, 300, 30);
        add(fecha);

        JLabel numero = new JLabel("Factura Nº: 2026-145");
        numero.setBounds(30, 140, 300, 30);
        add(numero);

        // IMPORTES
        JLabel subtotal = new JLabel("Subtotal: 150 €");
        subtotal.setBounds(30, 200, 300, 30);
        add(subtotal);

        JLabel iva = new JLabel("IVA (21%): 31.50 €");
        iva.setBounds(30, 240, 300, 30);
        add(iva);

        JLabel total = new JLabel("TOTAL: 181.50 €");
        total.setBounds(30, 280, 300, 30);
        // Simular fuente grande:
        // total.setFont(new Font("Arial", Font.BOLD, 18));
        add(total);

        setTitle("Ejercicio 7 - Factura");
        setSize(350, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    public static void main(String[] args) {
        new Ejercicio7().setVisible(true);
    }
}

