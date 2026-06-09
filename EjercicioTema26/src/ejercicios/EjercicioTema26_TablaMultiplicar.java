package ejercicios;

public class EjercicioTema26_TablaMultiplicar {
	 
	    private int tabla;
	    private int terminos;

	    // Constructor 1: solo recibe la tabla, términos = 10 por defecto
	    public  EjercicioTema26_TablaMultiplicar  (int tabla) {
	        this.tabla = tabla;
	        this.terminos = 10;   // valor por defecto
	    }

	    // Constructor 2: recibe tabla y cantidad de términos
	    public  EjercicioTema26_TablaMultiplicar(int tabla, int terminos) {
	        this.tabla = tabla;
	        this.terminos = terminos;
	    }

	    // Método para imprimir la tabla
	    public void imprimir() {
	        System.out.println("Tabla del " + tabla + " (" + terminos + " términos):");
	        for (int i = 1; i <= terminos; i++) {
	            System.out.println(tabla + " x " + i + " = " + (tabla * i));
	        }
	    }

	    // Método main para probar la clase
	    public static void main(String[] args) {

	        // Usando el constructor con 1 parámetro
	    	 EjercicioTema26_TablaMultiplicar t1 = new  EjercicioTema26_TablaMultiplicar(5);
	        t1.imprimir();

	        System.out.println();

	        // Usando el constructor con 2 parámetros
	        EjercicioTema26_TablaMultiplicar t2 = new  EjercicioTema26_TablaMultiplicar(7, 4);
	        t2.imprimir();
	    }
	}
 