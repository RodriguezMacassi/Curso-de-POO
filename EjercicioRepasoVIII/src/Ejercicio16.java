/+Ejercicio 16
Crear una aplicación bancaria que permita:
Introducir saldo inicial. 
Introducir cantidad a ingresar. 
Introducir cantidad a retirar. 
El programa deberá:
Validar que no se retire más dinero del disponible. 
Mostrar el saldo actualizado. 
Mostrar mensajes de error si se introducen caracteres no numéricos. 
//Registrar todas las operaciones realizadas en el título de la ventana. */
import javax.swing.*;
import java.awt.event.*;

public class Ejercicio16 extends JFrame implements ActionListener {

    private JTextField texto;
    private JButton convertir;
    private JLabel resultado;

    public Ejercicio16() {

        setLayout(null);

        texto = new JTextField();
        texto.setBounds(30, 30, 250, 30);
        add(texto);

        convertir = new JButton("Convertir a MAYÚSCULAS");
        convertir.setBounds(30, 80, 250, 30);
        add(convertir);
        convertir.addActionListener(this);

        resultado = new JLabel("Resultado:");
        resultado.setBounds(30, 130, 300, 30);
        add(resultado);

        setTitle("Ejercicio 16 - Mayúsculas");
        setSize(330, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    public void actionPerformed(ActionEvent e) {

        String t = texto.getText();

        if (t.isEmpty()) {
            resultado.setText("Resultado: (campo vacío)");
        } else {
            resultado.setText("Resultado: " + t.toUpperCase());
        }
    }

    public static void main(String[] args) {
        new Ejercicio16().setVisible(true);
    }
}
