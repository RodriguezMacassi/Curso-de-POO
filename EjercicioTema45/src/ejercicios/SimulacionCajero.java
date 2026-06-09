package ejercicios;

public class SimulacionCajero {
    public static void main(String[] args) {
        Cola cola = new Cola();
        int estado = 0; // 0 libre, 1 ocupado
        int llegada = 2 + (int)(Math.random() * 2); // próximo cliente (2 o 3 min)
        int salida = -1; // tiempo de salida del cliente actual
        int cantAtendidos = 0;

        for (int minuto = 0; minuto < 600; minuto++) {
            // Llega un cliente
            if (minuto == llegada) {
                cola.insertar(minuto);
                llegada = minuto + 2 + (int)(Math.random() * 2);
            }

            // Si el cajero está libre y hay clientes
            if (estado == 0 && !cola.vacia()) {
                cola.extraer();
                estado = 1;
                salida = minuto + 2 + (int)(Math.random() * 3); // atención 2–4 min
                cantAtendidos++;
            }

            // Si el cliente termina su atención
            if (minuto == salida) {
                estado = 0;
            }
        }

        System.out.println("Clientes atendidos: " + cantAtendidos);
        System.out.println("Clientes en cola: " + cola.cantidad());
        if (!cola.vacia()) {
            System.out.println("Hora de llegada del primer cliente no atendido: " + cola.extraer() + " minutos");
        }
    }
}
