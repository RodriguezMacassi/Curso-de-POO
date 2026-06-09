 import javax.swing.*;

public class VentanaPrincipal extends JFrame {

    public VentanaPrincipal() {
        setTitle("Sistema Empresarial");
        setSize(700, 500);
        setLocationRelativeTo(null);

        // ESTA ventana sí debe cerrar la aplicación
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(null);
    }
}
/*import javax.swing.*;

public class VentanaPrincipal extends JFrame {

    public VentanaPrincipal() {
        setTitle("Sistema Empresarial");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
    }
}
/*
 Qué hace esta clase:
También hereda de JFrame. 
Configura tamaño, centrado y cierre de la aplicación. 
Aquí luego podrás añadir menús, botones, formularios, etc. 

 */