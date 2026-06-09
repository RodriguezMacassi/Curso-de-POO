/*
 * 1.	Mediante dos controles de tipo JTextField permitir el ingreso de dos números. Crear un menú que contenga una opción que redimensione el JFrame con los valores ingresados por teclado.
 *  Finalmente disponer otra opción que finalice el programa (Finalizamos un programa Java llamando al método exit de la clase System: System.exit(0))                               
 * */
 import javax.swing.*;
import java.awt.event.*;

public class RedimensionarFrame extends JFrame {

    private JTextField txtAncho;
    private JTextField txtAlto;
    private JMenuItem itemRedimensionar;
    private JMenuItem itemSalir;

    public RedimensionarFrame() {
        setTitle("Redimensionar JFrame");
        setLayout(null);

        JLabel lbl1 = new JLabel("Ancho:");
        lbl1.setBounds(20, 20, 80, 30);
        add(lbl1);

        txtAncho = new JTextField();
        txtAncho.setBounds(100, 20, 100, 30);
        add(txtAncho);

        JLabel lbl2 = new JLabel("Alto:");
        lbl2.setBounds(20, 60, 80, 30);
        add(lbl2);

        txtAlto = new JTextField();
        txtAlto.setBounds(100, 60, 100, 30);
        add(txtAlto);

        // Menú
        JMenuBar barra = new JMenuBar();
        JMenu menu = new JMenu("Opciones");

        itemRedimensionar = new JMenuItem("Redimensionar");
        itemSalir = new JMenuItem("Salir");

        menu.add(itemRedimensionar);
        menu.add(itemSalir);
        barra.add(menu);
        setJMenuBar(barra);

        // Acción para redimensionar
        itemRedimensionar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int ancho = Integer.parseInt(txtAncho.getText());
                    int alto = Integer.parseInt(txtAlto.getText());
                    setSize(ancho, alto);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Ingrese números válidos");
                }
            }
        });

        // Acción para salir del programa
        itemSalir.addActionListener(e -> System.exit(0));

        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new RedimensionarFrame();
    }
}

