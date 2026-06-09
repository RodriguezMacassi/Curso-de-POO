/*
 * 1. Disponer tres objetos de la clase JCheckBox con nombres de navegadores web. 
 * Cuando se presione un botón mostrar en el título del JFrame los programas seleccionados.
 * */package ejercicios;
 import javax.swing.*;
 import java.awt.event.*;

 @SuppressWarnings("serial")
public class NavegadoresFrame extends JFrame {

     private JCheckBox chkChrome;
     private JCheckBox chkFirefox;
     private JCheckBox chkEdge;
     private JButton btnMostrar;

     public NavegadoresFrame() {
         setTitle("Selecciona navegadores");
         setLayout(null);

         // Crear los JCheckBox
         chkChrome = new JCheckBox("Google Chrome");
         chkChrome.setBounds(30, 30, 150, 30);
         add(chkChrome);

         chkFirefox = new JCheckBox("Mozilla Firefox");
         chkFirefox.setBounds(30, 70, 150, 30);
         add(chkFirefox);

         chkEdge = new JCheckBox("Microsoft Edge");
         chkEdge.setBounds(30, 110, 150, 30);
         add(chkEdge);

         // Botón para mostrar selección
         btnMostrar = new JButton("Mostrar seleccionados");
         btnMostrar.setBounds(30, 160, 200, 30);
         add(btnMostrar);

         // Acción del botón
         btnMostrar.addActionListener(new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {
                 String seleccion = "";
                 if (chkChrome.isSelected()) seleccion += "Chrome ";
                 if (chkFirefox.isSelected()) seleccion += "Firefox ";
                 if (chkEdge.isSelected()) seleccion += "Edge ";

                 if (seleccion.isEmpty()) {
                     setTitle("Ningún navegador seleccionado");
                 } else {
                     setTitle("Seleccionados: " + seleccion);
                 }
             }
         });

         setSize(300, 250);
         setDefaultCloseOperation(EXIT_ON_CLOSE);
         setVisible(true);
     }

     public static void main(String[] args) {
         new NavegadoresFrame();
     }
 }

