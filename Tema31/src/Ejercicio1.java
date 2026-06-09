
 import javax.swing.*;

	public static void main(String[] args) {
		// TODO Auto-generated method stub

public class Formulario extends JFrame {

    public Formulario() {
        setLayout(null);

        JButton boton1 = new JButton("Aceptar");
        boton1.setBounds(50, 50, 100, 30);
        add(boton1);
    }

    public static void main(String[] args) {
        Formulario ventana = new Formulario();
        ventana.setBounds(10, 20, 400, 300);
        ventana.setVisible(true);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
 
