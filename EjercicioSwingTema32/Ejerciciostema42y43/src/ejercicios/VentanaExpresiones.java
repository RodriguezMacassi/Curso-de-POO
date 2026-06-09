package ejercicios;

import javax.swing.*;
import java.awt.*;

@SuppressWarnings("serial")
public class VentanaExpresiones extends JFrame {

    public VentanaExpresiones() {
        setTitle("Verificador de Expresiones");
        setSize(400, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JTextField campo = new JTextField(25);
        JButton btn = new JButton("Verificar");
        JLabel resultado = new JLabel(" ");
   /*el botón que colorea el resultado según el estado:

✔️ Verde si es correcta
❌ Rojo si hay error*/    
       
        
        btn.addActionListener(e -> {
            String exp = campo.getText();
            String res = ValidadorExpresiones.validar(exp);

            if (res.startsWith("Correcta")) {
                resultado.setForeground(Color.GREEN);
            } else {
                resultado.setForeground(Color.RED);
            }

            resultado.setText(res);
        }); 


       /* btn.addActionListener(e -> {
            String exp = campo.getText();
            resultado.setText(ValidadorExpresiones.validar(exp));
        });
*/
        add(new JLabel("Expresión:"));
        add(campo);
        add(btn);
        add(resultado);

        setVisible(true);
    }

    public static void main(String[] args) {
        new VentanaExpresiones();
    }
}


 