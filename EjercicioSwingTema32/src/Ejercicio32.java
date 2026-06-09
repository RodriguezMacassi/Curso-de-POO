/*
* 1.	Crear tres objetos de la clase JLabel, ubicarlos uno debajo de otro y mostrar nombres de colores. 
*/ 
 import javax.swing.*;

public class Ejercicio32 extends JFrame {

    public Ejercicio32() {
        setLayout(null);
        
        

        JLabel etiqueta1 = new JLabel("Rojo");
        JLabel etiqueta2 = new JLabel("Verde");
        JLabel etiqueta3 = new JLabel("Azul");

        etiqueta1.setBounds(50, 50, 100, 30);
        etiqueta2.setBounds(50, 90, 100, 30);
        etiqueta3.setBounds(50, 130, 100, 30);

        add(etiqueta1);
        add(etiqueta2);
        add(etiqueta3);

        setSize(300, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    public static void main(String[] args) {
        Ejercicio32 ventana = new Ejercicio32();
        ventana.setVisible(true);
    }
}

 
 

 