/* 4. Cola FIFO de pedidos
Implementa una cola de pedidos de una tienda.
Cada pedido tendrá:
Código de pedido. 
Nombre del cliente. 
Importe total. 
El programa debe:
Insertar nuevos pedidos al final. 
Procesar siempre el pedido más antiguo. 
Mostrar la cola completa. 
Indicar cuántos pedidos quedan pendientes. 
 */
package ejercicios;

class NodoPedido {
    String codigo;
    String cliente;
    double importe;
    NodoPedido sig;

    public NodoPedido(String codigo, String cliente, double importe) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.importe = importe;
        this.sig = null;
    }
}
