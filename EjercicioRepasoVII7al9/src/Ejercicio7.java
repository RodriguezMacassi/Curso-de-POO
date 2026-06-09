/*Ejercicio 7
Crear una ventana que muestre:
Un título principal mediante JLabel. 
Un subtítulo. 
El nombre del alumno y el curso. 
Cada etiqueta deberá colocarse en posiciones distintas dentro del formulario.*/
import javax.swing.*;

public class Ejercicio7 extends JFrame {

    public Ejercicio7() {

        setLayout(null);

        JLabel titulo = new JLabel("TEMA 32 - Swing / JLabel");
        titulo.setBounds(50, 20, 300, 30);
        add(titulo);

        JLabel subtitulo = new JLabel("Ejercicio 7: Información del Alumno");
        subtitulo.setBounds(50, 60, 300, 30);
        add(subtitulo);

        JLabel alumno = new JLabel("Alumno: Eduardo Rodriguez Macassi");
        alumno.setBounds(50, 120, 300, 30);
        add(alumno);

        JLabel curso = new JLabel("Curso: Programación Java");
        curso.setBounds(50, 160, 300, 30);
        add(curso);

        setTitle("Ejercicio 7");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    public static void main(String[] args) {
        Ejercicio7 ventana = new Ejercicio7();
        ventana.setVisible(true);
    }
}