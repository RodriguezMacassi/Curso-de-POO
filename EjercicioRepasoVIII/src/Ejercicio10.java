/*Ejercicio 10
Desarrollar una aplicación de votación:
Botón “Sí”. 
Botón “No”. 
Botón “Voto en blanco”. 
El programa deberá:
Contabilizar votos. 
Mostrar el total acumulado. 
Indicar cuál opción va ganando. 
Impedir finalizar sin mostrar resultados. 
*/
import javax.swing.*;
import java.awt.event.*;

public class Ejercicio10 extends JFrame implements ActionListener {

    private JButton si, no, blanco, finalizar;
    private int votosSi = 0, votosNo = 0, votosBlanco = 0;

    public Ejercicio10() {

        setLayout(null);

        si = new JButton("Sí");
        si.setBounds(30, 40, 100, 30);
        add(si);
        si.addActionListener(this);

        no = new JButton("No");
        no.setBounds(150, 40, 100, 30);
        add(no);
        no.addActionListener(this);

        blanco = new JButton("Blanco");
        blanco.setBounds(270, 40, 100, 30);
        add(blanco);
        blanco.addActionListener(this);

        finalizar = new JButton("Finalizar");
        finalizar.setBounds(150, 100, 120, 30);
        add(finalizar);
        finalizar.addActionListener(this);

        setTitle("Ejercicio 10 - Votación");
        setSize(420, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setResizable(false);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == si) votosSi++;
        if (e.getSource() == no) votosNo++;
        if (e.getSource() == blanco) votosBlanco++;

        if (e.getSource() == finalizar) {

            String ganador;

            if (votosSi > votosNo && votosSi > votosBlanco)
                ganador = "Gana: SÍ";
            else if (votosNo > votosSi && votosNo > votosBlanco)
                ganador = "Gana: NO";
            else if (votosBlanco > votosSi && votosBlanco > votosNo)
                ganador = "Gana: BLANCO";
            else
                ganador = "Empate";

            JOptionPane.showMessageDialog(this,
                    "Resultados:\nSí: " + votosSi +
                    "\nNo: " + votosNo +
                    "\nBlanco: " + votosBlanco +
                    "\n" + ganador);

            System.exit(0);
        }

        setTitle("Sí: " + votosSi + " | No: " + votosNo + " | Blanco: " + votosBlanco);
    }

    public static void main(String[] args) {
        new Ejercicio10().setVisible(true);
    }
}
