import javax.swing.*;

@SuppressWarnings("serial")
public class Formulario extends JFrame {

    public Formulario() {
        setLayout(null);   // Usamos coordenadas manuales

        // Crear el botón
        JButton boton1 = new JButton("Aceptar");

        // Posición y tamaño del botón
        boton1.setBounds(50, 50, 100, 30);

        // Añadir el botón a la ventana
        add(boton1);
    }

    public static void main(String[] args) {
        Formulario ventana = new Formulario();

        ventana.setBounds(10, 20, 400, 300);  // Tamaño de la ventana
        ventana.setVisible(true);             // Mostrar la ventana
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Cerrar al salir
    }
}
