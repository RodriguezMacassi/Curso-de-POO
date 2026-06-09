 /*Desarrollar un programa que utilice varias etiquetas JLabel para mostrar:
	 Nombre de una empresa. 
	 Dirección. 
	 Teléfono. 
	 Correo electrónico. 
	 La ventana no deberá permitir cambiar su tamaño.*/
import javax.swing.*;

public class Ejercicio8 extends JFrame {

    public Ejercicio8() {

        setLayout(null);

        JLabel empresa = new JLabel("Empresa: Soluciones Informáticas S.A.");
        empresa.setBounds(30, 30, 350, 30);
        add(empresa);

        JLabel direccion = new JLabel("Dirección: Calle Mayor 123, Madrid");
        direccion.setBounds(30, 70, 350, 30);
        add(direccion);

        JLabel telefono = new JLabel("Teléfono: 91 555 44 33");
        telefono.setBounds(30, 110, 350, 30);
        add(telefono);

        JLabel correo = new JLabel("Correo: contacto@solinfo.com");
        correo.setBounds(30, 150, 350, 30);
        add(correo);

        setTitle("Ejercicio 8 - Datos de Empresa");
        setSize(420, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false); // IMPORTANTE
    }

    public static void main(String[] args) {
        Ejercicio8 ventana = new Ejercicio8();
        ventana.setVisible(true);
    }
}

