
/*Se abre la ventana de carga 
Se actualiza la barra 
Se cierra 
Se abre la ventana principal*/
 public class Ejercicio6 {

    public static void main(String[] args) {

        VentanaCarga carga = new VentanaCarga();
        carga.setVisible(true);

        // Simulación profesional de carga
        for (int i = 0; i <= 100; i++) {

            try {
                Thread.sleep(40); // velocidad de animación
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // Mensajes dinámicos según el porcentaje
            if (i < 30) {
                carga.actualizar(i, "Cargando módulos...");
            } else if (i < 60) {
                carga.actualizar(i, "Iniciando base de datos...");
            } else if (i < 90) {
                carga.actualizar(i, "Preparando interfaz...");
            } else {
                carga.actualizar(i, "Finalizando...");
            }
        }

        // Cerrar ventana de carga
        carga.dispose();

        // Abrir ventana principal
        VentanaPrincipal principal = new VentanaPrincipal();
        principal.setVisible(true);
    }
}

 

  
/*public class Ejercicio6 {

    public static void main(String[] args) {

        // 1. Crear y mostrar la ventana de carga
        VentanaCarga carga = new VentanaCarga();
        carga.setVisible(true);

        // 2. Simular tiempo de carga (por ejemplo, 3 segundos)
        try {
            Thread.sleep(3000); // 3000 milisegundos = 3 segundos
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 3. Cerrar la ventana de carga
        carga.dispose();

        // 4. Crear y mostrar la ventana principal
        VentanaPrincipal principal = new VentanaPrincipal();
        principal.setVisible(true);
    }
}
/*la “controladora”)
“Parece que hay una ventana principal que ejecuta a las otras dos”.
En realidad, la que manda es la clase con main, que será Ejercicio6.
explicarlo así:
He separado la aplicación en tres clases: 
Una para la ventana de carga. 
Una para la ventana principal. 
Una para el punto de entrada (main) y el control del flujo. 
Uso Thread.sleep para simular tiempo de carga. 
Uso dispose() para liberar la ventana de carga. 
*/