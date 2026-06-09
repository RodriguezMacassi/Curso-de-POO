/*Ejercicio 3
Crear dos objetos JFrame diferentes:
Uno llamado “Clientes”. 
Otro llamado “Facturación”. 
Cada ventana deberá abrirse en distinta posición y con tamaños diferentes.
 * 
 * */
import javax.swing.*;

public class Ejercicio3 {

    public static void main(String[] args) {

        JFrame clientes = new JFrame("Clientes");
        clientes.setSize(400, 300);
        clientes.setLocation(100, 100);
        clientes.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        clientes.setVisible(true);

        JFrame facturacion = new JFrame("Facturación");
        facturacion.setSize(500, 350);
        facturacion.setLocation(600, 150);
        facturacion.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        facturacion.setVisible(true);
    }
}