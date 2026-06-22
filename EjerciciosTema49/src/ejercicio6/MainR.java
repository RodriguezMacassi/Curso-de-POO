package ejercicio6;

public class MainR {

	public class Main {
	    public static void main(String[] args) {
	        RutaInspeccion ruta = new RutaInspeccion();

	        ruta.insertarPunto(1, "Entrada principal");
	        ruta.insertarPunto(2, "Zona de ensamblaje");
	        ruta.insertarPunto(3, "Área de control de calidad");
	        ruta.insertarPunto(4, "Depósito final");

	        ruta.mostrarRuta();
	        ruta.comenzarDesde(2);
	        ruta.avanzar(2);
	        ruta.retroceder(1);
	        ruta.pasosParaRegresar();
	    }
	}
}
/*Sustentación técnica
Circularidad: permite recorrer indefinidamente la ruta sin reiniciar el recorrido.

Doble enlace: facilita desplazamientos hacia adelante o atrás.

Ventaja: simula inspecciones continuas y controladas sin estructuras adicionales.

Complejidad: desplazamientos y conteos son O(n), inserción al final O(1).

Aplicación práctica: ideal para simuladores industriales, recorridos automatizados o sistemas de control de calidad.*/

