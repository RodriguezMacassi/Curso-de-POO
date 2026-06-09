package ejercicios;
import java.util.Scanner;

public class EjercicioTema26_SueldosOperarios {
 

	private Scanner teclado;

	private int[] sueldos;


	public EjercicioTema26_SueldosOperarios ()

	{

	teclado=new Scanner(System.in);

	sueldos=new int[5];

	for(int f=0;f<5;f++) {

	System.out.print("Ingrese valor de la componente:");

	sueldos[f]=teclado.nextInt();

	}

	}


	public void imprimir() {

	for(int f=0;f<5;f++) {

	System.out.println(sueldos[f]);

	}

	}


	public static void main(String[] ar) {

		EjercicioTema26_SueldosOperarios op=new EjercicioTema26_SueldosOperarios();

	op.imprimir();

	}

	}
 