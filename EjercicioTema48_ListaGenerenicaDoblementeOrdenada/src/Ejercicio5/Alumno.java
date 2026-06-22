package Ejercicio5;

public class Alumno {
    private String dni;
    private String nombre;
    private double notaMedia;

    public Alumno(String dni, String nombre, double notaMedia) {
        this.dni = dni;
        this.nombre = nombre;
        this.notaMedia = notaMedia;
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public double getNotaMedia() {
        return notaMedia;
    }

    @Override
    public String toString() {
        return nombre + " (DNI: " + dni + ", Nota media: " + notaMedia + ")";
    }
}
/*DNI: 123A
Nombre: Ana
Nota media: 8.5
DNI: 456B
Nombre: Carlos
Nota media: 7.2
DNI: 789C
Nombre: María
Nota media: 9.1

Lista ascendente:
 - Ana (DNI: 123A, Nota media: 8.5)
 - Carlos (DNI: 456B, Nota media: 7.2)
 - María (DNI: 789C, Nota media: 9.1)

Alumno con mejor nota: María (DNI: 789C, Nota media: 9.1)
*/