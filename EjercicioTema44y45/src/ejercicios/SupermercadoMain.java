package ejercicios;

import java.util.Random;

public class SupermercadoMain {
    public static void main(String[] args) {
        ColaClientes caja1 = new ColaClientes();
        ColaClientes caja2 = new ColaClientes();
        ColaClientes caja3 = new ColaClientes();

        int atendidos1 = 0, atendidos2 = 0, atendidos3 = 0;
        int seMarchan = 0;
        int tiempoTotalEnCola = 0;
        int clientesTotalesEnCola = 0;

        Random r = new Random();

        int tiempoSimulacion = 8 * 60;
        int tiempoProxLlegada = 0;
        int servicio1 = 0, servicio2 = 0, servicio3 = 0;

        for (int minuto = 0; minuto < tiempoSimulacion; minuto++) {

            if (minuto >= tiempoProxLlegada) {
                int prox = 2 + r.nextInt(2);
                tiempoProxLlegada = minuto + prox;

                int t1 = caja1.tamaño();
                int t2 = caja2.tamaño();
                int t3 = caja3.tamaño();

                int min = Math.min(t1, Math.min(t2, t3));

                if (min >= 6) {
                    seMarchan++;
                } else {
                    int tiempoServicio = 7 + r.nextInt(5);
                    if (t1 == min) caja1.encolar(tiempoServicio);
                    else if (t2 == min) caja2.encolar(tiempoServicio);
                    else caja3.encolar(tiempoServicio);

                    clientesTotalesEnCola++;
                    tiempoTotalEnCola += min;
                }
            }

            if (servicio1 <= 0 && !caja1.vacia()) {
                servicio1 = caja1.desencolar();
                atendidos1++;
            }
            if (servicio1 > 0) servicio1--;

            if (servicio2 <= 0 && !caja2.vacia()) {
                servicio2 = caja2.desencolar();
                atendidos2++;
            }
            if (servicio2 > 0) servicio2--;

            if (servicio3 <= 0 && !caja3.vacia()) {
                servicio3 = caja3.desencolar();
                atendidos3++;
            }
            if (servicio3 > 0) servicio3--;
        }

        System.out.println("Clientes atendidos caja 1: " + atendidos1);
        System.out.println("Clientes atendidos caja 2: " + atendidos2);
        System.out.println("Clientes atendidos caja 3: " + atendidos3);
        System.out.println("Clientes que se marcharon: " + seMarchan);

        if (clientesTotalesEnCola > 0) {
            double promedio = (double) tiempoTotalEnCola / clientesTotalesEnCola;
            System.out.println("Tiempo promedio en cola: " + promedio + " minutos");
        } else {
            System.out.println("No hubo clientes en cola.");
        }
    }
}