package ejercicio2;

public class Main {
    public static void main(String[] args) {
        ListaVigilancia lista = new ListaVigilancia();

        lista.agregarVigilante("Juan", 101);
        lista.agregarVigilante("Ana", 102);
        lista.agregarVigilante("Pedro", 103);
        lista.agregarVigilante("Marta", 104);

        lista.mostrarLista();
        lista.siguienteTurno();
        lista.turnoAnterior();
        lista.eliminarVigilante(103);
        lista.rotacionCompleta();
    }
}
/*
Ejercicio2              Tipo de dato	  Operaciones clave	                Concepto que demuestra
  Vigilancias nocturnas	nombre, id	   añadir, eliminar, rotar	        rotación automática de turnos*/