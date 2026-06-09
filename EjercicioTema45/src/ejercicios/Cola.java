/*45 - Estructuras dinámicas: Listas tipo Cola - Problemas de aplicación
 * Planteamiento del problema:

Este práctico tiene por objetivo mostrar la importancia de las colas en las Ciencias de la Computación y más precisamente en las simulaciones.
 Las simulaciones permiten analizar situaciones de la realidad sin la necesidad de ejecutarlas realmente. 
Tiene el beneficio que su costo es muy inferior a hacer pruebas en la realidad.

Desarrollar un programa para la simulación de un cajero automático. Se cuenta con la siguiente información: - 
Llegan clientes a la puerta del cajero cada 2 ó 3 minutos. 
- Cada cliente tarda entre 2 y 4 minutos para ser atendido.

Obtener la siguiente información: 
1 - Cantidad de clientes que se atienden en 10 horas. 
2 - Cantidad de clientes que hay en cola después de 10 horas. 
3 - Hora de llegada del primer cliente que no es atendido luego de 10 horas (es decir la persona que está primera en la cola cuando se cumplen 10 horas)*/
package ejercicios;
public class Cola {
    class Nodo {
        int info;
        Nodo sig;
    }

    Nodo raiz, fondo;

    Cola() {
        raiz = null;
        fondo = null;
    }

    boolean vacia() {
        return (raiz == null);
    }

    void insertar(int info) {
        Nodo nuevo = new Nodo();
        nuevo.info = info;
        nuevo.sig = null;
        if (vacia()) {
            raiz = nuevo;
            fondo = nuevo;
        } else {
            fondo.sig = nuevo;
            fondo = nuevo;
        }
    }

    int extraer() {
        if (!vacia()) {
            int info = raiz.info;
            raiz = raiz.sig;
            if (raiz == null)
                fondo = null;
            return info;
        } else {
            return Integer.MAX_VALUE; // valor especial si está vacía
        }
    }

    int cantidad() {
        int cant = 0;
        Nodo reco = raiz;
        while (reco != null) {
            cant++;
            reco = reco.sig;
        }
        return cant;
    }
}
