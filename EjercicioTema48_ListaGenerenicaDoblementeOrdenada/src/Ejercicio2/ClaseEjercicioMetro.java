package Ejercicio2;

public class ClaseEjercicioMetro {

	public static void main(String[] args) {
		 LineaMetro linea = new LineaMetro();

	        linea.agregarInicio(new Estacion("Sol", 50000));
	        linea.agregarFinal(new Estacion("Gran Vía", 45000));
	        linea.agregarFinal(new Estacion("Tribunal", 30000));
	        linea.agregarFinal(new Estacion("Bilbao", 25000));
	        linea.agregarFinal(new Estacion("Iglesia", 20000));

	        linea.mostrarDirecto();
	        linea.mostrarInverso();

	        System.out.println("Total de estaciones: " + linea.totalEstaciones());

	        Estacion buscada = linea.buscar("Bilbao");
	        if (buscada != null)
	            System.out.println("Encontrada: " + buscada);
	        else
	            System.out.println("Estación no encontrada.");

	        linea.eliminar("Tribunal");
	        linea.mostrarDirecto();
	        System.out.println("Total de estaciones: " + linea.totalEstaciones());
	    }
	}
/*Recorrido directo:
Sol (50000 viajeros) -> Gran Vía (45000 viajeros) -> Tribunal (30000 viajeros) -> Bilbao (25000 viajeros) -> Iglesia (20000 viajeros) -> FIN
Recorrido inverso:
Iglesia (20000 viajeros) -> Bilbao (25000 viajeros) -> Tribunal (30000 viajeros) -> Gran Vía (45000 viajeros) -> Sol (50000 viajeros) -> INICIO
Total de estaciones: 5
Encontrada: Bilbao (25000 viajeros)
Estación eliminada: Tribunal
Recorrido directo:
Sol (50000 viajeros) -> Gran Vía (45000 viajeros) -> Bilbao (25000 viajeros) -> Iglesia (20000 viajeros) -> FIN
Total de estaciones: 4
*/