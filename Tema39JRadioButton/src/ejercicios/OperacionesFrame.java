/*
 * 1. Permitir el ingreso de dos números en controles de tipo JTextField y mediante dos controles de tipo JRadioButton permitir seleccionar si queremos sumarlos o restarlos.
 *  Al presionar un botón mostrar en el título del JFrame el resultado de la operación.
 * */
package ejercicios;
import javax.swing.*;
import java.awt.event.*;

public class OperacionesFrame extends JFrame {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTextField txtNum1;
    private JTextField txtNum2;
    private JRadioButton rbtnSuma;
    private JRadioButton rbtnResta;
    private JButton btnCalcular;
    private ButtonGroup grupoOperaciones;

    public OperacionesFrame() {
        setTitle("Operaciones con RadioButton");
        setLayout(null);

        JLabel lbl1 = new JLabel("Número 1:");
        lbl1.setBounds(20, 20, 80, 30);
        add(lbl1);

        txtNum1 = new JTextField();
        txtNum1.setBounds(100, 20, 100, 30);
        add(txtNum1);

        JLabel lbl2 = new JLabel("Número 2:");
        lbl2.setBounds(20, 60, 80, 30);
        add(lbl2);

        txtNum2 = new JTextField();
        txtNum2.setBounds(100, 60, 100, 30);
        add(txtNum2);

        // RadioButtons
        rbtnSuma = new JRadioButton("Sumar");
        rbtnSuma.setBounds(20, 100, 100, 30);
        add(rbtnSuma);

        rbtnResta = new JRadioButton("Restar");
        rbtnResta.setBounds(120, 100, 100, 30);
        add(rbtnResta);

        // Agrupar los RadioButtons
        grupoOperaciones = new ButtonGroup();
        grupoOperaciones.add(rbtnSuma);
        grupoOperaciones.add(rbtnResta);

        // Botón para calcular
        btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(20, 140, 180, 30);
        add(btnCalcular);

        // Acción del botón
        btnCalcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int num1 = Integer.parseInt(txtNum1.getText());
                    int num2 = Integer.parseInt(txtNum2.getText());
                    int resultado = 0;

                    if (rbtnSuma.isSelected()) {
                        resultado = num1 + num2;
                        setTitle("Resultado: " + resultado);
                    } else if (rbtnResta.isSelected()) {
                        resultado = num1 - num2;
                        setTitle("Resultado: " + resultado);
                    } else {
                        JOptionPane.showMessageDialog(null, "Seleccione una operación");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Ingrese números válidos");
                }
            }
        });

        setSize(260, 230);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new OperacionesFrame();
    }
}



/*Explicación paso a paso
Se crean dos JTextField para ingresar los números.

Dos JRadioButton permiten elegir entre Sumar o Restar.

Se agrupan con ButtonGroup para que solo uno pueda estar seleccionado.

Al presionar el botón Calcular, se lee la selección y se muestra el resultado en el título del JFrame.

Si no se selecciona ninguna operación o se ingresan valores no numéricos, se muestra un mensaje de error.*/