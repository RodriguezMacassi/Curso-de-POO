package Ejercicio2_3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

@SuppressWarnings("serial")
public class Principal extends JFrame implements ActionListener {
    ListaSimple lista;
    JButton bInsertar, bMostrar, bContar;
    JTextField txtValor;
    JLabel lblResultado;

    public Principal() {
        setLayout(null);
        setTitle("Lista Enlazada Gráfica - Ejercicio2_3");
        getContentPane().setBackground(new Color(230, 230, 250)); // lavanda

        lista = new ListaSimple();
        lista.setBounds(20, 100, 700, 200);
        add(lista);

        txtValor = new JTextField();
        txtValor.setBounds(20, 30, 80, 25);
        add(txtValor);

        bInsertar = new JButton("Insertar al inicio");
        bInsertar.setBounds(120, 30, 150, 25);
        add(bInsertar);
        bInsertar.addActionListener(this);

        bMostrar = new JButton("Mostrar lista");
        bMostrar.setBounds(290, 30, 150, 25);
        add(bMostrar);
        bMostrar.addActionListener(this);

        bContar = new JButton("Contar nodos");
        bContar.setBounds(460, 30, 150, 25);
        add(bContar);
        bContar.addActionListener(this);

        lblResultado = new JLabel("Resultado:", SwingConstants.CENTER);
        lblResultado.setBounds(20, 320, 700, 30);
        lblResultado.setFont(new Font("Arial", Font.BOLD, 14));
        add(lblResultado);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == bInsertar) {
            try {
                int valor = Integer.parseInt(txtValor.getText());
                lista.insertarInicio(valor);
                txtValor.setText("");
            } catch (NumberFormatException ex) {
                lblResultado.setText("⚠️ Ingresa un número válido.");
            }
        }

        if (e.getSource() == bMostrar)
            lblResultado.setText(lista.mostrarNormal());

        if (e.getSource() == bContar)
            lblResultado.setText("📊 La lista contiene " + lista.contarNodos() + " nodos.");
    }

    public static void main(String[] args) {
        Principal ventana = new Principal();
        ventana.setBounds(0, 0, 760, 400);
        ventana.setVisible(true);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}

/*Salida esperada
Al insertar números, se dibujan los nodos conectados por flechas.

Al pulsar “Mostrar lista”, se muestra el orden normal.

Al pulsar “Contar nodos”, se calcula recursivamente y se muestra el total.

Ejemplo:

Código
Lista: 12 → 7 → 4 → 9 → 18
Resultado: La lista contiene 5 nodos.*/