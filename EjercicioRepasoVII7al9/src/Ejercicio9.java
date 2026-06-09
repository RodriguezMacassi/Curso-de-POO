/*Confeccionar una interfaz que muestre mediante JLabel:
El nombre de tres asignaturas. 
La nota media de cada una. 
Un mensaje final indicando si el alumno está aprobado o suspenso. 
import javax.swing.*;

public class Ejercicio9 extends JFrame {
public Ejercicio9() {

        setLayout(null);

        JLabel asig1 = new JLabel("Matemáticas: 7.5");
        asig1.setBounds(30, 30, 200, 30);
        add(asig1);

        JLabel asig2 = new JLabel("Programación: 8.2");
        asig2.setBounds(30, 70, 200, 30);
        add(asig2);

        JLabel asig3 = new JLabel("Bases de Datos: 6.8");
        asig3.setBounds(30, 110, 200, 30);
        add(asig3);

        // Cálculo de aprobado/suspenso
        double media = (7.5 + 8.2 + 6.8) / 3;
        String estado = (media >= 5) ? "APROBADO" : "SUSPENSO";

        JLabel resultado = new JLabel("Resultado final: " + estado);
        resultado.setBounds(30, 160, 250, 30);
        add(resultado);

        setTitle("Ejercicio 9 - Notas del Alumno");
        setSize(350, 260);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    public static void main(String[] args) {
        Ejercicio9 ventana = new Ejercicio9();
        ventana.setVisible(true);
    }
}
*/

 import javax.swing.*;
import java.util.Scanner;

public class Ejercicio9 extends JFrame {

    public Ejercicio9(double notaMat, double notaProg, double notaBD) {

        setLayout(null);

        JLabel asig1 = new JLabel("Matemáticas: " + notaMat);
        asig1.setBounds(30, 30, 200, 30);
        add(asig1);

        JLabel asig2 = new JLabel("Programación: " + notaProg);
        asig2.setBounds(30, 70, 200, 30);
        add(asig2);

        JLabel asig3 = new JLabel("Bases de Datos: " + notaBD);
        asig3.setBounds(30, 110, 200, 30);
        add(asig3);

        // Cálculo de la media
        double media = (notaMat + notaProg + notaBD) / 3;

        JLabel mediaLabel = new JLabel("Media final: " + String.format("%.2f", media));
        mediaLabel.setBounds(30, 150, 200, 30);
        add(mediaLabel);

        // Aprobado / Desaprobado
        String estado = (media >= 5) ? "APROBADO" : "DESAPROBADO";

        JLabel resultado = new JLabel("Resultado final: " + estado);
        resultado.setBounds(30, 190, 250, 30);
        add(resultado);

        setTitle("Ejercicio 9 - Notas del Alumno");
        setSize(350, 280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce nota de Matemáticas: ");
        double notaMat = sc.nextDouble();

        System.out.print("Introduce nota de Programación: ");
        double notaProg = sc.nextDouble();

        System.out.print("Introduce nota de Bases de Datos: ");
        double notaBD = sc.nextDouble();

        Ejercicio9 ventana = new Ejercicio9(notaMat, notaProg, notaBD);
        ventana.setVisible(true);
        
        sc.close();
    }
}

